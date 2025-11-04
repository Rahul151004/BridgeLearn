package rbhat.bridgelearn.io.ui.simulations

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import kotlin.math.pow

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BinaryConverterSimulation(navController: NavController) {
    var decimalInput by remember { mutableStateOf("") }
    var binaryResult by remember { mutableStateOf("") }
    var showSteps by remember { mutableStateOf(false) }
    var conversionSteps by remember { mutableStateOf<List<ConversionStep>>(emptyList()) }
    var selectedBit by remember { mutableStateOf(-1) }
    
    // Practice mode
    var practiceMode by remember { mutableStateOf(false) }
    var practiceQuestion by remember { mutableStateOf(generateRandomNumber()) }
    var userBinaryAnswer by remember { mutableStateOf("") }
    var showAnswer by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Binary Number System") },
                navigationIcon = {
                    IconButton(onClick = { navController.navigateUp() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(onClick = { showSteps = !showSteps }) {
                        Icon(
                            if (showSteps) Icons.Default.VisibilityOff else Icons.Default.Visibility,
                            contentDescription = if (showSteps) "Hide Steps" else "Show Steps"
                        )
                    }
                }
            )
        }
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(MaterialTheme.colorScheme.background)
                .padding(paddingValues)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Mode selector
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.Center
                ) {
                    FilterChip(
                        onClick = { practiceMode = false },
                        label = { Text("Converter") },
                        selected = !practiceMode,
                        modifier = Modifier.padding(end = 8.dp),
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = MaterialTheme.colorScheme.primary,
                            selectedLabelColor = MaterialTheme.colorScheme.onPrimary,
                            containerColor = MaterialTheme.colorScheme.surface,
                            labelColor = MaterialTheme.colorScheme.onSurface
                        )
                    )
                    FilterChip(
                        onClick = { 
                            practiceMode = true
                            practiceQuestion = generateRandomNumber()
                            userBinaryAnswer = ""
                            showAnswer = false
                        },
                        label = { Text("Practice") },
                        selected = practiceMode,
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = MaterialTheme.colorScheme.primary,
                            selectedLabelColor = MaterialTheme.colorScheme.onPrimary,
                            containerColor = MaterialTheme.colorScheme.surface,
                            labelColor = MaterialTheme.colorScheme.onSurface
                        )
                    )
                }
            }
            
            if (!practiceMode) {
                // Converter Mode
                item {
                    Card(
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.primaryContainer
                        )
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp)
                        ) {
                            Text(
                                text = "Decimal to Binary Converter",
                                style = MaterialTheme.typography.headlineSmall,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(bottom = 16.dp),
                                color = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                            
                            OutlinedTextField(
                                value = decimalInput,
                                onValueChange = { input ->
                                    if (input.all { it.isDigit() } && input.length <= 8) {
                                        decimalInput = input
                                        if (input.isNotEmpty()) {
                                            val decimal = input.toIntOrNull()
                                            if (decimal != null && decimal <= 255) {
                                                binaryResult = decimal.toString(2)
                                                conversionSteps = generateConversionSteps(decimal)
                                            }
                                        } else {
                                            binaryResult = ""
                                            conversionSteps = emptyList()
                                        }
                                    }
                                },
                                label = { Text("Enter decimal number (0-255)") },
                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                                modifier = Modifier.fillMaxWidth(),
                                colors = OutlinedTextFieldDefaults.colors(
                                    focusedBorderColor = MaterialTheme.colorScheme.primary,
                                    unfocusedBorderColor = MaterialTheme.colorScheme.outline,
                                    focusedLabelColor = MaterialTheme.colorScheme.onSurface,
                                    unfocusedLabelColor = MaterialTheme.colorScheme.onSurface,
                                    focusedTextColor = MaterialTheme.colorScheme.onSurface,
                                    unfocusedTextColor = MaterialTheme.colorScheme.onSurface,
                                    focusedContainerColor = MaterialTheme.colorScheme.surface,
                                    unfocusedContainerColor = MaterialTheme.colorScheme.surface
                                )
                            )
                            
                            if (binaryResult.isNotEmpty()) {
                                Spacer(modifier = Modifier.height(16.dp))
                                
                                Text(
                                    text = "Binary Result:",
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer
                                )
                                
                                Text(
                                    text = binaryResult,
                                    style = MaterialTheme.typography.headlineMedium,
                                    fontFamily = FontFamily.Monospace,
                                    color = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.padding(vertical = 8.dp)
                                )
                            }
                        }
                    }
                }
                
                // Binary visualization
                if (binaryResult.isNotEmpty()) {
                    item {
                        BinaryVisualization(
                            binaryString = binaryResult,
                            selectedBit = selectedBit,
                            onBitClick = { selectedBit = if (selectedBit == it) -1 else it }
                        )
                    }
                }
                
                // Conversion steps
                if (showSteps && conversionSteps.isNotEmpty()) {
                    item {
                        ConversionStepsCard(conversionSteps)
                    }
                }
            } else {
                // Practice Mode
                item {
                    PracticeCard(
                        question = practiceQuestion,
                        userAnswer = userBinaryAnswer,
                        onAnswerChange = { userBinaryAnswer = it },
                        showAnswer = showAnswer,
                        onCheckAnswer = { showAnswer = true },
                        onNextQuestion = {
                            practiceQuestion = generateRandomNumber()
                            userBinaryAnswer = ""
                            showAnswer = false
                        }
                    )
                }
            }
            
            // Educational content
            item {
                EducationalContent()
            }
        }
    }
}

@Composable
fun BinaryVisualization(
    binaryString: String,
    selectedBit: Int,
    onBitClick: (Int) -> Unit
) {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = "Binary Breakdown",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 16.dp),
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )
            
            // Bit positions
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(4.dp),
                modifier = Modifier.padding(bottom = 8.dp)
            ) {
                items(8) { index ->
                    val bitIndex = 7 - index
                    val bit = if (bitIndex < binaryString.length) {
                        binaryString[binaryString.length - 1 - bitIndex].toString()
                    } else "0"
                    
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = "2^$bitIndex",
                            style = MaterialTheme.typography.bodySmall,
                            fontSize = 10.sp
                        )
                        Text(
                            text = (2.0.pow(bitIndex)).toInt().toString(),
                            style = MaterialTheme.typography.bodySmall,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold
                        )
                        Box(
                            modifier = Modifier
                                .size(48.dp)
                                .clip(RoundedCornerShape(8.dp))
                                .background(
                                    if (selectedBit == bitIndex) MaterialTheme.colorScheme.primary
                                    else if (bit == "1") MaterialTheme.colorScheme.primaryContainer
                                    else MaterialTheme.colorScheme.surface
                                )
                                .border(
                                    1.dp,
                                    MaterialTheme.colorScheme.outline,
                                    RoundedCornerShape(8.dp)
                                )
                                .clickable { onBitClick(bitIndex) },
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = bit,
                                style = MaterialTheme.typography.titleLarge,
                                fontFamily = FontFamily.Monospace,
                                color = if (selectedBit == bitIndex) MaterialTheme.colorScheme.onPrimary
                                       else MaterialTheme.colorScheme.onSurface
                            )
                        }
                    }
                }
            }
            
            if (selectedBit >= 0) {
                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.secondaryContainer
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp)
                    ) {
                        Text(
                            text = "Bit Position $selectedBit",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "Value: 2^$selectedBit = ${(2.0.pow(selectedBit)).toInt()}",
                            style = MaterialTheme.typography.bodyMedium
                        )
                        val bitValue = if (selectedBit < binaryString.length) {
                            binaryString[binaryString.length - 1 - selectedBit].toString()
                        } else "0"
                        Text(
                            text = "Contributes: ${if (bitValue == "1") (2.0.pow(selectedBit)).toInt() else 0} to the total",
                            style = MaterialTheme.typography.bodyMedium
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun ConversionStepsCard(steps: List<ConversionStep>) {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = "Conversion Steps",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 16.dp),
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            
            steps.forEach { step ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        text = "${step.dividend} ÷ 2 =",
                        style = MaterialTheme.typography.bodyMedium,
                        fontFamily = FontFamily.Monospace,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        text = "${step.quotient} remainder ${step.remainder}",
                        style = MaterialTheme.typography.bodyMedium,
                        fontFamily = FontFamily.Monospace,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Read remainders from bottom to top to get binary result",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f),
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

@Composable
fun PracticeCard(
    question: Int,
    userAnswer: String,
    onAnswerChange: (String) -> Unit,
    showAnswer: Boolean,
    onCheckAnswer: () -> Unit,
    onNextQuestion: () -> Unit
) {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = "Practice Mode",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 16.dp),
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )
            
            Text(
                text = "Convert $question to binary:",
                style = MaterialTheme.typography.titleMedium,
                modifier = Modifier.padding(bottom = 16.dp),
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )
            
            OutlinedTextField(
                value = userAnswer,
                onValueChange = { input ->
                    if (input.all { it == '0' || it == '1' } && input.length <= 8) {
                        onAnswerChange(input)
                    }
                },
                label = { Text("Enter binary (0s and 1s only)") },
                modifier = Modifier.fillMaxWidth(),
                enabled = !showAnswer,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = MaterialTheme.colorScheme.primary,
                    unfocusedBorderColor = MaterialTheme.colorScheme.outline,
                    focusedLabelColor = MaterialTheme.colorScheme.onSurface,
                    unfocusedLabelColor = MaterialTheme.colorScheme.onSurface,
                    focusedTextColor = MaterialTheme.colorScheme.onSurface,
                    unfocusedTextColor = MaterialTheme.colorScheme.onSurface,
                    focusedContainerColor = MaterialTheme.colorScheme.surface,
                    unfocusedContainerColor = MaterialTheme.colorScheme.surface,
                    disabledBorderColor = MaterialTheme.colorScheme.outline.copy(alpha = 0.5f),
                    disabledLabelColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f),
                    disabledTextColor = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f),
                    disabledContainerColor = MaterialTheme.colorScheme.surface.copy(alpha = 0.5f)
                )
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            if (!showAnswer) {
                Button(
                    onClick = onCheckAnswer,
                    modifier = Modifier.fillMaxWidth(),
                    enabled = userAnswer.isNotEmpty()
                ) {
                    Text("Check Answer")
                }
            } else {
                val correctAnswer = question.toString(2)
                val isCorrect = userAnswer == correctAnswer
                
                Card(
                    colors = CardDefaults.cardColors(
                        containerColor = if (isCorrect) Color(0xFF4CAF50) else Color(0xFFF44336)
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Text(
                            text = if (isCorrect) "Correct! 🎉" else "Not quite right 🤔",
                            style = MaterialTheme.typography.titleMedium,
                            color = Color.White,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "Correct answer: $correctAnswer",
                            style = MaterialTheme.typography.bodyMedium,
                            color = Color.White,
                            fontFamily = FontFamily.Monospace
                        )
                        if (!isCorrect && userAnswer.isNotEmpty()) {
                            Text(
                                text = "Your answer: $userAnswer",
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color.White,
                                fontFamily = FontFamily.Monospace
                            )
                        }
                    }
                }
                
                Spacer(modifier = Modifier.height(16.dp))
                
                Button(
                    onClick = onNextQuestion,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Next Question")
                }
            }
        }
    }
}

@Composable
fun EducationalContent() {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Text(
                text = "About Binary Numbers",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 16.dp),
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )
            
            Text(
                text = "Binary is the base-2 number system used by computers. It only uses two digits: 0 and 1.",
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.padding(bottom = 8.dp),
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )
            
            Text(
                text = "Each position represents a power of 2:",
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(bottom = 8.dp),
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )
            
            Text(
                text = "• Position 0 (rightmost): 2⁰ = 1\n• Position 1: 2¹ = 2\n• Position 2: 2² = 4\n• Position 3: 2³ = 8\n• And so on...",
                style = MaterialTheme.typography.bodyMedium,
                fontFamily = FontFamily.Monospace,
                color = MaterialTheme.colorScheme.onPrimaryContainer
            )
        }
    }
}

data class ConversionStep(
    val dividend: Int,
    val quotient: Int,
    val remainder: Int
)

fun generateConversionSteps(decimal: Int): List<ConversionStep> {
    val steps = mutableListOf<ConversionStep>()
    var current = decimal
    
    while (current > 0) {
        val quotient = current / 2
        val remainder = current % 2
        steps.add(ConversionStep(current, quotient, remainder))
        current = quotient
    }
    
    return steps
}

fun generateRandomNumber(): Int {
    return (1..255).random()
}
