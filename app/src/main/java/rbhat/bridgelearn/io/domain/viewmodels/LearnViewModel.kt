package rbhat.bridgelearn.io.domain.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import rbhat.bridgelearn.io.R
import rbhat.bridgelearn.io.data.models.*
import rbhat.bridgelearn.io.data.repository.CourseRepository

class LearnViewModel : ViewModel() {
    private val courseRepository = CourseRepository()
    
    private val _selectedSubject = MutableStateFlow<LearnSubject?>(null)
    val selectedSubject = _selectedSubject.asStateFlow()
    
    private val _selectedCourse = MutableStateFlow<Course?>(null)
    val selectedCourse = _selectedCourse.asStateFlow()
    
    private val _currentModule = MutableStateFlow<CourseModule?>(null)
    val currentModule = _currentModule.asStateFlow()
    
    private val _availableCourses = MutableStateFlow<Map<String, List<Course>>>(emptyMap())
    val availableCourses = _availableCourses.asStateFlow()

    val subjects = listOf(
        LearnSubject(
            id = "physics",
            name = "Physics",
            description = "Learn about forces and energy",
            learningContent = listOf(
                LearningContent("1", "Introduction to Forces", ContentType.VIDEO, 0.8f),
                LearningContent("2", "Newton's Laws", ContentType.SIMULATION, 0.5f),
                LearningContent("3", "Energy Conservation", ContentType.READING, 0.3f),
                LearningContent("4", "Pendulum Simulator", ContentType.SIMULATION, 0.8f),
                LearningContent("5", "Spring Simulator", ContentType.SIMULATION, 0.8f)
            ),
            drawableResId = R.drawable.magnet_straight
        ),
        LearnSubject(
            id = "chemistry",
            name = "Chemistry",
            description = "Explore matter and reactions",
            learningContent = listOf(
                LearningContent("1", "Acids and Base Simulator", ContentType.SIMULATION, 0.6f),
                LearningContent("2", "Atomic Structure", ContentType.VIDEO, 0.6f),
                LearningContent("3", "Chemical Bonding", ContentType.SIMULATION, 0.4f),
                LearningContent("4", "Periodic Table", ContentType.READING, 0.2f)
            ),
            drawableResId = R.drawable.flask
        ),
        LearnSubject(
            id = "biology",
            name = "Biology",
            description = "Study life and living organisms",
            learningContent = listOf(
                LearningContent("1", "Cell Structure", ContentType.VIDEO, 0.7f),
                LearningContent("2", "Cell Structure Simulator", ContentType.SIMULATION, 0.5f),
                LearningContent("3", "Human Body Systems", ContentType.READING, 0.4f),
                LearningContent("4", "Photosynthesis Lab", ContentType.SIMULATION, 0.3f)
            ),
            drawableResId = R.drawable.flower
        ),
        LearnSubject(
            id = "computer",
            name = "Computer Science",
            description = "Explore computing and technology",
            learningContent = listOf(
                LearningContent("1", "Computer Basics", ContentType.VIDEO, 0.6f),
                LearningContent("2", "Binary Converter", ContentType.SIMULATION, 0.4f),
                LearningContent("3", "Programming Basics", ContentType.READING, 0.3f),
                LearningContent("4", "Visual Programming", ContentType.SIMULATION, 0.2f)
            ),
            drawableResId = R.drawable.math_operations
        )
    )
    
    init {
        loadAvailableCourses()
    }
    
    private fun loadAvailableCourses() {
        viewModelScope.launch {
            val allCourses = courseRepository.getAllCourses()
            val groupedCourses = allCourses.groupBy { it.subject }
            _availableCourses.value = groupedCourses
        }
    }

    fun selectSubject(subject: LearnSubject) {
        _selectedSubject.value = subject
    }

    fun clearSelectedSubject() {
        _selectedSubject.value = null
    }
    
    fun selectCourse(course: Course) {
        _selectedCourse.value = course
        _currentModule.value = course.modules.firstOrNull()
    }
    
    fun clearSelectedCourse() {
        _selectedCourse.value = null
        _currentModule.value = null
    }
    
    fun selectModule(module: CourseModule) {
        _currentModule.value = module
    }
    
    fun getCoursesBySubject(subject: String): List<Course> {
        return courseRepository.getCoursesBySubject(subject)
    }
    
    fun markModuleComplete(moduleId: String) {
        val course = _selectedCourse.value ?: return
        val updatedModules = course.modules.map { module ->
            if (module.id == moduleId) {
                module.copy(isCompleted = true, progress = 1.0f)
            } else module
        }
        _selectedCourse.value = course.copy(modules = updatedModules)
    }
    
    fun getNextModule(): CourseModule? {
        val course = _selectedCourse.value ?: return null
        val currentModule = _currentModule.value ?: return null
        val currentIndex = course.modules.indexOf(currentModule)
        return if (currentIndex < course.modules.size - 1) {
            course.modules[currentIndex + 1]
        } else null
    }
    
    fun getPreviousModule(): CourseModule? {
        val course = _selectedCourse.value ?: return null
        val currentModule = _currentModule.value ?: return null
        val currentIndex = course.modules.indexOf(currentModule)
        return if (currentIndex > 0) {
            course.modules[currentIndex - 1]
        } else null
    }
}
