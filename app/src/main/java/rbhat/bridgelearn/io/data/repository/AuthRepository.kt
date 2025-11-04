package rbhat.bridgelearn.io.data.repository

import android.content.Context
import android.content.SharedPreferences
import kotlinx.coroutines.delay
import rbhat.bridgelearn.io.data.models.*

class AuthRepository(private val context: Context) {
    
    private val sharedPreferences: SharedPreferences = 
        context.getSharedPreferences("auth_prefs", Context.MODE_PRIVATE)
    
    private val usersPreferences: SharedPreferences = 
        context.getSharedPreferences("users_data", Context.MODE_PRIVATE)
    
    companion object {
        private const val KEY_IS_LOGGED_IN = "is_logged_in"
        private const val KEY_CURRENT_USER_ID = "current_user_id"
        private const val KEY_USER_EMAIL = "user_email"
        private const val KEY_USER_NAME = "user_name"
        private const val KEY_USER_GRADE = "user_grade"
    }
    
    suspend fun login(loginRequest: LoginRequest): AuthResult {
        // Simulate network delay
        delay(1500)
        
        // For demo purposes, we'll use local storage
        // In a real app, this would make an API call
        
        val storedPassword = usersPreferences.getString("password_${loginRequest.email}", null)
        val storedUserData = getUserByEmail(loginRequest.email)
        
        return if (storedPassword == loginRequest.password && storedUserData != null) {
            // Save login state
            sharedPreferences.edit()
                .putBoolean(KEY_IS_LOGGED_IN, true)
                .putString(KEY_CURRENT_USER_ID, storedUserData.id)
                .putString(KEY_USER_EMAIL, storedUserData.email)
                .putString(KEY_USER_NAME, storedUserData.name)
                .putString(KEY_USER_GRADE, storedUserData.grade)
                .apply()
            
            AuthResult(isSuccess = true, user = storedUserData)
        } else {
            AuthResult(isSuccess = false, errorMessage = "Invalid email or password")
        }
    }
    
    suspend fun signup(signupRequest: SignupRequest): AuthResult {
        // Simulate network delay
        delay(2000)
        
        // Check if user already exists
        if (usersPreferences.contains("password_${signupRequest.email}")) {
            return AuthResult(isSuccess = false, errorMessage = "User already exists with this email")
        }
        
        // Create new user
        val userId = "user_${System.currentTimeMillis()}"
        val newUser = User(
            id = userId,
            email = signupRequest.email,
            name = signupRequest.name,
            grade = signupRequest.grade,
            isEmailVerified = true // For demo purposes
        )
        
        // Store user data
        usersPreferences.edit()
            .putString("password_${signupRequest.email}", signupRequest.password)
            .putString("user_data_${signupRequest.email}", serializeUser(newUser))
            .apply()
        
        // Save login state
        sharedPreferences.edit()
            .putBoolean(KEY_IS_LOGGED_IN, true)
            .putString(KEY_CURRENT_USER_ID, newUser.id)
            .putString(KEY_USER_EMAIL, newUser.email)
            .putString(KEY_USER_NAME, newUser.name)
            .putString(KEY_USER_GRADE, newUser.grade)
            .apply()
        
        return AuthResult(isSuccess = true, user = newUser)
    }
    
    fun logout() {
        sharedPreferences.edit()
            .putBoolean(KEY_IS_LOGGED_IN, false)
            .remove(KEY_CURRENT_USER_ID)
            .remove(KEY_USER_EMAIL)
            .remove(KEY_USER_NAME)
            .remove(KEY_USER_GRADE)
            .apply()
    }
    
    fun isLoggedIn(): Boolean {
        return sharedPreferences.getBoolean(KEY_IS_LOGGED_IN, false)
    }
    
    fun getCurrentUser(): User? {
        if (!isLoggedIn()) return null
        
        val email = sharedPreferences.getString(KEY_USER_EMAIL, null) ?: return null
        return getUserByEmail(email)
    }
    
    private fun getUserByEmail(email: String): User? {
        val userData = usersPreferences.getString("user_data_$email", null) ?: return null
        return deserializeUser(userData)
    }
    
    private fun serializeUser(user: User): String {
        // Simple serialization - in a real app, use JSON or proper serialization
        return "${user.id}|${user.email}|${user.name}|${user.grade ?: ""}|${user.profileImageUrl ?: ""}|${user.createdAt}|${user.lastLoginAt}|${user.isEmailVerified}"
    }
    
    private fun deserializeUser(userData: String): User? {
        return try {
            val parts = userData.split("|")
            User(
                id = parts[0],
                email = parts[1],
                name = parts[2],
                grade = parts[3].takeIf { it.isNotEmpty() },
                profileImageUrl = parts[4].takeIf { it.isNotEmpty() },
                createdAt = parts[5].toLong(),
                lastLoginAt = parts[6].toLong(),
                isEmailVerified = parts[7].toBoolean()
            )
        } catch (e: Exception) {
            null
        }
    }
    
    suspend fun resetPassword(email: String): AuthResult {
        delay(1000)
        
        return if (usersPreferences.contains("password_$email")) {
            // In a real app, this would send a reset email
            AuthResult(isSuccess = true, errorMessage = "Password reset email sent to $email")
        } else {
            AuthResult(isSuccess = false, errorMessage = "No account found with this email")
        }
    }
    
    fun updateUserProfile(userId: String, name: String, grade: String): Boolean {
        val currentUser = getCurrentUser() ?: return false
        if (currentUser.id != userId) return false
        
        val updatedUser = currentUser.copy(name = name, grade = grade)
        
        // Update stored user data
        usersPreferences.edit()
            .putString("user_data_${currentUser.email}", serializeUser(updatedUser))
            .apply()
        
        // Update current session
        sharedPreferences.edit()
            .putString(KEY_USER_NAME, name)
            .putString(KEY_USER_GRADE, grade)
            .apply()
        
        return true
    }
    
    fun createDemoAccount(): User {
        val demoUser = User(
            id = "demo_user",
            email = "demo@bridgelearn.com",
            name = "Demo Student",
            grade = "7th Grade",
            isEmailVerified = true
        )
        
        // Store demo user
        usersPreferences.edit()
            .putString("password_${demoUser.email}", "demo123")
            .putString("user_data_${demoUser.email}", serializeUser(demoUser))
            .apply()
        
        return demoUser
    }
}
