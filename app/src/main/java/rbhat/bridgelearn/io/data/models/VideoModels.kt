package rbhat.bridgelearn.io.data.models

data class VideoContent(
    val id: String,
    val title: String,
    val description: String,
    val videoUrl: String,
    val thumbnailUrl: String? = null,
    val duration: String? = null,
    val subject: String,
    val topic: String,
    val difficulty: VideoDifficulty = VideoDifficulty.BEGINNER
)

enum class VideoDifficulty {
    BEGINNER,
    INTERMEDIATE,
    ADVANCED
}

object VideoRepository {
    fun getVideosBySubject(subject: String): List<VideoContent> {
        return when (subject.lowercase()) {
            "physics" -> getPhysicsVideos()
            "chemistry" -> getChemistryVideos()
            "biology" -> getBiologyVideos()
            "computer" -> getComputerScienceVideos()
            else -> emptyList()
        }
    }
    
    fun getVideoById(id: String): VideoContent? {
        return getAllVideos().find { it.id == id }
    }
    
    private fun getAllVideos(): List<VideoContent> {
        return getPhysicsVideos() + getChemistryVideos() + getBiologyVideos() + getComputerScienceVideos()
    }
    
    private fun getPhysicsVideos(): List<VideoContent> {
        return listOf(
            VideoContent(
                id = "physics_forces_intro",
                title = "Introduction to Forces",
                description = "Learn about different types of forces and how they affect objects in motion.",
                videoUrl = "https://www.youtube.com/watch?v=example1", // Replace with actual URLs
                duration = "8:45",
                subject = "Physics",
                topic = "Forces and Motion",
                difficulty = VideoDifficulty.BEGINNER
            ),
            VideoContent(
                id = "physics_newtons_laws",
                title = "Newton's Laws of Motion",
                description = "Understand the three fundamental laws that govern motion and forces.",
                videoUrl = "https://www.youtube.com/watch?v=example2", // Replace with actual URLs
                duration = "12:30",
                subject = "Physics",
                topic = "Newton's Laws",
                difficulty = VideoDifficulty.INTERMEDIATE
            ),
            VideoContent(
                id = "physics_energy",
                title = "Energy and Work",
                description = "Explore kinetic energy, potential energy, and the work-energy theorem.",
                videoUrl = "https://www.youtube.com/watch?v=example3", // Replace with actual URLs
                duration = "10:15",
                subject = "Physics",
                topic = "Energy",
                difficulty = VideoDifficulty.INTERMEDIATE
            )
        )
    }
    
    private fun getChemistryVideos(): List<VideoContent> {
        return listOf(
            VideoContent(
                id = "chemistry_atoms",
                title = "Atomic Structure",
                description = "Discover the structure of atoms, including protons, neutrons, and electrons.",
                videoUrl = "https://www.youtube.com/watch?v=example4", // Replace with actual URLs
                duration = "9:20",
                subject = "Chemistry",
                topic = "Atomic Structure",
                difficulty = VideoDifficulty.BEGINNER
            ),
            VideoContent(
                id = "chemistry_periodic_table",
                title = "The Periodic Table",
                description = "Learn how elements are organized and what the periodic table tells us.",
                videoUrl = "https://www.youtube.com/watch?v=example5", // Replace with actual URLs
                duration = "11:45",
                subject = "Chemistry",
                topic = "Periodic Table",
                difficulty = VideoDifficulty.BEGINNER
            ),
            VideoContent(
                id = "chemistry_acids_bases",
                title = "Acids and Bases",
                description = "Understand pH, acids, bases, and neutralization reactions.",
                videoUrl = "https://www.youtube.com/watch?v=example6", // Replace with actual URLs
                duration = "13:10",
                subject = "Chemistry",
                topic = "Acids and Bases",
                difficulty = VideoDifficulty.INTERMEDIATE
            )
        )
    }
    
    private fun getBiologyVideos(): List<VideoContent> {
        return listOf(
            VideoContent(
                id = "biology_cells",
                title = "Cell Structure and Function",
                description = "Explore the basic unit of life and learn about different organelles.",
                videoUrl = "https://www.youtube.com/watch?v=example7", // Replace with actual URLs
                duration = "14:25",
                subject = "Biology",
                topic = "Cell Biology",
                difficulty = VideoDifficulty.BEGINNER
            ),
            VideoContent(
                id = "biology_body_systems",
                title = "Human Body Systems",
                description = "Learn about the circulatory, respiratory, and digestive systems.",
                videoUrl = "https://www.youtube.com/watch?v=example8", // Replace with actual URLs
                duration = "16:30",
                subject = "Biology",
                topic = "Human Body",
                difficulty = VideoDifficulty.INTERMEDIATE
            ),
            VideoContent(
                id = "biology_photosynthesis",
                title = "Photosynthesis",
                description = "Understand how plants make their own food using sunlight.",
                videoUrl = "https://www.youtube.com/watch?v=example9", // Replace with actual URLs
                duration = "10:45",
                subject = "Biology",
                topic = "Plant Biology",
                difficulty = VideoDifficulty.INTERMEDIATE
            )
        )
    }
    
    private fun getComputerScienceVideos(): List<VideoContent> {
        return listOf(
            VideoContent(
                id = "cs_computer_basics",
                title = "How Computers Work",
                description = "Learn about the basic components and functions of computers.",
                videoUrl = "https://www.youtube.com/watch?v=example10", // Replace with actual URLs
                duration = "12:15",
                subject = "Computer Science",
                topic = "Computer Basics",
                difficulty = VideoDifficulty.BEGINNER
            ),
            VideoContent(
                id = "cs_binary",
                title = "Binary Number System",
                description = "Understand how computers use binary numbers to process information.",
                videoUrl = "https://www.youtube.com/watch?v=example11", // Replace with actual URLs
                duration = "8:30",
                subject = "Computer Science",
                topic = "Number Systems",
                difficulty = VideoDifficulty.BEGINNER
            ),
            VideoContent(
                id = "cs_programming",
                title = "Introduction to Programming",
                description = "Get started with programming concepts and logical thinking.",
                videoUrl = "https://www.youtube.com/watch?v=example12", // Replace with actual URLs
                duration = "15:20",
                subject = "Computer Science",
                topic = "Programming",
                difficulty = VideoDifficulty.INTERMEDIATE
            )
        )
    }
}
