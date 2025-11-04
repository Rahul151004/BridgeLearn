package rbhat.bridgelearn.io.data.repository

import android.content.Context
import android.content.SharedPreferences
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import rbhat.bridgelearn.io.data.models.*
import java.util.*

class DiscussionRepository(private val context: Context) {
    
    private val sharedPreferences: SharedPreferences = 
        context.getSharedPreferences("discussions", Context.MODE_PRIVATE)
    private val gson = Gson()
    
    init {
        // Migrate data format if needed
        migrateDataIfNeeded()
    }
    
    // No sample data - users will create their own content
    
    fun getAllPosts(sortBy: SortOption = SortOption.RECENT): List<DiscussionPost> {
        val savedPosts = getSavedPosts()
        val currentUserId = getCurrentUserId()
        
        // Update isLikedByCurrentUser flag for each post
        val postsWithLikeStatus = savedPosts.map { post ->
            post.copy(isLikedByCurrentUser = post.likedByUsers.contains(currentUserId))
        }
        
        return when (sortBy) {
            SortOption.RECENT -> postsWithLikeStatus.sortedByDescending { it.timestamp }
            SortOption.POPULAR -> postsWithLikeStatus.sortedByDescending { it.likes + it.commentCount }
            SortOption.MOST_LIKED -> postsWithLikeStatus.sortedByDescending { it.likes }
            SortOption.MOST_COMMENTED -> postsWithLikeStatus.sortedByDescending { it.commentCount }
        }
    }
    
    fun getPostsBySubject(subject: String, sortBy: SortOption = SortOption.RECENT): List<DiscussionPost> {
        return getAllPosts(sortBy).filter { it.subject == subject }
    }
    
    fun getPostById(postId: String): DiscussionPost? {
        return getAllPosts().find { it.id == postId }
    }
    
    fun getCommentsByPostId(postId: String): List<Comment> {
        val savedComments = getSavedComments()
        val currentUserId = getCurrentUserId()
        
        // Update isLikedByCurrentUser flag for each comment
        return savedComments.filter { it.postId == postId }
            .map { comment ->
                comment.copy(isLikedByCurrentUser = comment.likedByUsers.contains(currentUserId))
            }
            .sortedBy { it.timestamp }
    }
    
    fun createPost(request: CreatePostRequest, authorId: String, authorName: String): DiscussionPost {
        val post = DiscussionPost(
            id = UUID.randomUUID().toString(),
            authorId = authorId,
            authorName = authorName,
            title = request.title,
            content = request.content,
            subject = request.subject,
            tags = request.tags,
            timestamp = System.currentTimeMillis()
        )
        
        savePost(post)
        return post
    }
    
    fun createComment(request: CreateCommentRequest, authorId: String, authorName: String): Comment {
        val comment = Comment(
            id = UUID.randomUUID().toString(),
            postId = request.postId,
            authorId = authorId,
            authorName = authorName,
            content = request.content,
            parentCommentId = request.parentCommentId,
            timestamp = System.currentTimeMillis()
        )
        
        android.util.Log.d("CommentDebug", "Creating comment for post ${request.postId}: ${request.content}")
        
        saveComment(comment)
        updatePostCommentCount(request.postId)
        
        android.util.Log.d("CommentDebug", "Comment created and post comment count updated")
        
        return comment
    }
    
    fun likePost(postId: String, userId: String): Boolean {
        try {
            val currentPosts = getSavedPosts().toMutableList()
            val postIndex = currentPosts.indexOfFirst { it.id == postId }
            
            if (postIndex != -1) {
                val post = currentPosts[postIndex]
                val currentLikedUsers = post.likedByUsers.toMutableList()
                val isCurrentlyLiked = currentLikedUsers.contains(userId)
                
                val updatedPost = if (isCurrentlyLiked) {
                    // Unlike the post
                    currentLikedUsers.remove(userId)
                    post.copy(
                        likes = maxOf(0, post.likes - 1),
                        likedByUsers = currentLikedUsers,
                        isLikedByCurrentUser = false
                    )
                } else {
                    // Like the post
                    currentLikedUsers.add(userId)
                    post.copy(
                        likes = post.likes + 1,
                        likedByUsers = currentLikedUsers,
                        isLikedByCurrentUser = true
                    )
                }
                
                currentPosts[postIndex] = updatedPost
                val postsJson = gson.toJson(currentPosts)
                sharedPreferences.edit().putString("saved_posts", postsJson).apply()
                
                android.util.Log.d("LikeDebug", "Post ${post.title} ${if (isCurrentlyLiked) "unliked" else "liked"} by user $userId. New count: ${updatedPost.likes}")
                return true
            }
            
            android.util.Log.e("LikeDebug", "Post with ID $postId not found")
            return false
        } catch (e: Exception) {
            android.util.Log.e("LikeDebug", "Error liking post", e)
            return false
        }
    }
    
    fun likeComment(commentId: String, userId: String): Boolean {
        try {
            val currentComments = getSavedComments().toMutableList()
            val commentIndex = currentComments.indexOfFirst { it.id == commentId }
            
            if (commentIndex != -1) {
                val comment = currentComments[commentIndex]
                val currentLikedUsers = comment.likedByUsers.toMutableList()
                val isCurrentlyLiked = currentLikedUsers.contains(userId)
                
                val updatedComment = if (isCurrentlyLiked) {
                    // Unlike the comment
                    currentLikedUsers.remove(userId)
                    comment.copy(
                        likes = maxOf(0, comment.likes - 1),
                        likedByUsers = currentLikedUsers,
                        isLikedByCurrentUser = false
                    )
                } else {
                    // Like the comment
                    currentLikedUsers.add(userId)
                    comment.copy(
                        likes = comment.likes + 1,
                        likedByUsers = currentLikedUsers,
                        isLikedByCurrentUser = true
                    )
                }
                
                currentComments[commentIndex] = updatedComment
                val commentsJson = gson.toJson(currentComments)
                sharedPreferences.edit().putString("saved_comments", commentsJson).apply()
                
                android.util.Log.d("LikeDebug", "Comment ${if (isCurrentlyLiked) "unliked" else "liked"} by user $userId. New count: ${updatedComment.likes}")
                return true
            }
            
            android.util.Log.e("LikeDebug", "Comment with ID $commentId not found")
            return false
        } catch (e: Exception) {
            android.util.Log.e("LikeDebug", "Error liking comment", e)
            return false
        }
    }
    
    fun searchPosts(query: String): List<DiscussionPost> {
        return getAllPosts().filter { post ->
            post.title.contains(query, ignoreCase = true) ||
            post.content.contains(query, ignoreCase = true) ||
            post.tags.any { it.contains(query, ignoreCase = true) }
        }
    }
    
    fun getCategories(): List<DiscussionCategory> {
        return listOf(
            DiscussionCategory(
                id = "physics",
                name = "Physics",
                description = "Discuss physics concepts, problems, and discoveries",
                icon = "⚛️",
                postCount = getAllPosts().count { it.subject == "Physics" }
            ),
            DiscussionCategory(
                id = "chemistry",
                name = "Chemistry",
                description = "Chemical reactions, compounds, and lab discussions",
                icon = "🧪",
                postCount = getAllPosts().count { it.subject == "Chemistry" }
            ),
            DiscussionCategory(
                id = "biology",
                name = "Biology",
                description = "Life sciences, anatomy, and biological processes",
                icon = "🧬",
                postCount = getAllPosts().count { it.subject == "Biology" }
            ),
            DiscussionCategory(
                id = "computer",
                name = "Computer Science",
                description = "Programming, algorithms, and technology discussions",
                icon = "💻",
                postCount = getAllPosts().count { it.subject == "Computer Science" }
            )
        )
    }
    
    private fun getSavedPosts(): List<DiscussionPost> {
        return try {
            val postsJson = sharedPreferences.getString("saved_posts", "[]")
            val type = object : TypeToken<List<DiscussionPost>>() {}.type
            gson.fromJson(postsJson, type) ?: emptyList()
        } catch (e: Exception) {
            android.util.Log.e("DiscussionRepo", "Error loading saved posts, clearing data", e)
            // Clear corrupted data and return empty list
            sharedPreferences.edit().remove("saved_posts").apply()
            emptyList()
        }
    }
    
    private fun savePost(post: DiscussionPost) {
        val currentPosts = getSavedPosts().toMutableList()
        currentPosts.add(post)
        val postsJson = gson.toJson(currentPosts)
        sharedPreferences.edit().putString("saved_posts", postsJson).apply()
    }
    
    private fun updatePost(updatedPost: DiscussionPost) {
        val currentPosts = getSavedPosts().toMutableList()
        val postIndex = currentPosts.indexOfFirst { it.id == updatedPost.id }
        
        if (postIndex != -1) {
            currentPosts[postIndex] = updatedPost
            val postsJson = gson.toJson(currentPosts)
            sharedPreferences.edit().putString("saved_posts", postsJson).apply()
        }
    }
    
    private fun getSavedComments(): List<Comment> {
        return try {
            val commentsJson = sharedPreferences.getString("saved_comments", "[]")
            val type = object : TypeToken<List<Comment>>() {}.type
            gson.fromJson(commentsJson, type) ?: emptyList()
        } catch (e: Exception) {
            android.util.Log.e("DiscussionRepo", "Error loading saved comments, clearing data", e)
            // Clear corrupted data and return empty list
            sharedPreferences.edit().remove("saved_comments").apply()
            emptyList()
        }
    }
    
    private fun saveComment(comment: Comment) {
        val currentComments = getSavedComments().toMutableList()
        currentComments.add(comment)
        val commentsJson = gson.toJson(currentComments)
        sharedPreferences.edit().putString("saved_comments", commentsJson).apply()
    }
    
    private fun updatePostCommentCount(postId: String) {
        val currentPosts = getSavedPosts().toMutableList()
        val postIndex = currentPosts.indexOfFirst { it.id == postId }
        
        if (postIndex != -1) {
            val post = currentPosts[postIndex]
            val commentCount = getCommentsByPostId(postId).size
            val updatedPost = post.copy(commentCount = commentCount)
            currentPosts[postIndex] = updatedPost
            
            // Debug logging
            android.util.Log.d("CommentDebug", "Updated post ${post.title} comment count from ${post.commentCount} to $commentCount")
            
            val postsJson = gson.toJson(currentPosts)
            sharedPreferences.edit().putString("saved_posts", postsJson).apply()
        } else {
            android.util.Log.e("CommentDebug", "Post with ID $postId not found for comment count update")
        }
    }
    
    private fun getCurrentUserId(): String {
        val authPrefs = context.getSharedPreferences("auth_prefs", Context.MODE_PRIVATE)
        return authPrefs.getString("current_user_id", "") ?: ""
    }
    
    // Migration function to handle data format changes
    private fun migrateDataIfNeeded() {
        val migrationVersion = sharedPreferences.getInt("migration_version", 0)
        
        if (migrationVersion < 1) {
            // Clear old data that might not have the new fields
            android.util.Log.d("DiscussionRepo", "Migrating discussion data to version 1")
            sharedPreferences.edit()
                .remove("saved_posts")
                .remove("saved_comments")
                .putInt("migration_version", 1)
                .apply()
        }
    }
}
