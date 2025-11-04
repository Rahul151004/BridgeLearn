package rbhat.bridgelearn.io.data.repository

import rbhat.bridgelearn.io.data.models.*

class CourseRepository {
    
    fun getAllCourses(): List<Course> {
        return listOf(
            getPhysicsCourses(),
            getChemistryCourses(),
            getBiologyCourses(),
            getComputerScienceCourses()
        ).flatten()
    }
    
    fun getCoursesBySubject(subject: String): List<Course> {
        return getAllCourses().filter { it.subject.equals(subject, ignoreCase = true) }
    }
    
    fun getCourseById(id: String): Course? {
        return getAllCourses().find { it.id == id }
    }
    
    private fun getPhysicsCourses(): List<Course> {
        return listOf(
            Course(
                id = "physics_forces_motion",
                title = "Forces and Motion Fundamentals",
                subject = "Physics",
                description = "Master the basics of forces, motion, and Newton's laws through interactive simulations and real-world examples.",
                difficulty = CourseDifficulty.BEGINNER,
                estimatedDuration = 120,
                tags = listOf("Forces", "Motion", "Newton's Laws", "Mechanics"),
                modules = listOf(
                    CourseModule(
                        id = "fm1",
                        title = "Introduction to Forces",
                        description = "Learn what forces are and how they affect objects",
                        type = ModuleType.VIDEO,
                        duration = 15,
                        content = ModuleContent.VideoContent(
                            videoUrl = "forces_intro.mp4",
                            keyPoints = listOf(
                                "Force is a push or pull",
                                "Forces can change motion",
                                "Forces are measured in Newtons",
                                "Forces have direction and magnitude"
                            )
                        )
                    ),
                    CourseModule(
                        id = "fm2",
                        title = "Types of Forces",
                        description = "Explore different types of forces in nature",
                        type = ModuleType.READING,
                        duration = 20,
                        content = ModuleContent.ReadingContent(
                            text = """
                            # Types of Forces
                            
                            ## Contact Forces
                            Contact forces occur when objects are physically touching:
                            
                            ### 1. Applied Force
                            - Force applied by a person or object
                            - Example: Pushing a box across the floor
                            
                            ### 2. Friction Force
                            - Opposes motion between surfaces
                            - Types: Static, Kinetic, Rolling
                            - Example: Brakes stopping a car
                            
                            ### 3. Normal Force
                            - Perpendicular force from a surface
                            - Prevents objects from falling through surfaces
                            - Example: Table supporting a book
                            
                            ## Non-Contact Forces
                            Forces that act at a distance:
                            
                            ### 1. Gravitational Force
                            - Attraction between masses
                            - Always attractive, never repulsive
                            - Example: Earth pulling objects downward
                            
                            ### 2. Magnetic Force
                            - Force between magnetic objects
                            - Can be attractive or repulsive
                            - Example: Magnets attracting iron
                            
                            ### 3. Electric Force
                            - Force between charged objects
                            - Can be attractive or repulsive
                            - Example: Static electricity
                            """.trimIndent(),
                            keyTerms = mapOf(
                                "Contact Force" to "Force that requires physical contact between objects",
                                "Non-Contact Force" to "Force that acts at a distance without physical contact",
                                "Friction" to "Force that opposes motion between surfaces",
                                "Normal Force" to "Force perpendicular to a surface"
                            )
                        )
                    ),
                    CourseModule(
                        id = "fm3",
                        title = "Force Simulation Lab",
                        description = "Interactive simulation to experiment with forces",
                        type = ModuleType.SIMULATION,
                        duration = 25,
                        content = ModuleContent.SimulationContent(
                            simulationType = "force_vectors",
                            instructions = "Drag force vectors to see how they combine and affect object motion",
                            parameters = mapOf(
                                "maxForce" to 100,
                                "showVectors" to true,
                                "showResultant" to true
                            )
                        )
                    ),
                    CourseModule(
                        id = "fm4",
                        title = "Newton's First Law",
                        description = "Law of Inertia - objects at rest stay at rest",
                        type = ModuleType.INTERACTIVE,
                        duration = 20,
                        content = ModuleContent.InteractiveContent(
                            instructions = "Complete the activities to understand Newton's First Law",
                            activities = listOf(
                                Activity(
                                    id = "n1_activity1",
                                    title = "Identify Inertia Examples",
                                    description = "Drag examples to the correct category",
                                    type = ActivityType.DRAG_DROP,
                                    data = mapOf(
                                        "categories" to listOf("Shows Inertia", "Doesn't Show Inertia"),
                                        "items" to listOf(
                                            "Car passenger jerks forward when brakes are applied",
                                            "Ball rolling on grass gradually stops",
                                            "Coin stays in place when paper is pulled quickly",
                                            "Book sliding off a tilted table"
                                        )
                                    )
                                )
                            )
                        )
                    ),
                    CourseModule(
                        id = "fm5",
                        title = "Newton's Second Law",
                        description = "F = ma - Force equals mass times acceleration",
                        type = ModuleType.SIMULATION,
                        duration = 30,
                        content = ModuleContent.SimulationContent(
                            simulationType = "force_acceleration",
                            instructions = "Adjust force and mass to see how acceleration changes",
                            parameters = mapOf(
                                "maxForce" to 200,
                                "maxMass" to 50,
                                "showGraph" to true
                            )
                        )
                    ),
                    CourseModule(
                        id = "fm6",
                        title = "Forces Assessment",
                        description = "Test your understanding of forces and motion",
                        type = ModuleType.ASSESSMENT,
                        duration = 15,
                        content = ModuleContent.AssessmentContent(
                            questions = listOf(
                                QuizQuestion(
                                    id = "fa1",
                                    question = "What is the unit of force?",
                                    options = listOf("Newton", "Joule", "Watt", "Pascal"),
                                    correctAnswer = "Newton",
                                    explanation = "Force is measured in Newtons (N).",
                                    difficulty = QuestionDifficulty.EASY,
                                    topic = "Forces"
                                ),
                                QuizQuestion(
                                    id = "fa2",
                                    question = "According to Newton's second law, if mass doubles and force stays the same, acceleration:",
                                    options = listOf("Doubles", "Halves", "Stays the same", "Becomes zero"),
                                    correctAnswer = "Halves",
                                    explanation = "F = ma, so if mass doubles and force stays constant, acceleration must halve.",
                                    difficulty = QuestionDifficulty.MEDIUM,
                                    topic = "Newton's Laws"
                                )
                            ),
                            passingScore = 75
                        )
                    )
                )
            ),
            Course(
                id = "physics_energy_work",
                title = "Energy and Work",
                subject = "Physics",
                description = "Understand energy transformations, work, and power in everyday situations.",
                difficulty = CourseDifficulty.INTERMEDIATE,
                estimatedDuration = 90,
                prerequisites = listOf("physics_forces_motion"),
                tags = listOf("Energy", "Work", "Power", "Conservation"),
                modules = listOf(
                    CourseModule(
                        id = "ew1",
                        title = "What is Energy?",
                        description = "Introduction to energy and its forms",
                        type = ModuleType.VIDEO,
                        duration = 15,
                        content = ModuleContent.VideoContent(
                            videoUrl = "energy_intro.mp4",
                            keyPoints = listOf(
                                "Energy is the ability to do work",
                                "Energy comes in many forms",
                                "Energy can be transferred and transformed",
                                "Energy is measured in Joules"
                            )
                        )
                    ),
                    CourseModule(
                        id = "ew2",
                        title = "Kinetic and Potential Energy",
                        description = "Learn about the two main types of mechanical energy",
                        type = ModuleType.SIMULATION,
                        duration = 25,
                        content = ModuleContent.SimulationContent(
                            simulationType = "energy_transformation",
                            instructions = "Watch how energy transforms between kinetic and potential",
                            parameters = mapOf(
                                "showEnergyBars" to true,
                                "showFormulas" to true,
                                "allowUserControl" to true
                            )
                        )
                    ),
                    CourseModule(
                        id = "ew3",
                        title = "Conservation of Energy",
                        description = "Energy cannot be created or destroyed, only transformed",
                        type = ModuleType.READING,
                        duration = 20,
                        content = ModuleContent.ReadingContent(
                            text = """
                            # Law of Conservation of Energy
                            
                            The law of conservation of energy states that energy cannot be created or destroyed, only transformed from one form to another.
                            
                            ## Examples of Energy Transformation
                            
                            ### Pendulum
                            - At the highest point: Maximum potential energy, zero kinetic energy
                            - At the lowest point: Maximum kinetic energy, minimum potential energy
                            - Total energy remains constant (ignoring friction)
                            
                            ### Roller Coaster
                            - Top of hill: High potential energy
                            - Bottom of hill: High kinetic energy
                            - Energy transforms continuously between potential and kinetic
                            
                            ### Hydroelectric Dam
                            - Water at height has potential energy
                            - Falling water converts to kinetic energy
                            - Turbines convert kinetic energy to electrical energy
                            """.trimIndent(),
                            keyTerms = mapOf(
                                "Conservation of Energy" to "Energy cannot be created or destroyed, only transformed",
                                "Energy Transformation" to "The process of changing energy from one form to another"
                            )
                        )
                    )
                )
            )
        )
    }
    
    private fun getChemistryCourses(): List<Course> {
        return listOf(
            Course(
                id = "chemistry_atoms_elements",
                title = "Atoms and Elements",
                subject = "Chemistry",
                description = "Discover the building blocks of matter and explore the periodic table.",
                difficulty = CourseDifficulty.BEGINNER,
                estimatedDuration = 100,
                tags = listOf("Atoms", "Elements", "Periodic Table", "Atomic Structure"),
                modules = listOf(
                    CourseModule(
                        id = "ae1",
                        title = "What are Atoms?",
                        description = "Introduction to atomic structure",
                        type = ModuleType.VIDEO,
                        duration = 15,
                        content = ModuleContent.VideoContent(
                            videoUrl = "atoms_intro.mp4",
                            keyPoints = listOf(
                                "Atoms are the smallest units of matter",
                                "Atoms contain protons, neutrons, and electrons",
                                "Protons are positive, electrons are negative",
                                "Neutrons have no charge"
                            )
                        )
                    ),
                    CourseModule(
                        id = "ae2",
                        title = "Build an Atom",
                        description = "Interactive atom building simulation",
                        type = ModuleType.SIMULATION,
                        duration = 20,
                        content = ModuleContent.SimulationContent(
                            simulationType = "atom_builder",
                            instructions = "Drag protons, neutrons, and electrons to build different atoms",
                            parameters = mapOf(
                                "maxAtomicNumber" to 20,
                                "showCharges" to true,
                                "showMass" to true
                            )
                        )
                    ),
                    CourseModule(
                        id = "ae3",
                        title = "The Periodic Table",
                        description = "Explore the organization of elements",
                        type = ModuleType.INTERACTIVE,
                        duration = 25,
                        content = ModuleContent.InteractiveContent(
                            instructions = "Complete activities to learn about the periodic table",
                            activities = listOf(
                                Activity(
                                    id = "pt_activity1",
                                    title = "Element Matching",
                                    description = "Match elements with their symbols",
                                    type = ActivityType.MATCHING,
                                    data = mapOf(
                                        "pairs" to mapOf(
                                            "Hydrogen" to "H",
                                            "Oxygen" to "O",
                                            "Carbon" to "C",
                                            "Nitrogen" to "N",
                                            "Sodium" to "Na",
                                            "Chlorine" to "Cl"
                                        )
                                    )
                                )
                            )
                        )
                    )
                )
            )
        )
    }    

    private fun getBiologyCourses(): List<Course> {
        return listOf(
            Course(
                id = "biology_cells_life",
                title = "Cells: The Building Blocks of Life",
                subject = "Biology",
                description = "Explore cell structure, function, and the characteristics of living things.",
                difficulty = CourseDifficulty.BEGINNER,
                estimatedDuration = 110,
                tags = listOf("Cells", "Life", "Organelles", "Cell Theory"),
                modules = listOf(
                    CourseModule(
                        id = "cl1",
                        title = "What Makes Something Alive?",
                        description = "Characteristics of living organisms",
                        type = ModuleType.VIDEO,
                        duration = 15,
                        content = ModuleContent.VideoContent(
                            videoUrl = "life_characteristics.mp4",
                            keyPoints = listOf(
                                "Living things are made of cells",
                                "Living things grow and develop",
                                "Living things reproduce",
                                "Living things respond to environment",
                                "Living things use energy",
                                "Living things maintain homeostasis"
                            )
                        )
                    ),
                    CourseModule(
                        id = "cl2",
                        title = "Cell Theory",
                        description = "The fundamental principles of cell biology",
                        type = ModuleType.READING,
                        duration = 20,
                        content = ModuleContent.ReadingContent(
                            text = """
                            # Cell Theory
                            
                            The cell theory consists of three main principles:
                            
                            ## 1. All living things are made of one or more cells
                            - Unicellular organisms: bacteria, some protists
                            - Multicellular organisms: plants, animals, fungi
                            
                            ## 2. The cell is the basic unit of life
                            - Cells are the smallest units that can be considered alive
                            - All life processes occur within cells
                            
                            ## 3. All cells come from existing cells
                            - Cells reproduce through cell division
                            - New cells are not spontaneously generated
                            
                            ## Historical Development
                            - Robert Hooke (1665): First observed cells in cork
                            - Anton van Leeuwenhoek (1670s): First observed living cells
                            - Matthias Schleiden (1838): All plants are made of cells
                            - Theodor Schwann (1839): All animals are made of cells
                            - Rudolf Virchow (1855): All cells come from existing cells
                            """.trimIndent(),
                            keyTerms = mapOf(
                                "Cell Theory" to "Three principles that describe the properties of cells",
                                "Unicellular" to "Made of only one cell",
                                "Multicellular" to "Made of many cells"
                            )
                        )
                    ),
                    CourseModule(
                        id = "cl3",
                        title = "Virtual Microscope Lab",
                        description = "Observe different types of cells under a microscope",
                        type = ModuleType.SIMULATION,
                        duration = 30,
                        content = ModuleContent.SimulationContent(
                            simulationType = "virtual_microscope",
                            instructions = "Use the virtual microscope to observe plant and animal cells",
                            parameters = mapOf(
                                "magnifications" to listOf(40, 100, 400, 1000),
                                "specimens" to listOf("onion_skin", "cheek_cells", "leaf_cells", "bacteria"),
                                "showLabels" to false
                            )
                        )
                    ),
                    CourseModule(
                        id = "cl4",
                        title = "Cell Organelles",
                        description = "Learn about the parts of a cell and their functions",
                        type = ModuleType.INTERACTIVE,
                        duration = 25,
                        content = ModuleContent.InteractiveContent(
                            instructions = "Label the cell organelles and learn their functions",
                            activities = listOf(
                                Activity(
                                    id = "organelle_labeling",
                                    title = "Label the Cell",
                                    description = "Drag labels to the correct organelles",
                                    type = ActivityType.LABELING,
                                    data = mapOf(
                                        "cellType" to "animal",
                                        "organelles" to listOf(
                                            "nucleus", "mitochondria", "ribosomes", 
                                            "endoplasmic_reticulum", "golgi_apparatus", "lysosomes"
                                        )
                                    )
                                )
                            )
                        )
                    )
                )
            ),
            Course(
                id = "biology_human_systems",
                title = "Human Body Systems",
                subject = "Biology",
                description = "Explore how different systems work together to keep the human body functioning.",
                difficulty = CourseDifficulty.INTERMEDIATE,
                estimatedDuration = 150,
                prerequisites = listOf("biology_cells_life"),
                tags = listOf("Human Body", "Systems", "Organs", "Health"),
                modules = listOf(
                    CourseModule(
                        id = "hs1",
                        title = "Body Organization",
                        description = "From cells to organ systems",
                        type = ModuleType.VIDEO,
                        duration = 15,
                        content = ModuleContent.VideoContent(
                            videoUrl = "body_organization.mp4",
                            keyPoints = listOf(
                                "Cells → Tissues → Organs → Organ Systems → Organism",
                                "Different types of tissues have different functions",
                                "Organs work together in systems",
                                "Systems work together to maintain life"
                            )
                        )
                    ),
                    CourseModule(
                        id = "hs2",
                        title = "Circulatory System",
                        description = "How blood travels through your body",
                        type = ModuleType.SIMULATION,
                        duration = 25,
                        content = ModuleContent.SimulationContent(
                            simulationType = "blood_flow",
                            instructions = "Follow the path of blood through the circulatory system",
                            parameters = mapOf(
                                "showHeartChambers" to true,
                                "showBloodVessels" to true,
                                "animateFlow" to true
                            )
                        )
                    )
                )
            )
        )
    }
    
    private fun getComputerScienceCourses(): List<Course> {
        return listOf(
            Course(
                id = "cs_computer_basics",
                title = "Computer Fundamentals",
                subject = "Computer Science",
                description = "Learn the basics of how computers work and their components.",
                difficulty = CourseDifficulty.BEGINNER,
                estimatedDuration = 80,
                tags = listOf("Hardware", "Software", "Computing", "Technology"),
                modules = listOf(
                    CourseModule(
                        id = "cb1",
                        title = "What is a Computer?",
                        description = "Introduction to computers and their uses",
                        type = ModuleType.VIDEO,
                        duration = 15,
                        content = ModuleContent.VideoContent(
                            videoUrl = "computer_intro.mp4",
                            keyPoints = listOf(
                                "Computers process information",
                                "Computers follow instructions (programs)",
                                "Computers can store and retrieve data",
                                "Computers help us solve problems"
                            )
                        )
                    ),
                    CourseModule(
                        id = "cb2",
                        title = "Computer Hardware",
                        description = "Physical components of a computer",
                        type = ModuleType.INTERACTIVE,
                        duration = 20,
                        content = ModuleContent.InteractiveContent(
                            instructions = "Learn about computer components by building a virtual computer",
                            activities = listOf(
                                Activity(
                                    id = "build_computer",
                                    title = "Build a Computer",
                                    description = "Drag components to build a complete computer system",
                                    type = ActivityType.DRAG_DROP,
                                    data = mapOf(
                                        "components" to listOf(
                                            "CPU", "RAM", "Hard Drive", "Motherboard", 
                                            "Power Supply", "Monitor", "Keyboard", "Mouse"
                                        ),
                                        "categories" to listOf("Input", "Processing", "Storage", "Output")
                                    )
                                )
                            )
                        )
                    ),
                    CourseModule(
                        id = "cb3",
                        title = "Binary Number System",
                        description = "How computers represent information",
                        type = ModuleType.SIMULATION,
                        duration = 25,
                        content = ModuleContent.SimulationContent(
                            simulationType = "binary_converter",
                            instructions = "Convert between decimal and binary numbers",
                            parameters = mapOf(
                                "maxNumber" to 255,
                                "showSteps" to true,
                                "allowPractice" to true
                            )
                        )
                    )
                )
            ),
            Course(
                id = "cs_programming_intro",
                title = "Introduction to Programming",
                subject = "Computer Science",
                description = "Learn the basics of programming and computational thinking.",
                difficulty = CourseDifficulty.INTERMEDIATE,
                estimatedDuration = 120,
                prerequisites = listOf("cs_computer_basics"),
                tags = listOf("Programming", "Logic", "Algorithms", "Problem Solving"),
                modules = listOf(
                    CourseModule(
                        id = "pi1",
                        title = "What is Programming?",
                        description = "Introduction to programming concepts",
                        type = ModuleType.VIDEO,
                        duration = 15,
                        content = ModuleContent.VideoContent(
                            videoUrl = "programming_intro.mp4",
                            keyPoints = listOf(
                                "Programming is giving instructions to computers",
                                "Programs are written in programming languages",
                                "Algorithms are step-by-step solutions",
                                "Programming helps automate tasks"
                            )
                        )
                    ),
                    CourseModule(
                        id = "pi2",
                        title = "Visual Programming",
                        description = "Learn programming concepts using visual blocks",
                        type = ModuleType.SIMULATION,
                        duration = 30,
                        content = ModuleContent.SimulationContent(
                            simulationType = "block_programming",
                            instructions = "Drag and drop blocks to create simple programs",
                            parameters = mapOf(
                                "blockTypes" to listOf("move", "turn", "repeat", "if"),
                                "character" to "robot",
                                "showCode" to true
                            )
                        )
                    )
                )
            )
        )
    }
}
