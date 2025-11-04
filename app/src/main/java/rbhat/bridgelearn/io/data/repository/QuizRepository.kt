package rbhat.bridgelearn.io.data.repository

import rbhat.bridgelearn.io.data.models.*

class QuizRepository {
    
    fun getAllQuizzes(): List<Quiz> {
        return listOf(
            // Physics Quizzes
            getPhysicsQuizzes(),
            // Chemistry Quizzes
            getChemistryQuizzes(),
            // Biology Quizzes
            getBiologyQuizzes(),
            // Computer Science Quizzes
            getComputerScienceQuizzes()
        ).flatten()
    }
    
    fun getQuizzesBySubject(subject: String): List<Quiz> {
        return getAllQuizzes().filter { it.subject.equals(subject, ignoreCase = true) }
    }
    
    fun getQuizById(id: String): Quiz? {
        return getAllQuizzes().find { it.id == id }
    }
    
    private fun getPhysicsQuizzes(): List<Quiz> {
        return listOf(
            // Quiz 1: Forces and Motion - Beginner
            Quiz(
                id = "physics_forces_basic",
                title = "Forces and Motion - Basics",
                subject = "Physics",
                difficulty = QuizDifficulty.BEGINNER,
                timeLimit = 15,
                description = "Test your understanding of basic forces and motion concepts",
                questions = listOf(
                    QuizQuestion(
                        id = "pf1",
                        question = "What is the unit of force?",
                        options = listOf("Newton", "Joule", "Watt", "Pascal"),
                        correctAnswer = "Newton",
                        explanation = "Force is measured in Newtons (N), named after Sir Isaac Newton.",
                        difficulty = QuestionDifficulty.EASY,
                        topic = "Forces"
                    ),
                    QuizQuestion(
                        id = "pf2",
                        question = "According to Newton's first law, an object at rest will:",
                        options = listOf(
                            "Always start moving",
                            "Stay at rest unless acted upon by a force",
                            "Move in a circle",
                            "Accelerate constantly"
                        ),
                        correctAnswer = "Stay at rest unless acted upon by a force",
                        explanation = "Newton's first law states that objects at rest stay at rest unless acted upon by an unbalanced force.",
                        difficulty = QuestionDifficulty.MEDIUM,
                        topic = "Newton's Laws"
                    ),
                    QuizQuestion(
                        id = "pf3",
                        question = "If you push a box with 10N force and friction opposes with 3N, what is the net force?",
                        options = listOf("13N", "7N", "10N", "3N"),
                        correctAnswer = "7N",
                        explanation = "Net force = Applied force - Friction = 10N - 3N = 7N",
                        difficulty = QuestionDifficulty.MEDIUM,
                        topic = "Forces"
                    ),
                    QuizQuestion(
                        id = "pf4",
                        question = "What happens to the acceleration of an object if the net force doubles?",
                        options = listOf(
                            "Acceleration halves",
                            "Acceleration doubles",
                            "Acceleration stays the same",
                            "Acceleration becomes zero"
                        ),
                        correctAnswer = "Acceleration doubles",
                        explanation = "According to F = ma, if force doubles and mass stays constant, acceleration doubles.",
                        difficulty = QuestionDifficulty.HARD,
                        topic = "Newton's Laws"
                    ),
                    QuizQuestion(
                        id = "pf5",
                        question = "Which of the following is an example of balanced forces?",
                        options = listOf(
                            "A car accelerating",
                            "A book resting on a table",
                            "A ball falling down",
                            "A rocket launching"
                        ),
                        correctAnswer = "A book resting on a table",
                        explanation = "A book on a table has balanced forces - gravity pulls down, normal force pushes up.",
                        difficulty = QuestionDifficulty.EASY,
                        topic = "Forces"
                    )
                )
            ),
            
            // Quiz 2: Energy and Work - Intermediate
            Quiz(
                id = "physics_energy_work",
                title = "Energy and Work",
                subject = "Physics",
                difficulty = QuizDifficulty.INTERMEDIATE,
                timeLimit = 20,
                description = "Explore the fundamental concepts of energy, work, and power",
                questions = listOf(
                    QuizQuestion(
                        id = "pe1",
                        question = "What is the unit of energy?",
                        options = listOf("Newton", "Joule", "Watt", "Pascal"),
                        correctAnswer = "Joule",
                        explanation = "Energy is measured in Joules (J), named after James Prescott Joule.",
                        difficulty = QuestionDifficulty.EASY,
                        topic = "Energy"
                    ),
                    QuizQuestion(
                        id = "pe2",
                        question = "A 2kg ball is lifted 5m high. What is its potential energy? (g = 10 m/s²)",
                        options = listOf("10 J", "100 J", "50 J", "25 J"),
                        correctAnswer = "100 J",
                        explanation = "PE = mgh = 2kg × 10m/s² × 5m = 100 J",
                        difficulty = QuestionDifficulty.MEDIUM,
                        topic = "Potential Energy"
                    ),
                    QuizQuestion(
                        id = "pe3",
                        question = "What happens to kinetic energy when velocity doubles?",
                        options = listOf("Doubles", "Quadruples", "Halves", "Stays same"),
                        correctAnswer = "Quadruples",
                        explanation = "KE = ½mv². If v doubles, v² becomes 4 times larger, so KE quadruples.",
                        difficulty = QuestionDifficulty.HARD,
                        topic = "Kinetic Energy"
                    ),
                    QuizQuestion(
                        id = "pe4",
                        question = "Work is done when:",
                        options = listOf(
                            "Force is applied",
                            "Object moves",
                            "Force is applied AND object moves in direction of force",
                            "Object is at rest"
                        ),
                        correctAnswer = "Force is applied AND object moves in direction of force",
                        explanation = "Work = Force × Distance, but only when force and displacement are in the same direction.",
                        difficulty = QuestionDifficulty.MEDIUM,
                        topic = "Work"
                    ),
                    QuizQuestion(
                        id = "pe5",
                        question = "What is power?",
                        options = listOf("Force × Distance", "Work ÷ Time", "Mass × Acceleration", "Energy × Time"),
                        correctAnswer = "Work ÷ Time",
                        explanation = "Power is the rate of doing work, measured as Work divided by Time.",
                        difficulty = QuestionDifficulty.EASY,
                        topic = "Power"
                    )
                )
            ),
            Quiz(
                id = "physics_energy_basic",
                title = "Energy and Work",
                subject = "Physics",
                difficulty = QuizDifficulty.BEGINNER,
                timeLimit = 20,
                description = "Explore concepts of energy, work, and power",
                questions = listOf(
                    QuizQuestion(
                        id = "pe1",
                        question = "What is the unit of energy?",
                        options = listOf("Newton", "Joule", "Watt", "Meter"),
                        correctAnswer = "Joule",
                        explanation = "Energy is measured in Joules (J), named after James Prescott Joule.",
                        difficulty = QuestionDifficulty.EASY,
                        topic = "Energy"
                    ),
                    QuizQuestion(
                        id = "pe2",
                        question = "A ball at the top of a hill has what type of energy?",
                        options = listOf("Kinetic energy", "Potential energy", "Heat energy", "Sound energy"),
                        correctAnswer = "Potential energy",
                        explanation = "Objects at height have gravitational potential energy due to their position.",
                        difficulty = QuestionDifficulty.EASY,
                        topic = "Energy"
                    ),
                    QuizQuestion(
                        id = "pe3",
                        question = "According to the law of conservation of energy:",
                        options = listOf(
                            "Energy can be created",
                            "Energy can be destroyed",
                            "Energy cannot be created or destroyed, only transformed",
                            "Energy always increases"
                        ),
                        correctAnswer = "Energy cannot be created or destroyed, only transformed",
                        explanation = "The law of conservation of energy states that energy cannot be created or destroyed, only converted from one form to another.",
                        difficulty = QuestionDifficulty.MEDIUM,
                        topic = "Energy"
                    ),
                    QuizQuestion(
                        id = "pe4",
                        question = "If you lift a 2kg object 3 meters high, how much work do you do? (g = 10 m/s²)",
                        options = listOf("6 J", "60 J", "20 J", "30 J"),
                        correctAnswer = "60 J",
                        explanation = "Work = Force × Distance = (mass × gravity) × height = 2 × 10 × 3 = 60 J",
                        difficulty = QuestionDifficulty.HARD,
                        topic = "Work and Energy"
                    ),
                    QuizQuestion(
                        id = "pe5",
                        question = "Power is defined as:",
                        options = listOf(
                            "Force × Distance",
                            "Work ÷ Time",
                            "Mass × Acceleration",
                            "Energy × Time"
                        ),
                        correctAnswer = "Work ÷ Time",
                        explanation = "Power is the rate of doing work, measured as Work divided by Time.",
                        difficulty = QuestionDifficulty.MEDIUM,
                        topic = "Power"
                    )
                )
            ),
            
            // Quiz 3: Electricity and Magnetism - Advanced
            Quiz(
                id = "physics_electricity_magnetism",
                title = "Electricity and Magnetism",
                subject = "Physics",
                difficulty = QuizDifficulty.ADVANCED,
                timeLimit = 25,
                description = "Advanced concepts in electricity, magnetism, and electromagnetic fields",
                questions = listOf(
                    QuizQuestion(
                        id = "pem1",
                        question = "What is the unit of electric current?",
                        options = listOf("Volt", "Ampere", "Ohm", "Watt"),
                        correctAnswer = "Ampere",
                        explanation = "Electric current is measured in Amperes (A), named after André-Marie Ampère.",
                        difficulty = QuestionDifficulty.EASY,
                        topic = "Electricity"
                    ),
                    QuizQuestion(
                        id = "pem2",
                        question = "According to Ohm's law, V = I × R. If voltage is 12V and resistance is 4Ω, what is the current?",
                        options = listOf("3A", "48A", "8A", "16A"),
                        correctAnswer = "3A",
                        explanation = "Using Ohm's law: I = V/R = 12V/4Ω = 3A",
                        difficulty = QuestionDifficulty.MEDIUM,
                        topic = "Ohm's Law"
                    ),
                    QuizQuestion(
                        id = "pem3",
                        question = "What creates a magnetic field around a wire?",
                        options = listOf("Voltage", "Electric current", "Resistance", "Power"),
                        correctAnswer = "Electric current",
                        explanation = "Moving electric charges (current) create magnetic fields around conductors.",
                        difficulty = QuestionDifficulty.MEDIUM,
                        topic = "Magnetism"
                    ),
                    QuizQuestion(
                        id = "pem4",
                        question = "In a series circuit with three 2Ω resistors, what is the total resistance?",
                        options = listOf("2Ω", "6Ω", "0.67Ω", "8Ω"),
                        correctAnswer = "6Ω",
                        explanation = "In series circuits, total resistance = R1 + R2 + R3 = 2 + 2 + 2 = 6Ω",
                        difficulty = QuestionDifficulty.HARD,
                        topic = "Circuits"
                    ),
                    QuizQuestion(
                        id = "pem5",
                        question = "What happens when like magnetic poles are brought together?",
                        options = listOf("They attract", "They repel", "Nothing happens", "They create sparks"),
                        correctAnswer = "They repel",
                        explanation = "Like magnetic poles (N-N or S-S) repel each other, while opposite poles attract.",
                        difficulty = QuestionDifficulty.EASY,
                        topic = "Magnetism"
                    )
                )
            ),
            
            // Quiz 4: Light and Optics - Intermediate
            Quiz(
                id = "physics_light_optics",
                title = "Light and Optics",
                subject = "Physics",
                difficulty = QuizDifficulty.INTERMEDIATE,
                timeLimit = 18,
                description = "Understanding light behavior, reflection, refraction, and optical instruments",
                questions = listOf(
                    QuizQuestion(
                        id = "plo1",
                        question = "What is the speed of light in vacuum?",
                        options = listOf("3 × 10⁸ m/s", "3 × 10⁶ m/s", "3 × 10¹⁰ m/s", "3 × 10⁴ m/s"),
                        correctAnswer = "3 × 10⁸ m/s",
                        explanation = "The speed of light in vacuum is approximately 3 × 10⁸ meters per second.",
                        difficulty = QuestionDifficulty.EASY,
                        topic = "Light"
                    ),
                    QuizQuestion(
                        id = "plo2",
                        question = "When light passes from air into water, it:",
                        options = listOf("Speeds up", "Slows down", "Maintains same speed", "Stops completely"),
                        correctAnswer = "Slows down",
                        explanation = "Light slows down when entering a denser medium like water due to higher refractive index.",
                        difficulty = QuestionDifficulty.MEDIUM,
                        topic = "Refraction"
                    ),
                    QuizQuestion(
                        id = "plo3",
                        question = "The law of reflection states that the angle of incidence equals the:",
                        options = listOf("Angle of refraction", "Angle of reflection", "Critical angle", "Brewster angle"),
                        correctAnswer = "Angle of reflection",
                        explanation = "The law of reflection: angle of incidence = angle of reflection, both measured from the normal.",
                        difficulty = QuestionDifficulty.EASY,
                        topic = "Reflection"
                    ),
                    QuizQuestion(
                        id = "plo4",
                        question = "Which type of lens is used to correct nearsightedness?",
                        options = listOf("Convex lens", "Concave lens", "Cylindrical lens", "Bifocal lens"),
                        correctAnswer = "Concave lens",
                        explanation = "Concave (diverging) lenses spread out light rays, helping nearsighted people see distant objects clearly.",
                        difficulty = QuestionDifficulty.HARD,
                        topic = "Lenses"
                    ),
                    QuizQuestion(
                        id = "plo5",
                        question = "What causes white light to separate into colors in a prism?",
                        options = listOf("Reflection", "Dispersion", "Absorption", "Polarization"),
                        correctAnswer = "Dispersion",
                        explanation = "Dispersion occurs because different colors of light have different wavelengths and bend at different angles.",
                        difficulty = QuestionDifficulty.MEDIUM,
                        topic = "Dispersion"
                    )
                )
            ),
            
            // Quiz 5: Heat and Temperature - Beginner
            Quiz(
                id = "physics_heat_temperature",
                title = "Heat and Temperature",
                subject = "Physics",
                difficulty = QuizDifficulty.BEGINNER,
                timeLimit = 15,
                description = "Fundamental concepts of heat, temperature, and thermal energy transfer",
                questions = listOf(
                    QuizQuestion(
                        id = "pht1",
                        question = "What is the difference between heat and temperature?",
                        options = listOf(
                            "They are the same thing",
                            "Heat is energy transfer, temperature measures average kinetic energy",
                            "Temperature is energy transfer, heat measures average kinetic energy",
                            "Heat is always higher than temperature"
                        ),
                        correctAnswer = "Heat is energy transfer, temperature measures average kinetic energy",
                        explanation = "Heat is energy in transit, while temperature measures the average kinetic energy of particles.",
                        difficulty = QuestionDifficulty.MEDIUM,
                        topic = "Heat and Temperature"
                    ),
                    QuizQuestion(
                        id = "pht2",
                        question = "At what temperature does water freeze?",
                        options = listOf("0°C", "32°C", "100°C", "-32°C"),
                        correctAnswer = "0°C",
                        explanation = "Water freezes at 0°C (32°F) under standard atmospheric pressure.",
                        difficulty = QuestionDifficulty.EASY,
                        topic = "Temperature"
                    ),
                    QuizQuestion(
                        id = "pht3",
                        question = "Which method of heat transfer does NOT require matter?",
                        options = listOf("Conduction", "Convection", "Radiation", "All require matter"),
                        correctAnswer = "Radiation",
                        explanation = "Radiation can transfer heat through empty space (like sunlight reaching Earth).",
                        difficulty = QuestionDifficulty.MEDIUM,
                        topic = "Heat Transfer"
                    ),
                    QuizQuestion(
                        id = "pht4",
                        question = "What happens to most materials when they are heated?",
                        options = listOf("They contract", "They expand", "They stay the same size", "They become lighter"),
                        correctAnswer = "They expand",
                        explanation = "Most materials expand when heated because particles move more and take up more space.",
                        difficulty = QuestionDifficulty.EASY,
                        topic = "Thermal Expansion"
                    ),
                    QuizQuestion(
                        id = "pht5",
                        question = "Good conductors of heat are usually also good conductors of:",
                        options = listOf("Sound", "Light", "Electricity", "Magnetism"),
                        correctAnswer = "Electricity",
                        explanation = "Materials with free electrons (like metals) conduct both heat and electricity well.",
                        difficulty = QuestionDifficulty.HARD,
                        topic = "Thermal Conductivity"
                    )
                )
            ),
            
            // Quiz 6: Pressure and Fluids - Intermediate
            Quiz(
                id = "physics_pressure_fluids",
                title = "Pressure and Fluids",
                subject = "Physics",
                difficulty = QuizDifficulty.INTERMEDIATE,
                timeLimit = 20,
                description = "Understanding pressure, buoyancy, and fluid mechanics principles",
                questions = listOf(
                    QuizQuestion(
                        id = "ppf1",
                        question = "What is the formula for pressure?",
                        options = listOf("P = F × A", "P = F ÷ A", "P = A ÷ F", "P = F + A"),
                        correctAnswer = "P = F ÷ A",
                        explanation = "Pressure equals Force divided by Area (P = F/A).",
                        difficulty = QuestionDifficulty.EASY,
                        topic = "Pressure"
                    ),
                    QuizQuestion(
                        id = "ppf2",
                        question = "According to Archimedes' principle, the buoyant force equals:",
                        options = listOf(
                            "Weight of the object",
                            "Weight of displaced fluid",
                            "Volume of the object",
                            "Density of the object"
                        ),
                        correctAnswer = "Weight of displaced fluid",
                        explanation = "Archimedes' principle: buoyant force equals the weight of the fluid displaced by the object.",
                        difficulty = QuestionDifficulty.MEDIUM,
                        topic = "Buoyancy"
                    ),
                    QuizQuestion(
                        id = "ppf3",
                        question = "Why do objects feel lighter in water?",
                        options = listOf(
                            "Water reduces gravity",
                            "Buoyant force acts upward",
                            "Water has no weight",
                            "Objects actually become lighter"
                        ),
                        correctAnswer = "Buoyant force acts upward",
                        explanation = "The upward buoyant force partially counteracts the downward gravitational force.",
                        difficulty = QuestionDifficulty.MEDIUM,
                        topic = "Buoyancy"
                    ),
                    QuizQuestion(
                        id = "ppf4",
                        question = "At sea level, atmospheric pressure is approximately:",
                        options = listOf("101,325 Pa", "1,013 Pa", "10,133 Pa", "1,013,250 Pa"),
                        correctAnswer = "101,325 Pa",
                        explanation = "Standard atmospheric pressure at sea level is 101,325 Pascals (1 atmosphere).",
                        difficulty = QuestionDifficulty.HARD,
                        topic = "Atmospheric Pressure"
                    ),
                    QuizQuestion(
                        id = "ppf5",
                        question = "Pascal's principle states that pressure applied to a confined fluid:",
                        options = listOf(
                            "Decreases with depth",
                            "Is transmitted equally in all directions",
                            "Only acts downward",
                            "Is absorbed by the container"
                        ),
                        correctAnswer = "Is transmitted equally in all directions",
                        explanation = "Pascal's principle: pressure applied to a confined fluid is transmitted undiminished in all directions.",
                        difficulty = QuestionDifficulty.HARD,
                        topic = "Pascal's Principle"
                    )
                )
            ),
            
            // Quiz 7: Simple Machines - Beginner
            Quiz(
                id = "physics_simple_machines",
                title = "Simple Machines",
                subject = "Physics",
                difficulty = QuizDifficulty.BEGINNER,
                timeLimit = 15,
                description = "Understanding levers, pulleys, inclined planes, and mechanical advantage",
                questions = listOf(
                    QuizQuestion(
                        id = "psm1",
                        question = "What is mechanical advantage?",
                        options = listOf(
                            "Output force ÷ Input force",
                            "Input force ÷ Output force",
                            "Output distance ÷ Input distance",
                            "Speed of the machine"
                        ),
                        correctAnswer = "Output force ÷ Input force",
                        explanation = "Mechanical advantage is the ratio of output force to input force.",
                        difficulty = QuestionDifficulty.MEDIUM,
                        topic = "Mechanical Advantage"
                    ),
                    QuizQuestion(
                        id = "psm2",
                        question = "Which of these is NOT a simple machine?",
                        options = listOf("Lever", "Pulley", "Inclined plane", "Computer"),
                        correctAnswer = "Computer",
                        explanation = "The six simple machines are: lever, pulley, inclined plane, wedge, screw, and wheel and axle.",
                        difficulty = QuestionDifficulty.EASY,
                        topic = "Simple Machines"
                    ),
                    QuizQuestion(
                        id = "psm3",
                        question = "A crowbar is an example of which type of lever?",
                        options = listOf("First class", "Second class", "Third class", "Fourth class"),
                        correctAnswer = "First class",
                        explanation = "A crowbar is a first-class lever with the fulcrum between the effort and load.",
                        difficulty = QuestionDifficulty.MEDIUM,
                        topic = "Levers"
                    ),
                    QuizQuestion(
                        id = "psm4",
                        question = "An inclined plane makes work easier by:",
                        options = listOf(
                            "Reducing the force needed",
                            "Reducing the distance traveled",
                            "Increasing the speed",
                            "Eliminating friction"
                        ),
                        correctAnswer = "Reducing the force needed",
                        explanation = "Inclined planes reduce the force needed by increasing the distance over which the force is applied.",
                        difficulty = QuestionDifficulty.EASY,
                        topic = "Inclined Plane"
                    ),
                    QuizQuestion(
                        id = "psm5",
                        question = "If a pulley system has a mechanical advantage of 4, and you apply 50N of force, what load can you lift?",
                        options = listOf("12.5N", "200N", "46N", "54N"),
                        correctAnswer = "200N",
                        explanation = "Load = Input force × Mechanical advantage = 50N × 4 = 200N",
                        difficulty = QuestionDifficulty.HARD,
                        topic = "Pulleys"
                    )
                )
            )
        )
    }
    
    private fun getChemistryQuizzes(): List<Quiz> {
        return listOf(
            Quiz(
                id = "chemistry_atoms_basic",
                title = "Atoms and Elements",
                subject = "Chemistry",
                difficulty = QuizDifficulty.BEGINNER,
                timeLimit = 15,
                description = "Learn about atomic structure and elements",
                questions = listOf(
                    QuizQuestion(
                        id = "ca1",
                        question = "What is the smallest unit of matter?",
                        options = listOf("Molecule", "Atom", "Electron", "Proton"),
                        correctAnswer = "Atom",
                        explanation = "An atom is the smallest unit of matter that retains the properties of an element.",
                        difficulty = QuestionDifficulty.EASY,
                        topic = "Atomic Structure"
                    ),
                    QuizQuestion(
                        id = "ca2",
                        question = "Which particle has a positive charge?",
                        options = listOf("Electron", "Neutron", "Proton", "Atom"),
                        correctAnswer = "Proton",
                        explanation = "Protons carry a positive electrical charge and are found in the nucleus.",
                        difficulty = QuestionDifficulty.EASY,
                        topic = "Atomic Structure"
                    ),
                    QuizQuestion(
                        id = "ca3",
                        question = "What determines the atomic number of an element?",
                        options = listOf(
                            "Number of neutrons",
                            "Number of protons",
                            "Number of electrons",
                            "Atomic mass"
                        ),
                        correctAnswer = "Number of protons",
                        explanation = "The atomic number is defined by the number of protons in the nucleus.",
                        difficulty = QuestionDifficulty.MEDIUM,
                        topic = "Periodic Table"
                    ),
                    QuizQuestion(
                        id = "ca4",
                        question = "Which element has the chemical symbol 'O'?",
                        options = listOf("Gold", "Oxygen", "Osmium", "Oganesson"),
                        correctAnswer = "Oxygen",
                        explanation = "Oxygen has the chemical symbol 'O' and atomic number 8.",
                        difficulty = QuestionDifficulty.EASY,
                        topic = "Elements"
                    ),
                    QuizQuestion(
                        id = "ca5",
                        question = "How many electrons can the first electron shell hold?",
                        options = listOf("2", "8", "18", "32"),
                        correctAnswer = "2",
                        explanation = "The first electron shell (K shell) can hold a maximum of 2 electrons.",
                        difficulty = QuestionDifficulty.MEDIUM,
                        topic = "Electron Configuration"
                    )
                )
            ),
            Quiz(
                id = "chemistry_acids_bases",
                title = "Acids and Bases",
                subject = "Chemistry",
                difficulty = QuizDifficulty.INTERMEDIATE,
                timeLimit = 20,
                description = "Test your knowledge of acids, bases, and pH",
                questions = listOf(
                    QuizQuestion(
                        id = "cab1",
                        question = "What is the pH of pure water?",
                        options = listOf("0", "7", "14", "1"),
                        correctAnswer = "7",
                        explanation = "Pure water has a pH of 7, which is neutral (neither acidic nor basic).",
                        difficulty = QuestionDifficulty.EASY,
                        topic = "pH Scale"
                    ),
                    QuizQuestion(
                        id = "cab2",
                        question = "Which of these is a strong acid?",
                        options = listOf("Vinegar", "Lemon juice", "Hydrochloric acid", "Coffee"),
                        correctAnswer = "Hydrochloric acid",
                        explanation = "Hydrochloric acid (HCl) is a strong acid that completely ionizes in water.",
                        difficulty = QuestionDifficulty.MEDIUM,
                        topic = "Acids"
                    ),
                    QuizQuestion(
                        id = "cab3",
                        question = "What happens when an acid reacts with a base?",
                        options = listOf(
                            "They form salt and water",
                            "They form gas",
                            "Nothing happens",
                            "They form more acid"
                        ),
                        correctAnswer = "They form salt and water",
                        explanation = "Acid + Base → Salt + Water. This is called a neutralization reaction.",
                        difficulty = QuestionDifficulty.MEDIUM,
                        topic = "Neutralization"
                    ),
                    QuizQuestion(
                        id = "cab4",
                        question = "Which indicator turns red in acidic solutions?",
                        options = listOf("Litmus paper", "Phenolphthalein", "Universal indicator", "All of the above"),
                        correctAnswer = "Litmus paper",
                        explanation = "Blue litmus paper turns red in acidic solutions.",
                        difficulty = QuestionDifficulty.MEDIUM,
                        topic = "Indicators"
                    ),
                    QuizQuestion(
                        id = "cab5",
                        question = "A solution with pH 3 is:",
                        options = listOf("Strongly basic", "Weakly basic", "Neutral", "Strongly acidic"),
                        correctAnswer = "Strongly acidic",
                        explanation = "pH 3 is well below 7, indicating a strongly acidic solution.",
                        difficulty = QuestionDifficulty.HARD,
                        topic = "pH Scale"
                    )
                )
            ),
            
            // Quiz 3: Chemical Bonding - Intermediate
            Quiz(
                id = "chemistry_chemical_bonding",
                title = "Chemical Bonding",
                subject = "Chemistry",
                difficulty = QuizDifficulty.INTERMEDIATE,
                timeLimit = 20,
                description = "Understanding ionic, covalent, and metallic bonds",
                questions = listOf(
                    QuizQuestion(
                        id = "ccb1",
                        question = "What type of bond forms between a metal and a non-metal?",
                        options = listOf("Covalent bond", "Ionic bond", "Metallic bond", "Hydrogen bond"),
                        correctAnswer = "Ionic bond",
                        explanation = "Ionic bonds form when electrons are transferred from metals to non-metals.",
                        difficulty = QuestionDifficulty.EASY,
                        topic = "Chemical Bonding"
                    ),
                    QuizQuestion(
                        id = "ccb2",
                        question = "In a covalent bond, atoms:",
                        options = listOf("Transfer electrons", "Share electrons", "Lose electrons", "Gain protons"),
                        correctAnswer = "Share electrons",
                        explanation = "Covalent bonds form when atoms share pairs of electrons.",
                        difficulty = QuestionDifficulty.EASY,
                        topic = "Covalent Bonding"
                    ),
                    QuizQuestion(
                        id = "ccb3",
                        question = "Which molecule has a double bond?",
                        options = listOf("H₂O", "NH₃", "O₂", "CH₄"),
                        correctAnswer = "O₂",
                        explanation = "Oxygen gas (O₂) has a double bond between the two oxygen atoms.",
                        difficulty = QuestionDifficulty.MEDIUM,
                        topic = "Multiple Bonds"
                    ),
                    QuizQuestion(
                        id = "ccb4",
                        question = "What determines the shape of a molecule?",
                        options = listOf("Number of atoms", "Electron pair repulsion", "Atomic mass", "Bond strength"),
                        correctAnswer = "Electron pair repulsion",
                        explanation = "VSEPR theory: electron pairs repel each other, determining molecular geometry.",
                        difficulty = QuestionDifficulty.HARD,
                        topic = "Molecular Geometry"
                    ),
                    QuizQuestion(
                        id = "ccb5",
                        question = "Which compound is held together by metallic bonding?",
                        options = listOf("NaCl", "H₂O", "Cu", "CO₂"),
                        correctAnswer = "Cu",
                        explanation = "Copper (Cu) is a metal held together by metallic bonding - a 'sea' of delocalized electrons.",
                        difficulty = QuestionDifficulty.MEDIUM,
                        topic = "Metallic Bonding"
                    )
                )
            ),
            
            // Quiz 4: Chemical Reactions - Advanced
            Quiz(
                id = "chemistry_reactions",
                title = "Chemical Reactions",
                subject = "Chemistry",
                difficulty = QuizDifficulty.ADVANCED,
                timeLimit = 25,
                description = "Types of reactions, balancing equations, and reaction rates",
                questions = listOf(
                    QuizQuestion(
                        id = "cr1",
                        question = "What type of reaction is: 2H₂ + O₂ → 2H₂O?",
                        options = listOf("Decomposition", "Synthesis", "Single replacement", "Double replacement"),
                        correctAnswer = "Synthesis",
                        explanation = "Synthesis (combination) reactions combine simpler substances to form more complex ones.",
                        difficulty = QuestionDifficulty.MEDIUM,
                        topic = "Reaction Types"
                    ),
                    QuizQuestion(
                        id = "cr2",
                        question = "In the reaction: Zn + CuSO₄ → ZnSO₄ + Cu, which element is oxidized?",
                        options = listOf("Zn", "Cu", "S", "O"),
                        correctAnswer = "Zn",
                        explanation = "Zinc loses electrons (is oxidized) while copper gains electrons (is reduced).",
                        difficulty = QuestionDifficulty.HARD,
                        topic = "Oxidation-Reduction"
                    ),
                    QuizQuestion(
                        id = "cr3",
                        question = "What does a catalyst do in a chemical reaction?",
                        options = listOf(
                            "Increases the yield",
                            "Lowers activation energy",
                            "Changes the products",
                            "Provides energy"
                        ),
                        correctAnswer = "Lowers activation energy",
                        explanation = "Catalysts lower the activation energy, making reactions proceed faster without being consumed.",
                        difficulty = QuestionDifficulty.MEDIUM,
                        topic = "Catalysis"
                    ),
                    QuizQuestion(
                        id = "cr4",
                        question = "Balance this equation: __Al + __O₂ → __Al₂O₃",
                        options = listOf("4, 3, 2", "2, 3, 1", "1, 1, 1", "3, 2, 1"),
                        correctAnswer = "4, 3, 2",
                        explanation = "4Al + 3O₂ → 2Al₂O₃. Balance by ensuring equal atoms on both sides.",
                        difficulty = QuestionDifficulty.HARD,
                        topic = "Balancing Equations"
                    ),
                    QuizQuestion(
                        id = "cr5",
                        question = "Which factor does NOT affect reaction rate?",
                        options = listOf("Temperature", "Concentration", "Catalyst", "Color of reactants"),
                        correctAnswer = "Color of reactants",
                        explanation = "Reaction rate depends on temperature, concentration, surface area, and catalysts - not color.",
                        difficulty = QuestionDifficulty.EASY,
                        topic = "Reaction Rates"
                    )
                )
            ),
            
            // Quiz 5: Organic Chemistry Basics - Intermediate
            Quiz(
                id = "chemistry_organic_basics",
                title = "Organic Chemistry Basics",
                subject = "Chemistry",
                difficulty = QuizDifficulty.INTERMEDIATE,
                timeLimit = 18,
                description = "Introduction to carbon compounds and organic molecules",
                questions = listOf(
                    QuizQuestion(
                        id = "cob1",
                        question = "What makes carbon special for forming organic compounds?",
                        options = listOf(
                            "It's the lightest element",
                            "It can form 4 covalent bonds",
                            "It's very reactive",
                            "It has no electrons"
                        ),
                        correctAnswer = "It can form 4 covalent bonds",
                        explanation = "Carbon has 4 valence electrons, allowing it to form 4 covalent bonds and create complex structures.",
                        difficulty = QuestionDifficulty.MEDIUM,
                        topic = "Carbon Chemistry"
                    ),
                    QuizQuestion(
                        id = "cob2",
                        question = "What is the simplest hydrocarbon?",
                        options = listOf("Ethane", "Methane", "Propane", "Butane"),
                        correctAnswer = "Methane",
                        explanation = "Methane (CH₄) is the simplest hydrocarbon with one carbon and four hydrogens.",
                        difficulty = QuestionDifficulty.EASY,
                        topic = "Hydrocarbons"
                    ),
                    QuizQuestion(
                        id = "cob3",
                        question = "Which functional group is present in alcohols?",
                        options = listOf("-COOH", "-OH", "-NH₂", "-CHO"),
                        correctAnswer = "-OH",
                        explanation = "Alcohols contain the hydroxyl functional group (-OH).",
                        difficulty = QuestionDifficulty.EASY,
                        topic = "Functional Groups"
                    ),
                    QuizQuestion(
                        id = "cob4",
                        question = "What type of bond is present in alkenes?",
                        options = listOf("Single bond", "Double bond", "Triple bond", "Ionic bond"),
                        correctAnswer = "Double bond",
                        explanation = "Alkenes are hydrocarbons containing at least one carbon-carbon double bond.",
                        difficulty = QuestionDifficulty.MEDIUM,
                        topic = "Alkenes"
                    ),
                    QuizQuestion(
                        id = "cob5",
                        question = "Which compound is an example of an organic acid?",
                        options = listOf("HCl", "H₂SO₄", "CH₃COOH", "NaOH"),
                        correctAnswer = "CH₃COOH",
                        explanation = "Acetic acid (CH₃COOH) is an organic acid containing the carboxyl group (-COOH).",
                        difficulty = QuestionDifficulty.HARD,
                        topic = "Organic Acids"
                    )
                )
            ),
            
            // Quiz 6: States of Matter - Beginner
            Quiz(
                id = "chemistry_states_matter",
                title = "States of Matter",
                subject = "Chemistry",
                difficulty = QuizDifficulty.BEGINNER,
                timeLimit = 15,
                description = "Understanding solids, liquids, gases, and phase changes",
                questions = listOf(
                    QuizQuestion(
                        id = "csm1",
                        question = "In which state of matter do particles have the most kinetic energy?",
                        options = listOf("Solid", "Liquid", "Gas", "All have equal energy"),
                        correctAnswer = "Gas",
                        explanation = "Gas particles move fastest and have the highest kinetic energy.",
                        difficulty = QuestionDifficulty.EASY,
                        topic = "Kinetic Theory"
                    ),
                    QuizQuestion(
                        id = "csm2",
                        question = "What is the process called when a solid changes directly to a gas?",
                        options = listOf("Melting", "Evaporation", "Sublimation", "Condensation"),
                        correctAnswer = "Sublimation",
                        explanation = "Sublimation is the direct transition from solid to gas without becoming liquid.",
                        difficulty = QuestionDifficulty.MEDIUM,
                        topic = "Phase Changes"
                    ),
                    QuizQuestion(
                        id = "csm3",
                        question = "At what temperature does water boil at standard pressure?",
                        options = listOf("0°C", "50°C", "100°C", "200°C"),
                        correctAnswer = "100°C",
                        explanation = "Water boils at 100°C (212°F) at standard atmospheric pressure.",
                        difficulty = QuestionDifficulty.EASY,
                        topic = "Boiling Point"
                    ),
                    QuizQuestion(
                        id = "csm4",
                        question = "Which state of matter has a definite volume but no definite shape?",
                        options = listOf("Solid", "Liquid", "Gas", "Plasma"),
                        correctAnswer = "Liquid",
                        explanation = "Liquids have definite volume but take the shape of their container.",
                        difficulty = QuestionDifficulty.EASY,
                        topic = "Properties of Matter"
                    ),
                    QuizQuestion(
                        id = "csm5",
                        question = "What happens to the volume of most substances when they freeze?",
                        options = listOf("Increases", "Decreases", "Stays the same", "Becomes zero"),
                        correctAnswer = "Decreases",
                        explanation = "Most substances contract (decrease in volume) when they freeze, except water which expands.",
                        difficulty = QuestionDifficulty.HARD,
                        topic = "Thermal Properties"
                    )
                )
            ),
            
            // Quiz 7: Solutions and Mixtures - Intermediate
            Quiz(
                id = "chemistry_solutions_mixtures",
                title = "Solutions and Mixtures",
                subject = "Chemistry",
                difficulty = QuizDifficulty.INTERMEDIATE,
                timeLimit = 20,
                description = "Understanding solutions, concentration, and separation techniques",
                questions = listOf(
                    QuizQuestion(
                        id = "csol1",
                        question = "In a solution, the substance that dissolves is called the:",
                        options = listOf("Solvent", "Solute", "Solution", "Mixture"),
                        correctAnswer = "Solute",
                        explanation = "The solute is the substance being dissolved, while the solvent does the dissolving.",
                        difficulty = QuestionDifficulty.EASY,
                        topic = "Solutions"
                    ),
                    QuizQuestion(
                        id = "csol2",
                        question = "What is the universal solvent?",
                        options = listOf("Alcohol", "Oil", "Water", "Acid"),
                        correctAnswer = "Water",
                        explanation = "Water is called the universal solvent because it dissolves more substances than any other liquid.",
                        difficulty = QuestionDifficulty.EASY,
                        topic = "Solvents"
                    ),
                    QuizQuestion(
                        id = "csol3",
                        question = "A solution that contains the maximum amount of dissolved solute is:",
                        options = listOf("Dilute", "Concentrated", "Saturated", "Supersaturated"),
                        correctAnswer = "Saturated",
                        explanation = "A saturated solution contains the maximum amount of solute that can dissolve at that temperature.",
                        difficulty = QuestionDifficulty.MEDIUM,
                        topic = "Solubility"
                    ),
                    QuizQuestion(
                        id = "csol4",
                        question = "Which separation technique is best for separating salt from saltwater?",
                        options = listOf("Filtration", "Distillation", "Chromatography", "Magnetism"),
                        correctAnswer = "Distillation",
                        explanation = "Distillation separates components based on different boiling points - water evaporates, leaving salt behind.",
                        difficulty = QuestionDifficulty.MEDIUM,
                        topic = "Separation Techniques"
                    ),
                    QuizQuestion(
                        id = "csol5",
                        question = "If you dissolve 20g of sugar in 80g of water, what is the percentage concentration?",
                        options = listOf("20%", "25%", "80%", "100%"),
                        correctAnswer = "20%",
                        explanation = "Percentage = (solute mass / total solution mass) × 100 = (20g / 100g) × 100 = 20%",
                        difficulty = QuestionDifficulty.HARD,
                        topic = "Concentration"
                    )
                )
            )
        )
    } 
   
    private fun getBiologyQuizzes(): List<Quiz> {
        return listOf(
            Quiz(
                id = "biology_cells_basic",
                title = "Cell Structure and Function",
                subject = "Biology",
                difficulty = QuizDifficulty.BEGINNER,
                timeLimit = 15,
                description = "Explore the basic building blocks of life",
                questions = listOf(
                    QuizQuestion(
                        id = "bc1",
                        question = "What is the basic unit of life?",
                        options = listOf("Tissue", "Organ", "Cell", "Organism"),
                        correctAnswer = "Cell",
                        explanation = "The cell is the basic structural and functional unit of all living organisms.",
                        difficulty = QuestionDifficulty.EASY,
                        topic = "Cell Biology"
                    ),
                    QuizQuestion(
                        id = "bc2",
                        question = "Which organelle is known as the 'powerhouse of the cell'?",
                        options = listOf("Nucleus", "Mitochondria", "Ribosome", "Vacuole"),
                        correctAnswer = "Mitochondria",
                        explanation = "Mitochondria produce ATP (energy) for the cell through cellular respiration.",
                        difficulty = QuestionDifficulty.MEDIUM,
                        topic = "Cell Organelles"
                    ),
                    QuizQuestion(
                        id = "bc3",
                        question = "What controls what enters and leaves the cell?",
                        options = listOf("Cell wall", "Cell membrane", "Nucleus", "Cytoplasm"),
                        correctAnswer = "Cell membrane",
                        explanation = "The cell membrane is selectively permeable and controls the passage of substances.",
                        difficulty = QuestionDifficulty.MEDIUM,
                        topic = "Cell Structure"
                    ),
                    QuizQuestion(
                        id = "bc4",
                        question = "Which type of cell has a nucleus?",
                        options = listOf("Prokaryotic", "Eukaryotic", "Bacterial", "Viral"),
                        correctAnswer = "Eukaryotic",
                        explanation = "Eukaryotic cells have a membrane-bound nucleus, unlike prokaryotic cells.",
                        difficulty = QuestionDifficulty.MEDIUM,
                        topic = "Cell Types"
                    ),
                    QuizQuestion(
                        id = "bc5",
                        question = "What process do plants use to make their own food?",
                        options = listOf("Respiration", "Photosynthesis", "Digestion", "Excretion"),
                        correctAnswer = "Photosynthesis",
                        explanation = "Photosynthesis converts sunlight, carbon dioxide, and water into glucose and oxygen.",
                        difficulty = QuestionDifficulty.EASY,
                        topic = "Plant Biology"
                    )
                )
            ),
            Quiz(
                id = "biology_human_body",
                title = "Human Body Systems",
                subject = "Biology",
                difficulty = QuizDifficulty.INTERMEDIATE,
                timeLimit = 20,
                description = "Learn about different systems in the human body",
                questions = listOf(
                    QuizQuestion(
                        id = "bh1",
                        question = "Which system is responsible for transporting blood throughout the body?",
                        options = listOf("Respiratory", "Digestive", "Circulatory", "Nervous"),
                        correctAnswer = "Circulatory",
                        explanation = "The circulatory system includes the heart, blood vessels, and blood.",
                        difficulty = QuestionDifficulty.EASY,
                        topic = "Body Systems"
                    ),
                    QuizQuestion(
                        id = "bh2",
                        question = "How many chambers does a human heart have?",
                        options = listOf("2", "3", "4", "5"),
                        correctAnswer = "4",
                        explanation = "The human heart has four chambers: two atria and two ventricles.",
                        difficulty = QuestionDifficulty.MEDIUM,
                        topic = "Circulatory System"
                    ),
                    QuizQuestion(
                        id = "bh3",
                        question = "Which organ is primarily responsible for gas exchange?",
                        options = listOf("Heart", "Liver", "Lungs", "Kidneys"),
                        correctAnswer = "Lungs",
                        explanation = "The lungs facilitate the exchange of oxygen and carbon dioxide.",
                        difficulty = QuestionDifficulty.EASY,
                        topic = "Respiratory System"
                    ),
                    QuizQuestion(
                        id = "bh4",
                        question = "What is the largest organ in the human body?",
                        options = listOf("Liver", "Brain", "Skin", "Heart"),
                        correctAnswer = "Skin",
                        explanation = "The skin is the largest organ, covering the entire body surface.",
                        difficulty = QuestionDifficulty.MEDIUM,
                        topic = "Body Systems"
                    ),
                    QuizQuestion(
                        id = "bh5",
                        question = "Which system breaks down food for absorption?",
                        options = listOf("Circulatory", "Respiratory", "Digestive", "Excretory"),
                        correctAnswer = "Digestive",
                        explanation = "The digestive system breaks down food into nutrients that can be absorbed.",
                        difficulty = QuestionDifficulty.EASY,
                        topic = "Digestive System"
                    )
                )
            ),
            
            // Quiz 3: Genetics and DNA - Intermediate
            Quiz(
                id = "biology_genetics_dna",
                title = "Genetics and DNA",
                subject = "Biology",
                difficulty = QuizDifficulty.INTERMEDIATE,
                timeLimit = 20,
                description = "Understanding heredity, DNA structure, and genetic inheritance",
                questions = listOf(
                    QuizQuestion(
                        id = "bgd1",
                        question = "What does DNA stand for?",
                        options = listOf(
                            "Deoxyribonucleic Acid",
                            "Dinitrogen Acid",
                            "Deoxyribose Nucleotide Acid",
                            "Dinucleotide Acid"
                        ),
                        correctAnswer = "Deoxyribonucleic Acid",
                        explanation = "DNA (Deoxyribonucleic Acid) carries genetic information in all living organisms.",
                        difficulty = QuestionDifficulty.EASY,
                        topic = "DNA"
                    ),
                    QuizQuestion(
                        id = "bgd2",
                        question = "How many chromosomes do humans have?",
                        options = listOf("23", "46", "48", "44"),
                        correctAnswer = "46",
                        explanation = "Humans have 46 chromosomes (23 pairs) in each somatic cell.",
                        difficulty = QuestionDifficulty.MEDIUM,
                        topic = "Chromosomes"
                    ),
                    QuizQuestion(
                        id = "bgd3",
                        question = "What are the four bases in DNA?",
                        options = listOf("A, T, G, C", "A, U, G, C", "A, T, G, U", "T, U, G, C"),
                        correctAnswer = "A, T, G, C",
                        explanation = "DNA contains Adenine (A), Thymine (T), Guanine (G), and Cytosine (C).",
                        difficulty = QuestionDifficulty.MEDIUM,
                        topic = "DNA Structure"
                    ),
                    QuizQuestion(
                        id = "bgd4",
                        question = "Who is known as the father of genetics?",
                        options = listOf("Charles Darwin", "Gregor Mendel", "Louis Pasteur", "Alexander Fleming"),
                        correctAnswer = "Gregor Mendel",
                        explanation = "Gregor Mendel discovered the basic principles of heredity through his pea plant experiments.",
                        difficulty = QuestionDifficulty.HARD,
                        topic = "Genetics History"
                    ),
                    QuizQuestion(
                        id = "bgd5",
                        question = "What is a gene?",
                        options = listOf(
                            "A type of cell",
                            "A segment of DNA that codes for a trait",
                            "A chromosome",
                            "A protein"
                        ),
                        correctAnswer = "A segment of DNA that codes for a trait",
                        explanation = "A gene is a specific DNA sequence that contains instructions for making proteins or traits.",
                        difficulty = QuestionDifficulty.EASY,
                        topic = "Genes"
                    )
                )
            ),
            
            // Quiz 4: Ecology and Environment - Beginner
            Quiz(
                id = "biology_ecology_environment",
                title = "Ecology and Environment",
                subject = "Biology",
                difficulty = QuizDifficulty.BEGINNER,
                timeLimit = 15,
                description = "Understanding ecosystems, food chains, and environmental relationships",
                questions = listOf(
                    QuizQuestion(
                        id = "bee1",
                        question = "What is an ecosystem?",
                        options = listOf(
                            "Only living organisms",
                            "Only non-living factors",
                            "Living organisms and their environment",
                            "Just plants and animals"
                        ),
                        correctAnswer = "Living organisms and their environment",
                        explanation = "An ecosystem includes all living organisms and their physical environment interacting together.",
                        difficulty = QuestionDifficulty.EASY,
                        topic = "Ecosystems"
                    ),
                    QuizQuestion(
                        id = "bee2",
                        question = "What are producers in a food chain?",
                        options = listOf("Carnivores", "Herbivores", "Plants", "Decomposers"),
                        correctAnswer = "Plants",
                        explanation = "Producers (mainly plants) make their own food through photosynthesis.",
                        difficulty = QuestionDifficulty.EASY,
                        topic = "Food Chains"
                    ),
                    QuizQuestion(
                        id = "bee3",
                        question = "What do decomposers do?",
                        options = listOf(
                            "Eat other animals",
                            "Make food from sunlight",
                            "Break down dead organisms",
                            "Pollinate flowers"
                        ),
                        correctAnswer = "Break down dead organisms",
                        explanation = "Decomposers break down dead organisms and waste, recycling nutrients back to the ecosystem.",
                        difficulty = QuestionDifficulty.MEDIUM,
                        topic = "Decomposers"
                    ),
                    QuizQuestion(
                        id = "bee4",
                        question = "What is biodiversity?",
                        options = listOf(
                            "Number of plants only",
                            "Variety of life in an area",
                            "Amount of water",
                            "Temperature range"
                        ),
                        correctAnswer = "Variety of life in an area",
                        explanation = "Biodiversity refers to the variety of different species in an ecosystem.",
                        difficulty = QuestionDifficulty.MEDIUM,
                        topic = "Biodiversity"
                    ),
                    QuizQuestion(
                        id = "bee5",
                        question = "Which gas do plants absorb during photosynthesis?",
                        options = listOf("Oxygen", "Nitrogen", "Carbon dioxide", "Hydrogen"),
                        correctAnswer = "Carbon dioxide",
                        explanation = "Plants absorb carbon dioxide from the air and release oxygen during photosynthesis.",
                        difficulty = QuestionDifficulty.HARD,
                        topic = "Photosynthesis"
                    )
                )
            ),
            
            // Quiz 5: Evolution and Natural Selection - Advanced
            Quiz(
                id = "biology_evolution_selection",
                title = "Evolution and Natural Selection",
                subject = "Biology",
                difficulty = QuizDifficulty.ADVANCED,
                timeLimit = 25,
                description = "Understanding evolutionary theory and natural selection processes",
                questions = listOf(
                    QuizQuestion(
                        id = "bes1",
                        question = "Who proposed the theory of evolution by natural selection?",
                        options = listOf("Gregor Mendel", "Charles Darwin", "Louis Pasteur", "Alexander Fleming"),
                        correctAnswer = "Charles Darwin",
                        explanation = "Charles Darwin proposed the theory of evolution by natural selection in 'On the Origin of Species'.",
                        difficulty = QuestionDifficulty.EASY,
                        topic = "Evolution History"
                    ),
                    QuizQuestion(
                        id = "bes2",
                        question = "What is natural selection?",
                        options = listOf(
                            "Random changes in DNA",
                            "Survival of the fittest",
                            "Artificial breeding",
                            "Migration of species"
                        ),
                        correctAnswer = "Survival of the fittest",
                        explanation = "Natural selection is the process where organisms with favorable traits survive and reproduce more successfully.",
                        difficulty = QuestionDifficulty.MEDIUM,
                        topic = "Natural Selection"
                    ),
                    QuizQuestion(
                        id = "bes3",
                        question = "What is an adaptation?",
                        options = listOf(
                            "A harmful mutation",
                            "A trait that helps survival",
                            "Learning a new behavior",
                            "Moving to a new habitat"
                        ),
                        correctAnswer = "A trait that helps survival",
                        explanation = "An adaptation is a heritable trait that increases an organism's fitness in its environment.",
                        difficulty = QuestionDifficulty.MEDIUM,
                        topic = "Adaptations"
                    ),
                    QuizQuestion(
                        id = "bes4",
                        question = "What evidence supports evolution?",
                        options = listOf(
                            "Fossil record only",
                            "DNA similarities only",
                            "Fossils, DNA, anatomy, and embryology",
                            "None of the above"
                        ),
                        correctAnswer = "Fossils, DNA, anatomy, and embryology",
                        explanation = "Multiple lines of evidence support evolution: fossils, molecular biology, comparative anatomy, and embryology.",
                        difficulty = QuestionDifficulty.HARD,
                        topic = "Evidence for Evolution"
                    ),
                    QuizQuestion(
                        id = "bes5",
                        question = "What causes variation in populations?",
                        options = listOf("Mutations only", "Sexual reproduction only", "Mutations and sexual reproduction", "Environmental factors only"),
                        correctAnswer = "Mutations and sexual reproduction",
                        explanation = "Both mutations and sexual reproduction create genetic variation that natural selection can act upon.",
                        difficulty = QuestionDifficulty.HARD,
                        topic = "Genetic Variation"
                    )
                )
            ),
            
            // Quiz 6: Plant Biology - Intermediate
            Quiz(
                id = "biology_plant_biology",
                title = "Plant Biology",
                subject = "Biology",
                difficulty = QuizDifficulty.INTERMEDIATE,
                timeLimit = 18,
                description = "Understanding plant structure, functions, and life processes",
                questions = listOf(
                    QuizQuestion(
                        id = "bpb1",
                        question = "What part of the plant absorbs water and nutrients?",
                        options = listOf("Leaves", "Stem", "Roots", "Flowers"),
                        correctAnswer = "Roots",
                        explanation = "Roots absorb water and nutrients from the soil and anchor the plant.",
                        difficulty = QuestionDifficulty.EASY,
                        topic = "Plant Structure"
                    ),
                    QuizQuestion(
                        id = "bpb2",
                        question = "What is the green pigment in plants called?",
                        options = listOf("Hemoglobin", "Chlorophyll", "Melanin", "Carotene"),
                        correctAnswer = "Chlorophyll",
                        explanation = "Chlorophyll is the green pigment that captures light energy for photosynthesis.",
                        difficulty = QuestionDifficulty.MEDIUM,
                        topic = "Plant Pigments"
                    ),
                    QuizQuestion(
                        id = "bpb3",
                        question = "What do flowers primarily function to do?",
                        options = listOf("Make food", "Absorb water", "Reproduce", "Store nutrients"),
                        correctAnswer = "Reproduce",
                        explanation = "Flowers are reproductive structures that produce seeds for plant reproduction.",
                        difficulty = QuestionDifficulty.MEDIUM,
                        topic = "Plant Reproduction"
                    ),
                    QuizQuestion(
                        id = "bpb4",
                        question = "What gas do plants release during photosynthesis?",
                        options = listOf("Carbon dioxide", "Nitrogen", "Oxygen", "Hydrogen"),
                        correctAnswer = "Oxygen",
                        explanation = "During photosynthesis, plants release oxygen as a byproduct while making glucose.",
                        difficulty = QuestionDifficulty.EASY,
                        topic = "Photosynthesis"
                    ),
                    QuizQuestion(
                        id = "bpb5",
                        question = "What is transpiration?",
                        options = listOf(
                            "Water absorption by roots",
                            "Water loss through leaves",
                            "Food production in leaves",
                            "Seed formation"
                        ),
                        correctAnswer = "Water loss through leaves",
                        explanation = "Transpiration is the process of water loss from plant leaves through tiny pores called stomata.",
                        difficulty = QuestionDifficulty.HARD,
                        topic = "Plant Processes"
                    )
                )
            ),
            
            // Quiz 7: Microorganisms and Disease - Intermediate
            Quiz(
                id = "biology_microorganisms_disease",
                title = "Microorganisms and Disease",
                subject = "Biology",
                difficulty = QuizDifficulty.INTERMEDIATE,
                timeLimit = 20,
                description = "Understanding bacteria, viruses, and how diseases spread",
                questions = listOf(
                    QuizQuestion(
                        id = "bmd1",
                        question = "Which of these is the smallest microorganism?",
                        options = listOf("Bacteria", "Virus", "Fungus", "Protozoa"),
                        correctAnswer = "Virus",
                        explanation = "Viruses are the smallest microorganisms and can only reproduce inside host cells.",
                        difficulty = QuestionDifficulty.EASY,
                        topic = "Microorganisms"
                    ),
                    QuizQuestion(
                        id = "bmd2",
                        question = "What do antibiotics treat?",
                        options = listOf("Viral infections", "Bacterial infections", "Fungal infections", "All infections"),
                        correctAnswer = "Bacterial infections",
                        explanation = "Antibiotics specifically target bacteria and are not effective against viruses.",
                        difficulty = QuestionDifficulty.MEDIUM,
                        topic = "Medicine"
                    ),
                    QuizQuestion(
                        id = "bmd3",
                        question = "How do vaccines work?",
                        options = listOf(
                            "They kill all germs",
                            "They help the immune system recognize pathogens",
                            "They provide nutrients",
                            "They block all infections"
                        ),
                        correctAnswer = "They help the immune system recognize pathogens",
                        explanation = "Vaccines train the immune system to recognize and fight specific pathogens.",
                        difficulty = QuestionDifficulty.MEDIUM,
                        topic = "Immunization"
                    ),
                    QuizQuestion(
                        id = "bmd4",
                        question = "Which scientist discovered penicillin?",
                        options = listOf("Louis Pasteur", "Alexander Fleming", "Robert Koch", "Edward Jenner"),
                        correctAnswer = "Alexander Fleming",
                        explanation = "Alexander Fleming discovered penicillin in 1928, the first widely used antibiotic.",
                        difficulty = QuestionDifficulty.HARD,
                        topic = "Medical History"
                    ),
                    QuizQuestion(
                        id = "bmd5",
                        question = "What is the best way to prevent the spread of germs?",
                        options = listOf("Taking vitamins", "Washing hands", "Eating healthy", "Exercising"),
                        correctAnswer = "Washing hands",
                        explanation = "Regular handwashing is the most effective way to prevent the spread of infectious diseases.",
                        difficulty = QuestionDifficulty.EASY,
                        topic = "Disease Prevention"
                    )
                )
            )
        )
    }
    
    private fun getComputerScienceQuizzes(): List<Quiz> {
        return listOf(
            Quiz(
                id = "computer_basics",
                title = "Computer Fundamentals",
                subject = "Computer Science",
                difficulty = QuizDifficulty.BEGINNER,
                timeLimit = 15,
                description = "Learn the basics of computers and technology",
                questions = listOf(
                    QuizQuestion(
                        id = "cs1",
                        question = "What does CPU stand for?",
                        options = listOf(
                            "Computer Processing Unit",
                            "Central Processing Unit",
                            "Central Program Unit",
                            "Computer Program Unit"
                        ),
                        correctAnswer = "Central Processing Unit",
                        explanation = "CPU stands for Central Processing Unit, the brain of the computer.",
                        difficulty = QuestionDifficulty.EASY,
                        topic = "Hardware"
                    ),
                    QuizQuestion(
                        id = "cs2",
                        question = "Which of these is an input device?",
                        options = listOf("Monitor", "Printer", "Keyboard", "Speaker"),
                        correctAnswer = "Keyboard",
                        explanation = "A keyboard is used to input data into the computer.",
                        difficulty = QuestionDifficulty.EASY,
                        topic = "Hardware"
                    ),
                    QuizQuestion(
                        id = "cs3",
                        question = "What does RAM stand for?",
                        options = listOf(
                            "Random Access Memory",
                            "Read Access Memory",
                            "Rapid Access Memory",
                            "Remote Access Memory"
                        ),
                        correctAnswer = "Random Access Memory",
                        explanation = "RAM is Random Access Memory, used for temporary storage while programs run.",
                        difficulty = QuestionDifficulty.MEDIUM,
                        topic = "Memory"
                    ),
                    QuizQuestion(
                        id = "cs4",
                        question = "Which number system does a computer use internally?",
                        options = listOf("Decimal", "Binary", "Hexadecimal", "Octal"),
                        correctAnswer = "Binary",
                        explanation = "Computers use binary (base-2) system with only 0s and 1s.",
                        difficulty = QuestionDifficulty.MEDIUM,
                        topic = "Number Systems"
                    ),
                    QuizQuestion(
                        id = "cs5",
                        question = "What is software?",
                        options = listOf(
                            "Physical components of computer",
                            "Programs and applications",
                            "Computer cables",
                            "Computer screen"
                        ),
                        correctAnswer = "Programs and applications",
                        explanation = "Software refers to programs, applications, and instructions that run on hardware.",
                        difficulty = QuestionDifficulty.EASY,
                        topic = "Software"
                    )
                )
            ),
            Quiz(
                id = "computer_internet",
                title = "Internet and Networks",
                subject = "Computer Science",
                difficulty = QuizDifficulty.INTERMEDIATE,
                timeLimit = 20,
                description = "Understanding networks and internet basics",
                questions = listOf(
                    QuizQuestion(
                        id = "ci1",
                        question = "What does WWW stand for?",
                        options = listOf(
                            "World Wide Web",
                            "World Wide Wire",
                            "World Web Wide",
                            "Wide World Web"
                        ),
                        correctAnswer = "World Wide Web",
                        explanation = "WWW stands for World Wide Web, a system of interlinked documents.",
                        difficulty = QuestionDifficulty.EASY,
                        topic = "Internet"
                    ),
                    QuizQuestion(
                        id = "ci2",
                        question = "What does URL stand for?",
                        options = listOf(
                            "Universal Resource Locator",
                            "Uniform Resource Locator",
                            "Universal Reference Link",
                            "Uniform Reference Link"
                        ),
                        correctAnswer = "Uniform Resource Locator",
                        explanation = "URL is Uniform Resource Locator, the address of a web resource.",
                        difficulty = QuestionDifficulty.MEDIUM,
                        topic = "Internet"
                    ),
                    QuizQuestion(
                        id = "ci3",
                        question = "Which protocol is used for secure web browsing?",
                        options = listOf("HTTP", "HTTPS", "FTP", "SMTP"),
                        correctAnswer = "HTTPS",
                        explanation = "HTTPS (HTTP Secure) encrypts data for secure communication.",
                        difficulty = QuestionDifficulty.MEDIUM,
                        topic = "Security"
                    ),
                    QuizQuestion(
                        id = "ci4",
                        question = "What is an IP address?",
                        options = listOf(
                            "Internet Protocol address",
                            "Internal Program address",
                            "Internet Program address",
                            "Internal Protocol address"
                        ),
                        correctAnswer = "Internet Protocol address",
                        explanation = "IP address is a unique identifier for devices on a network.",
                        difficulty = QuestionDifficulty.HARD,
                        topic = "Networks"
                    ),
                    QuizQuestion(
                        id = "ci5",
                        question = "What is a browser?",
                        options = listOf(
                            "A type of computer virus",
                            "Software to access websites",
                            "A network cable",
                            "A type of memory"
                        ),
                        correctAnswer = "Software to access websites",
                        explanation = "A browser is software used to access and view websites on the internet.",
                        difficulty = QuestionDifficulty.EASY,
                        topic = "Internet"
                    )
                )
            ),
            
            // Quiz 3: Programming Basics - Intermediate
            Quiz(
                id = "cs_programming_basics",
                title = "Programming Fundamentals",
                subject = "Computer Science",
                difficulty = QuizDifficulty.INTERMEDIATE,
                timeLimit = 20,
                description = "Understanding basic programming concepts and logic",
                questions = listOf(
                    QuizQuestion(
                        id = "cpb1",
                        question = "What is a variable in programming?",
                        options = listOf(
                            "A fixed value",
                            "A storage location with a name",
                            "A type of loop",
                            "A programming language"
                        ),
                        correctAnswer = "A storage location with a name",
                        explanation = "A variable is a named storage location that can hold different values during program execution.",
                        difficulty = QuestionDifficulty.EASY,
                        topic = "Variables"
                    ),
                    QuizQuestion(
                        id = "cpb2",
                        question = "What does a loop do in programming?",
                        options = listOf(
                            "Stores data",
                            "Repeats a set of instructions",
                            "Makes decisions",
                            "Connects to internet"
                        ),
                        correctAnswer = "Repeats a set of instructions",
                        explanation = "Loops allow programs to execute a block of code repeatedly until a condition is met.",
                        difficulty = QuestionDifficulty.EASY,
                        topic = "Loops"
                    ),
                    QuizQuestion(
                        id = "cpb3",
                        question = "What is an algorithm?",
                        options = listOf(
                            "A programming language",
                            "A step-by-step procedure to solve a problem",
                            "A type of computer",
                            "A software application"
                        ),
                        correctAnswer = "A step-by-step procedure to solve a problem",
                        explanation = "An algorithm is a finite sequence of well-defined instructions to solve a problem.",
                        difficulty = QuestionDifficulty.MEDIUM,
                        topic = "Algorithms"
                    ),
                    QuizQuestion(
                        id = "cpb4",
                        question = "What is debugging?",
                        options = listOf(
                            "Writing new code",
                            "Finding and fixing errors in code",
                            "Running a program",
                            "Saving a file"
                        ),
                        correctAnswer = "Finding and fixing errors in code",
                        explanation = "Debugging is the process of identifying and removing errors (bugs) from computer programs.",
                        difficulty = QuestionDifficulty.MEDIUM,
                        topic = "Debugging"
                    ),
                    QuizQuestion(
                        id = "cpb5",
                        question = "What is pseudocode?",
                        options = listOf(
                            "Broken code",
                            "Code written in plain English",
                            "Encrypted code",
                            "Machine code"
                        ),
                        correctAnswer = "Code written in plain English",
                        explanation = "Pseudocode is a way to describe algorithms using plain English before writing actual code.",
                        difficulty = QuestionDifficulty.HARD,
                        topic = "Program Design"
                    )
                )
            ),
            
            // Quiz 4: Data Structures - Advanced
            Quiz(
                id = "cs_data_structures",
                title = "Data Structures",
                subject = "Computer Science",
                difficulty = QuizDifficulty.ADVANCED,
                timeLimit = 25,
                description = "Understanding arrays, lists, stacks, queues, and trees",
                questions = listOf(
                    QuizQuestion(
                        id = "cds1",
                        question = "What is an array?",
                        options = listOf(
                            "A collection of different data types",
                            "A collection of similar data types",
                            "A single variable",
                            "A function"
                        ),
                        correctAnswer = "A collection of similar data types",
                        explanation = "An array is a data structure that stores multiple elements of the same data type.",
                        difficulty = QuestionDifficulty.EASY,
                        topic = "Arrays"
                    ),
                    QuizQuestion(
                        id = "cds2",
                        question = "In a stack, which element is removed first?",
                        options = listOf("First element added", "Last element added", "Middle element", "Random element"),
                        correctAnswer = "Last element added",
                        explanation = "Stacks follow LIFO (Last In, First Out) principle.",
                        difficulty = QuestionDifficulty.MEDIUM,
                        topic = "Stacks"
                    ),
                    QuizQuestion(
                        id = "cds3",
                        question = "What does FIFO stand for?",
                        options = listOf("First In, First Out", "First In, Final Out", "Final In, First Out", "Fast In, Fast Out"),
                        correctAnswer = "First In, First Out",
                        explanation = "FIFO (First In, First Out) is the principle followed by queues.",
                        difficulty = QuestionDifficulty.MEDIUM,
                        topic = "Queues"
                    ),
                    QuizQuestion(
                        id = "cds4",
                        question = "In a binary tree, each node can have at most how many children?",
                        options = listOf("1", "2", "3", "Unlimited"),
                        correctAnswer = "2",
                        explanation = "In a binary tree, each node can have at most 2 children: left and right.",
                        difficulty = QuestionDifficulty.HARD,
                        topic = "Trees"
                    ),
                    QuizQuestion(
                        id = "cds5",
                        question = "What is the time complexity of accessing an element in an array by index?",
                        options = listOf("O(1)", "O(n)", "O(log n)", "O(n²)"),
                        correctAnswer = "O(1)",
                        explanation = "Array access by index is O(1) - constant time.",
                        difficulty = QuestionDifficulty.HARD,
                        topic = "Time Complexity"
                    )
                )
            ),
            
            // Quiz 5: Database Fundamentals - Intermediate
            Quiz(
                id = "cs_database_fundamentals",
                title = "Database Fundamentals",
                subject = "Computer Science",
                difficulty = QuizDifficulty.INTERMEDIATE,
                timeLimit = 18,
                description = "Understanding databases, SQL, and data management",
                questions = listOf(
                    QuizQuestion(
                        id = "cdb1",
                        question = "What does SQL stand for?",
                        options = listOf(
                            "Structured Query Language",
                            "Simple Query Language",
                            "Standard Query Language",
                            "System Query Language"
                        ),
                        correctAnswer = "Structured Query Language",
                        explanation = "SQL (Structured Query Language) is used to manage and query databases.",
                        difficulty = QuestionDifficulty.EASY,
                        topic = "SQL"
                    ),
                    QuizQuestion(
                        id = "cdb2",
                        question = "What is a primary key?",
                        options = listOf(
                            "The first column in a table",
                            "A unique identifier for each record",
                            "The most important data",
                            "A password for the database"
                        ),
                        correctAnswer = "A unique identifier for each record",
                        explanation = "A primary key uniquely identifies each record in a database table.",
                        difficulty = QuestionDifficulty.MEDIUM,
                        topic = "Database Design"
                    ),
                    QuizQuestion(
                        id = "cdb3",
                        question = "Which SQL command is used to retrieve data?",
                        options = listOf("INSERT", "UPDATE", "SELECT", "DELETE"),
                        correctAnswer = "SELECT",
                        explanation = "The SELECT statement is used to query and retrieve data from databases.",
                        difficulty = QuestionDifficulty.EASY,
                        topic = "SQL Commands"
                    ),
                    QuizQuestion(
                        id = "cdb4",
                        question = "What is a foreign key?",
                        options = listOf(
                            "A key from another country",
                            "A field that links to another table's primary key",
                            "An encrypted key",
                            "A backup key"
                        ),
                        correctAnswer = "A field that links to another table's primary key",
                        explanation = "A foreign key creates relationships between tables by referencing another table's primary key.",
                        difficulty = QuestionDifficulty.MEDIUM,
                        topic = "Database Relationships"
                    ),
                    QuizQuestion(
                        id = "cdb5",
                        question = "What is normalization in databases?",
                        options = listOf(
                            "Making data normal",
                            "Organizing data to reduce redundancy",
                            "Sorting data alphabetically",
                            "Backing up data"
                        ),
                        correctAnswer = "Organizing data to reduce redundancy",
                        explanation = "Normalization organizes database tables to minimize data redundancy and improve integrity.",
                        difficulty = QuestionDifficulty.HARD,
                        topic = "Database Normalization"
                    )
                )
            ),
            
            // Quiz 6: Software Engineering - Advanced
            Quiz(
                id = "cs_software_engineering",
                title = "Software Engineering",
                subject = "Computer Science",
                difficulty = QuizDifficulty.ADVANCED,
                timeLimit = 22,
                description = "Understanding software development lifecycle and methodologies",
                questions = listOf(
                    QuizQuestion(
                        id = "cse1",
                        question = "What does SDLC stand for?",
                        options = listOf(
                            "Software Development Life Cycle",
                            "System Development Life Cycle",
                            "Software Design Life Cycle",
                            "System Design Life Cycle"
                        ),
                        correctAnswer = "Software Development Life Cycle",
                        explanation = "SDLC is the Software Development Life Cycle - a systematic approach to software development.",
                        difficulty = QuestionDifficulty.MEDIUM,
                        topic = "SDLC"
                    ),
                    QuizQuestion(
                        id = "cse2",
                        question = "What is version control?",
                        options = listOf(
                            "Controlling software versions",
                            "A system to track changes in code",
                            "Testing software",
                            "Installing software"
                        ),
                        correctAnswer = "A system to track changes in code",
                        explanation = "Version control systems track changes to code over time and enable collaboration.",
                        difficulty = QuestionDifficulty.MEDIUM,
                        topic = "Version Control"
                    ),
                    QuizQuestion(
                        id = "cse3",
                        question = "What is unit testing?",
                        options = listOf(
                            "Testing the entire application",
                            "Testing individual components",
                            "Testing user interface",
                            "Testing network connections"
                        ),
                        correctAnswer = "Testing individual components",
                        explanation = "Unit testing involves testing individual components or functions in isolation.",
                        difficulty = QuestionDifficulty.HARD,
                        topic = "Software Testing"
                    ),
                    QuizQuestion(
                        id = "cse4",
                        question = "What is Agile methodology?",
                        options = listOf(
                            "A programming language",
                            "An iterative approach to software development",
                            "A type of database",
                            "A testing framework"
                        ),
                        correctAnswer = "An iterative approach to software development",
                        explanation = "Agile is an iterative development methodology emphasizing collaboration and flexibility.",
                        difficulty = QuestionDifficulty.HARD,
                        topic = "Development Methodologies"
                    ),
                    QuizQuestion(
                        id = "cse5",
                        question = "What is the purpose of code review?",
                        options = listOf(
                            "To slow down development",
                            "To improve code quality and catch bugs",
                            "To make code longer",
                            "To confuse developers"
                        ),
                        correctAnswer = "To improve code quality and catch bugs",
                        explanation = "Code reviews help improve code quality, catch bugs, and share knowledge among team members.",
                        difficulty = QuestionDifficulty.EASY,
                        topic = "Code Quality"
                    )
                )
            ),
            
            // Quiz 7: Cybersecurity Basics - Intermediate
            Quiz(
                id = "cs_cybersecurity_basics",
                title = "Cybersecurity Fundamentals",
                subject = "Computer Science",
                difficulty = QuizDifficulty.INTERMEDIATE,
                timeLimit = 20,
                description = "Understanding computer security, threats, and protection methods",
                questions = listOf(
                    QuizQuestion(
                        id = "ccb1",
                        question = "What is malware?",
                        options = listOf(
                            "Good software",
                            "Malicious software designed to harm computers",
                            "Software for sending mail",
                            "Software for males only"
                        ),
                        correctAnswer = "Malicious software designed to harm computers",
                        explanation = "Malware is malicious software designed to damage, disrupt, or gain unauthorized access to computers.",
                        difficulty = QuestionDifficulty.EASY,
                        topic = "Security Threats"
                    ),
                    QuizQuestion(
                        id = "ccb2",
                        question = "What is a strong password?",
                        options = listOf(
                            "Your name and birthday",
                            "A mix of letters, numbers, and symbols",
                            "The word 'password'",
                            "Your pet's name"
                        ),
                        correctAnswer = "A mix of letters, numbers, and symbols",
                        explanation = "Strong passwords combine uppercase, lowercase, numbers, and special characters.",
                        difficulty = QuestionDifficulty.EASY,
                        topic = "Password Security"
                    ),
                    QuizQuestion(
                        id = "ccb3",
                        question = "What is phishing?",
                        options = listOf(
                            "A type of fishing",
                            "Attempting to steal personal information through fake emails",
                            "A programming technique",
                            "A type of virus"
                        ),
                        correctAnswer = "Attempting to steal personal information through fake emails",
                        explanation = "Phishing is a social engineering attack that uses fake emails to steal personal information.",
                        difficulty = QuestionDifficulty.MEDIUM,
                        topic = "Social Engineering"
                    ),
                    QuizQuestion(
                        id = "ccb4",
                        question = "What does a firewall do?",
                        options = listOf(
                            "Prevents fires in computers",
                            "Blocks unauthorized network access",
                            "Speeds up internet",
                            "Stores passwords"
                        ),
                        correctAnswer = "Blocks unauthorized network access",
                        explanation = "A firewall monitors and controls incoming and outgoing network traffic based on security rules.",
                        difficulty = QuestionDifficulty.MEDIUM,
                        topic = "Network Security"
                    ),
                    QuizQuestion(
                        id = "ccb5",
                        question = "What is two-factor authentication?",
                        options = listOf(
                            "Using two passwords",
                            "An extra security layer requiring two forms of verification",
                            "Logging in twice",
                            "Having two user accounts"
                        ),
                        correctAnswer = "An extra security layer requiring two forms of verification",
                        explanation = "Two-factor authentication adds security by requiring something you know (password) and something you have (phone/token).",
                        difficulty = QuestionDifficulty.HARD,
                        topic = "Authentication"
                    )
                )
            )
        )
    }
}
