package rbhat.bridgelearn.io.ui.readings

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProgrammingBasicsScreen(navController: NavController) {
    var selectedTopic by remember { mutableStateOf("introduction") }
    
    val programmingTopics = mapOf(
        "introduction" to ProgrammingTopic(
            title = "What is Programming?",
            icon = Icons.Default.Code,
            content = """
                Programming is the process of creating instructions for computers to follow. Think of it like writing a recipe - you need to give clear, step-by-step directions that the computer can understand and execute.
                
                ## Why Learn Programming?
                • **Problem Solving**: Programming teaches you to break down complex problems into smaller, manageable parts
                • **Creativity**: You can build games, apps, websites, and tools that help people
                • **Logic**: Programming develops logical thinking and attention to detail
                • **Future Skills**: Programming skills are valuable in almost every career field
                
                ## How Computers Think
                Computers are very literal - they do exactly what you tell them to do, nothing more, nothing less. This means your instructions need to be:
                • **Precise**: Every step must be clearly defined
                • **Complete**: You can't skip steps that seem obvious to humans
                • **Logical**: Instructions must be in the right order
            """.trimIndent(),
            codeExamples = listOf(
                CodeExample(
                    title = "Simple Algorithm Example",
                    description = "Making a peanut butter sandwich (algorithm thinking)",
                    code = """
                        1. Get two slices of bread
                        2. Open the peanut butter jar
                        3. Get a knife
                        4. Put knife in peanut butter
                        5. Spread peanut butter on one slice
                        6. Put the two slices together
                        7. Enjoy your sandwich!
                    """.trimIndent(),
                    language = "Algorithm"
                )
            )
        ),
        "algorithms" to ProgrammingTopic(
            title = "Algorithms and Logic",
            icon = Icons.Default.Psychology,
            content = """
                An algorithm is a set of step-by-step instructions to solve a problem. Every program is built from algorithms!
                
                ## What Makes a Good Algorithm?
                • **Clear**: Easy to understand and follow
                • **Efficient**: Solves the problem quickly
                • **Correct**: Always gives the right answer
                • **Complete**: Handles all possible cases
                
                ## Algorithm Examples in Daily Life
                • Following a recipe to cook
                • Directions to get somewhere
                • Instructions to assemble furniture
                • Steps to solve a math problem
                
                ## Flowcharts
                Flowcharts help us visualize algorithms using shapes:
                • **Oval**: Start/End
                • **Rectangle**: Process/Action
                • **Diamond**: Decision/Question
                • **Arrow**: Flow direction
            """.trimIndent(),
            codeExamples = listOf(
                CodeExample(
                    title = "Finding the Largest Number",
                    description = "Algorithm to find the biggest number in a list",
                    code = """
                        1. Start with the first number as 'largest'
                        2. Look at the next number
                        3. If it's bigger than 'largest', make it the new 'largest'
                        4. Repeat steps 2-3 for all remaining numbers
                        5. The final 'largest' is your answer
                    """.trimIndent(),
                    language = "Algorithm"
                ),
                CodeExample(
                    title = "Simple Decision Making",
                    description = "Algorithm with conditions",
                    code = """
                        IF it's raining THEN
                            Take an umbrella
                        ELSE
                            Wear sunglasses
                        END IF
                    """.trimIndent(),
                    language = "Pseudocode"
                )
            )
        ),
        "variables" to ProgrammingTopic(
            title = "Variables and Data",
            icon = Icons.Default.Storage,
            content = """
                Variables are like labeled boxes where we store information that our program can use and change.
                
                ## What are Variables?
                Think of variables as containers with names. Just like you might have a box labeled "toys" or "books", variables have names that describe what they contain.
                
                ## Types of Data
                • **Numbers**: For counting, calculating (age, score, temperature)
                • **Text**: For words and sentences (name, message, address)
                • **True/False**: For yes/no questions (is it raining? is the door open?)
                
                ## Variable Rules
                • Names should be descriptive (use 'age' not 'x')
                • No spaces in names (use 'firstName' not 'first name')
                • Start with a letter, not a number
                • Case matters ('Age' and 'age' are different)
                
                ## Why Use Variables?
                • **Store Information**: Keep track of important data
                • **Reuse Values**: Use the same value multiple times
                • **Change Values**: Update information as needed
                • **Make Code Readable**: Clear names make code easier to understand
            """.trimIndent(),
            codeExamples = listOf(
                CodeExample(
                    title = "Variable Examples",
                    description = "Different types of variables",
                    code = """
                        playerName = "Alex"
                        playerScore = 150
                        gameOver = false
                        lives = 3
                        
                        // Using variables
                        display "Hello " + playerName
                        display "Your score is " + playerScore
                    """.trimIndent(),
                    language = "Pseudocode"
                ),
                CodeExample(
                    title = "Changing Variables",
                    description = "How variables can change during a program",
                    code = """
                        score = 0
                        display "Starting score: " + score
                        
                        score = score + 10
                        display "After bonus: " + score
                        
                        score = score * 2
                        display "After doubling: " + score
                    """.trimIndent(),
                    language = "Pseudocode"
                )
            )
        ),
        "loops" to ProgrammingTopic(
            title = "Loops and Repetition",
            icon = Icons.Default.Repeat,
            content = """
                Loops allow us to repeat actions without writing the same code over and over again. They're one of the most powerful tools in programming!
                
                ## Why Use Loops?
                Imagine you want to print "Hello" 100 times. Without loops, you'd need to write the same line 100 times! Loops let you write it once and repeat it automatically.
                
                ## Types of Loops
                
                ### For Loops
                Use when you know exactly how many times to repeat:
                • Count from 1 to 10
                • Process each item in a list
                • Repeat an action a specific number of times
                
                ### While Loops
                Use when you want to repeat until something changes:
                • Keep asking for input until user enters "quit"
                • Keep playing music until the song ends
                • Keep rolling dice until you get a 6
                
                ## Loop Examples in Real Life
                • Brushing each tooth (for each tooth in mouth)
                • Washing dishes (while there are dirty dishes)
                • Reading pages (for each page in book)
                • Waiting for bus (while bus hasn't arrived)
            """.trimIndent(),
            codeExamples = listOf(
                CodeExample(
                    title = "Counting Loop",
                    description = "Print numbers from 1 to 5",
                    code = """
                        FOR count = 1 TO 5
                            display "Number: " + count
                        END FOR
                        
                        // Output:
                        // Number: 1
                        // Number: 2
                        // Number: 3
                        // Number: 4
                        // Number: 5
                    """.trimIndent(),
                    language = "Pseudocode"
                ),
                CodeExample(
                    title = "Guessing Game Loop",
                    description = "Keep asking until correct guess",
                    code = """
                        secretNumber = 7
                        guess = 0
                        
                        WHILE guess != secretNumber
                            display "Guess a number: "
                            guess = getUserInput()
                            
                            IF guess < secretNumber THEN
                                display "Too low!"
                            ELSE IF guess > secretNumber THEN
                                display "Too high!"
                            END IF
                        END WHILE
                        
                        display "Correct! You win!"
                    """.trimIndent(),
                    language = "Pseudocode"
                )
            )
        )
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Programming Basics") },
                navigationIcon = {
                    IconButton(onClick = { navController.navigateUp() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { paddingValues ->
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            // Topic selector
            LazyColumn(
                modifier = Modifier
                    .width(200.dp)
                    .fillMaxHeight()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                item {
                    Text(
                        text = "Topics",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(bottom = 8.dp)
                    )
                }
                
                items(programmingTopics.keys.toList()) { topicKey ->
                    val topic = programmingTopics[topicKey]!!
                    FilterChip(
                        onClick = { selectedTopic = topicKey },
                        label = { 
                            Row(
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    topic.icon,
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = topic.title.split(" ")[0],
                                    style = MaterialTheme.typography.bodySmall
                                )
                            }
                        },
                        selected = selectedTopic == topicKey,
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = MaterialTheme.colorScheme.primary,
                            selectedLabelColor = MaterialTheme.colorScheme.onPrimary,
                            containerColor = MaterialTheme.colorScheme.surface,
                            labelColor = MaterialTheme.colorScheme.onSurface
                        ),
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
            
            // Topic content
            LazyColumn(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                val currentTopic = programmingTopics[selectedTopic]!!
                
                item {
                    Card(
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.primaryContainer
                        )
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.padding(bottom = 16.dp)
                            ) {
                                Icon(
                                    currentTopic.icon,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(32.dp)
                                )
                                Spacer(modifier = Modifier.width(12.dp))
                                Text(
                                    text = currentTopic.title,
                                    style = MaterialTheme.typography.headlineSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer
                                )
                            }
                            
                            Text(
                                text = currentTopic.content,
                                style = MaterialTheme.typography.bodyMedium,
                                lineHeight = MaterialTheme.typography.bodyMedium.lineHeight * 1.2,
                                color = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                        }
                    }
                }
                
                // Code examples
                items(currentTopic.codeExamples) { example ->
                    Card(
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.secondaryContainer
                        )
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp)
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.padding(bottom = 8.dp)
                            ) {
                                Icon(
                                    Icons.Default.Code,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.secondary,
                                    modifier = Modifier.size(20.dp)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = example.title,
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSecondaryContainer
                                )
                                Spacer(modifier = Modifier.weight(1f))
                                Surface(
                                    color = MaterialTheme.colorScheme.secondaryContainer,
                                    shape = RoundedCornerShape(4.dp)
                                ) {
                                    Text(
                                        text = example.language,
                                        style = MaterialTheme.typography.labelSmall,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                        color = MaterialTheme.colorScheme.onSecondaryContainer
                                    )
                                }
                            }
                            
                            Text(
                                text = example.description,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.8f),
                                modifier = Modifier.padding(bottom = 12.dp)
                            )
                            
                            Surface(
                                color = MaterialTheme.colorScheme.surfaceVariant,
                                shape = RoundedCornerShape(8.dp)
                            ) {
                                Text(
                                    text = example.code,
                                    fontFamily = FontFamily.Monospace,
                                    style = MaterialTheme.typography.bodySmall,
                                    modifier = Modifier.padding(12.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

data class ProgrammingTopic(
    val title: String,
    val icon: androidx.compose.ui.graphics.vector.ImageVector,
    val content: String,
    val codeExamples: List<CodeExample>
)

data class CodeExample(
    val title: String,
    val description: String,
    val code: String,
    val language: String
)
