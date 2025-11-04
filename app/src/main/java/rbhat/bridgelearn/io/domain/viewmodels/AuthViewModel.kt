package rbhat.bridgelearn.io.domain.viewmodels

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import rbhat.bridgelearn.io.data.models.*
import rbhat.bridgelearn.io.data.repository.AuthRepository

class AuthViewModel(application: Application) : AndroidViewModel(application) {
    
    private val authRepository = AuthRepository(application)
    
    private val _authState = MutableStateFlow<AuthState>(AuthState.Loading)
    val authState = _authState.asStateFlow()
    
    private val _loginEmail = MutableStateFlow("")
    val loginEmail = _loginEmail.asStateFlow()
    
    private val _loginPassword = MutableStateFlow("")
    val loginPassword = _loginPassword.asStateFlow()
    
    private val _signupName = MutableStateFlow("")
    val signupName = _signupName.asStateFlow()
    
    private val _signupEmail = MutableStateFlow("")
    val signupEmail = _signupEmail.asStateFlow()
    
    private val _signupPassword = MutableStateFlow("")
    val signupPassword = _signupPassword.asStateFlow()
    
    private val _signupConfirmPassword = MutableStateFlow("")
    val signupConfirmPassword = _signupConfirmPassword.asStateFlow()
    
    private val _signupGrade = MutableStateFlow("")
    val signupGrade = _signupGrade.asStateFlow()
    
    private val _isPasswordVisible = MutableStateFlow(false)
    val isPasswordVisible = _isPasswordVisible.asStateFlow()
    
    private val _isConfirmPasswordVisible = MutableStateFlow(false)
    val isConfirmPasswordVisible = _isConfirmPasswordVisible.asStateFlow()
    
    private val _emailError = MutableStateFlow<String?>(null)
    val emailError = _emailError.asStateFlow()
    
    private val _passwordError = MutableStateFlow<String?>(null)
    val passwordError = _passwordError.asStateFlow()
    
    private val _nameError = MutableStateFlow<String?>(null)
    val nameError = _nameError.asStateFlow()
    
    private val _confirmPasswordError = MutableStateFlow<String?>(null)
    val confirmPasswordError = _confirmPasswordError.asStateFlow()
    
    init {
        checkAuthState()
    }
    
    private fun checkAuthState() {
        viewModelScope.launch {
            if (authRepository.isLoggedIn()) {
                val user = authRepository.getCurrentUser()
                if (user != null) {
                    _authState.value = AuthState.Authenticated(user)
                } else {
                    _authState.value = AuthState.Unauthenticated
                }
            } else {
                _authState.value = AuthState.Unauthenticated
            }
        }
    }
    
    // Login functions
    fun updateLoginEmail(email: String) {
        _loginEmail.value = email
        _emailError.value = null
    }
    
    fun updateLoginPassword(password: String) {
        _loginPassword.value = password
        _passwordError.value = null
    }
    
    fun togglePasswordVisibility() {
        _isPasswordVisible.value = !_isPasswordVisible.value
    }
    
    fun login() {
        viewModelScope.launch {
            // Validate inputs
            val emailValidation = AuthValidator.validateEmail(_loginEmail.value)
            val passwordValidation = AuthValidator.validatePassword(_loginPassword.value)
            
            _emailError.value = emailValidation.errorMessage
            _passwordError.value = passwordValidation.errorMessage
            
            if (!emailValidation.isValid || !passwordValidation.isValid) {
                return@launch
            }
            
            _authState.value = AuthState.Loading
            
            val loginRequest = LoginRequest(_loginEmail.value, _loginPassword.value)
            val result = authRepository.login(loginRequest)
            
            if (result.isSuccess && result.user != null) {
                _authState.value = AuthState.Authenticated(result.user)
                clearLoginFields()
            } else {
                _authState.value = AuthState.Error(result.errorMessage ?: "Login failed")
            }
        }
    }
    
    // Signup functions
    fun updateSignupName(name: String) {
        _signupName.value = name
        _nameError.value = null
    }
    
    fun updateSignupEmail(email: String) {
        _signupEmail.value = email
        _emailError.value = null
    }
    
    fun updateSignupPassword(password: String) {
        _signupPassword.value = password
        _passwordError.value = null
    }
    
    fun updateSignupConfirmPassword(confirmPassword: String) {
        _signupConfirmPassword.value = confirmPassword
        _confirmPasswordError.value = null
    }
    
    fun updateSignupGrade(grade: String) {
        _signupGrade.value = grade
    }
    
    fun toggleConfirmPasswordVisibility() {
        _isConfirmPasswordVisible.value = !_isConfirmPasswordVisible.value
    }
    
    fun signup() {
        viewModelScope.launch {
            // Validate inputs
            val nameValidation = AuthValidator.validateName(_signupName.value)
            val emailValidation = AuthValidator.validateEmail(_signupEmail.value)
            val passwordValidation = AuthValidator.validatePassword(_signupPassword.value)
            val passwordMatchValidation = AuthValidator.validatePasswordMatch(
                _signupPassword.value, 
                _signupConfirmPassword.value
            )
            
            _nameError.value = nameValidation.errorMessage
            _emailError.value = emailValidation.errorMessage
            _passwordError.value = passwordValidation.errorMessage
            _confirmPasswordError.value = passwordMatchValidation.errorMessage
            
            if (!nameValidation.isValid || !emailValidation.isValid || 
                !passwordValidation.isValid || !passwordMatchValidation.isValid) {
                return@launch
            }
            
            _authState.value = AuthState.Loading
            
            val signupRequest = SignupRequest(
                name = _signupName.value,
                email = _signupEmail.value,
                password = _signupPassword.value,
                confirmPassword = _signupConfirmPassword.value,
                grade = _signupGrade.value.takeIf { it.isNotEmpty() }
            )
            
            val result = authRepository.signup(signupRequest)
            
            if (result.isSuccess && result.user != null) {
                _authState.value = AuthState.Authenticated(result.user)
                clearSignupFields()
            } else {
                _authState.value = AuthState.Error(result.errorMessage ?: "Signup failed")
            }
        }
    }
    
    fun logout() {
        viewModelScope.launch {
            authRepository.logout()
            _authState.value = AuthState.Unauthenticated
            clearAllFields()
        }
    }
    
    fun clearError() {
        if (_authState.value is AuthState.Error) {
            _authState.value = AuthState.Unauthenticated
        }
    }
    
    fun loginWithDemo() {
        viewModelScope.launch {
            _authState.value = AuthState.Loading
            
            val demoUser = authRepository.createDemoAccount()
            val loginRequest = LoginRequest(demoUser.email, "demo123")
            val result = authRepository.login(loginRequest)
            
            if (result.isSuccess && result.user != null) {
                _authState.value = AuthState.Authenticated(result.user)
            } else {
                _authState.value = AuthState.Error("Demo login failed")
            }
        }
    }
    
    private fun clearLoginFields() {
        _loginEmail.value = ""
        _loginPassword.value = ""
        _isPasswordVisible.value = false
    }
    
    private fun clearSignupFields() {
        _signupName.value = ""
        _signupEmail.value = ""
        _signupPassword.value = ""
        _signupConfirmPassword.value = ""
        _signupGrade.value = ""
        _isPasswordVisible.value = false
        _isConfirmPasswordVisible.value = false
    }
    
    private fun clearAllFields() {
        clearLoginFields()
        clearSignupFields()
        _emailError.value = null
        _passwordError.value = null
        _nameError.value = null
        _confirmPasswordError.value = null
    }
    
    fun getCurrentUser(): User? {
        return when (val state = _authState.value) {
            is AuthState.Authenticated -> state.user
            else -> null
        }
    }
}
