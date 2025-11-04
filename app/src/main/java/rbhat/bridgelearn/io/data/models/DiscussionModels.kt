package rbhat.bridgelearn.io.data.models

data class DiscussionPost(
    val id: String,
    val authorId: String,
    val authorName: String,
    val title: String,
    val content: String,
    val subject: String, // Physics, Chemistry, Biology, Computer Science
    val tags: List<String> = emptyList(),
    val timestamp: Long = System.currentTimeMillis(),
    val likes: Int = 0,
    val commentCount: Int = 0,
    val isLikedByCurrentUser: Boolean = false,
    val isPinned: Boolean = false,
    val likedByUsers: List<String> = emptyList() // Track which users have liked this post
)

data class Comment(
    val id: String,
    val postId: String,
    val authorId: String,
    val authorName: String,
    val content: String,
    val timestamp: Long = System.currentTimeMillis(),
    val likes: Int = 0,
    val isLikedByCurrentUser: Boolean = false,
    val parentCommentId: String? = null, // For nested replies
    val likedByUsers: List<String> = emptyList() // Track which users have liked this comment
)

data class DiscussionCategory(
    val id: String,
    val name: String,
    val description: String,
    val icon: String,
    val postCount: Int = 0,
    val color: String = "#6200EE"
)

enum class PostType {
    QUESTION,
    DISCUSSION,
    STUDY_TIP,
    RESOURCE_SHARE,
    GENERAL
}

enum class SortOption {
    RECENT,
    POPULAR,
    MOST_LIKED,
    MOST_COMMENTED
}

data class CreatePostRequest(
    val title: String,
    val content: String,
    val subject: String,
    val tags: List<String>,
    val type: PostType = PostType.DISCUSSION
)

data class CreateCommentRequest(
    val postId: String,
    val content: String,
    val parentCommentId: String? = null
)
