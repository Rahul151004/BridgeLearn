package rbhat.bridgelearn.io.domain.viewmodels

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import rbhat.bridgelearn.io.data.models.*
import rbhat.bridgelearn.io.data.repository.DiscussionRepository
import rbhat.bridgelearn.io.data.repository.AuthRepository

class DiscussionViewModel(application: Application) : AndroidViewModel(application) {
    
    private val discussionRepository = DiscussionRepository(application)
    private val authRepository = AuthRepository(application)
    
    private val _posts = MutableStateFlow<List<DiscussionPost>>(emptyList())
    val posts = _posts.asStateFlow()
    
    private val _selectedPost = MutableStateFlow<DiscussionPost?>(null)
    val selectedPost = _selectedPost.asStateFlow()
    
    private val _comments = MutableStateFlow<List<Comment>>(emptyList())
    val comments = _comments.asStateFlow()
    
    private val _categories = MutableStateFlow<List<DiscussionCategory>>(emptyList())
    val categories = _categories.asStateFlow()
    
    private val _selectedSubject = MutableStateFlow<String?>(null)
    val selectedSubject = _selectedSubject.asStateFlow()
    
    private val _sortOption = MutableStateFlow(SortOption.RECENT)
    val sortOption = _sortOption.asStateFlow()
    
    private val _searchQuery = MutableStateFlow("")
    val searchQuery = _searchQuery.asStateFlow()
    
    private val _isLoading = MutableStateFlow(false)
    val isLoading = _isLoading.asStateFlow()
    
    private val _showCreatePostDialog = MutableStateFlow(false)
    val showCreatePostDialog = _showCreatePostDialog.asStateFlow()
    
    init {
        try {
            loadCategories()
            loadPosts()
        } catch (e: Exception) {
            android.util.Log.e("DiscussionViewModel", "Error initializing DiscussionViewModel", e)
            // Set empty states to prevent crashes
            _posts.value = emptyList()
            _categories.value = emptyList()
        }
    }
    
    fun loadPosts() {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val posts = if (_selectedSubject.value != null) {
                    discussionRepository.getPostsBySubject(_selectedSubject.value!!, _sortOption.value)
                } else {
                    discussionRepository.getAllPosts(_sortOption.value)
                }
                _posts.value = posts
            } catch (e: Exception) {
                android.util.Log.e("DiscussionViewModel", "Error loading posts", e)
                _posts.value = emptyList()
            } finally {
                _isLoading.value = false
            }
        }
    }
    
    fun loadCategories() {
        viewModelScope.launch {
            _categories.value = discussionRepository.getCategories()
        }
    }
    
    fun selectSubject(subject: String?) {
        _selectedSubject.value = subject
        loadPosts()
    }
    
    fun setSortOption(option: SortOption) {
        _sortOption.value = option
        loadPosts()
    }
    
    fun searchPosts(query: String) {
        _searchQuery.value = query
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val posts = if (query.isBlank()) {
                    if (_selectedSubject.value != null) {
                        discussionRepository.getPostsBySubject(_selectedSubject.value!!, _sortOption.value)
                    } else {
                        discussionRepository.getAllPosts(_sortOption.value)
                    }
                } else {
                    discussionRepository.searchPosts(query)
                }
                _posts.value = posts
            } finally {
                _isLoading.value = false
            }
        }
    }
    
    fun selectPost(post: DiscussionPost) {
        _selectedPost.value = post
        loadComments(post.id)
    }
    
    fun clearSelectedPost() {
        _selectedPost.value = null
        _comments.value = emptyList()
    }
    
    private fun loadComments(postId: String) {
        viewModelScope.launch {
            _comments.value = discussionRepository.getCommentsByPostId(postId)
        }
    }
    
    fun createPost(title: String, content: String, subject: String, tags: List<String>) {
        viewModelScope.launch {
            val currentUser = authRepository.getCurrentUser()
            if (currentUser != null) {
                val request = CreatePostRequest(
                    title = title,
                    content = content,
                    subject = subject,
                    tags = tags
                )
                
                discussionRepository.createPost(request, currentUser.id, currentUser.name)
                _showCreatePostDialog.value = false
                loadPosts()
                loadCategories() // Refresh post counts
            }
        }
    }
    
    fun createComment(postId: String, content: String, parentCommentId: String? = null) {
        viewModelScope.launch {
            val currentUser = authRepository.getCurrentUser()
            if (currentUser != null) {
                val request = CreateCommentRequest(
                    postId = postId,
                    content = content,
                    parentCommentId = parentCommentId
                )
                
                discussionRepository.createComment(request, currentUser.id, currentUser.name)
                loadComments(postId)
                
                // Update the selected post's comment count
                _selectedPost.value?.let { post ->
                    _selectedPost.value = post.copy(commentCount = post.commentCount + 1)
                }
                
                // Refresh the posts list to update comment counts in the main view
                loadPosts()
            }
        }
    }
    
    fun likePost(postId: String) {
        viewModelScope.launch {
            val currentUser = authRepository.getCurrentUser()
            if (currentUser != null) {
                val success = discussionRepository.likePost(postId, currentUser.id)
                if (success) {
                    // Update the selected post if it's the one being liked
                    _selectedPost.value?.let { post ->
                        if (post.id == postId) {
                            val updatedPost = discussionRepository.getPostById(postId)
                            _selectedPost.value = updatedPost
                        }
                    }
                    // Refresh the posts list
                    loadPosts()
                }
            }
        }
    }
    
    fun likeComment(commentId: String) {
        viewModelScope.launch {
            val currentUser = authRepository.getCurrentUser()
            if (currentUser != null) {
                val success = discussionRepository.likeComment(commentId, currentUser.id)
                if (success) {
                    // Refresh comments to show updated like status
                    _selectedPost.value?.let { post ->
                        loadComments(post.id)
                    }
                }
            }
        }
    }
    
    fun showCreatePostDialog() {
        _showCreatePostDialog.value = true
    }
    
    fun hideCreatePostDialog() {
        _showCreatePostDialog.value = false
    }
}
