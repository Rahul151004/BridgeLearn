package rbhat.bridgelearn.io.ui.readings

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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HumanBodySystemsScreen(navController: NavController) {
    var selectedSystem by remember { mutableStateOf("circulatory") }
    
    val bodySystems = mapOf(
        "circulatory" to BodySystem(
            name = "Circulatory System",
            icon = Icons.Default.Favorite,
            description = "The circulatory system transports blood, nutrients, and oxygen throughout the body.",
            keyFacts = listOf(
                "The heart pumps about 5 liters of blood per minute",
                "Blood vessels stretch over 60,000 miles in an adult",
                "The heart beats about 100,000 times per day",
                "Red blood cells live for about 120 days"
            ),
            components = listOf(
                "Heart - The muscular pump that circulates blood",
                "Arteries - Carry oxygen-rich blood away from the heart",
                "Veins - Return oxygen-poor blood to the heart",
                "Capillaries - Tiny vessels where gas exchange occurs",
                "Blood - Carries nutrients, oxygen, and waste products"
            ),
            functions = listOf(
                "Transport oxygen and nutrients to cells",
                "Remove waste products from tissues",
                "Regulate body temperature",
                "Fight infections through white blood cells",
                "Maintain fluid balance in the body"
            )
        ),
        "respiratory" to BodySystem(
            name = "Respiratory System",
            icon = Icons.Default.Air,
            description = "The respiratory system enables gas exchange, bringing oxygen into the body and removing carbon dioxide.",
            keyFacts = listOf(
                "We breathe about 20,000 times per day",
                "Lungs contain about 300 million air sacs (alveoli)",
                "The surface area of lungs is about the size of a tennis court",
                "We can survive only 3-4 minutes without oxygen"
            ),
            components = listOf(
                "Nose and Mouth - Entry points for air",
                "Trachea - The windpipe that carries air to lungs",
                "Bronchi - Main airways that branch into the lungs",
                "Bronchioles - Smaller airways in the lungs",
                "Alveoli - Tiny air sacs where gas exchange occurs",
                "Diaphragm - Muscle that helps with breathing"
            ),
            functions = listOf(
                "Bring oxygen into the body",
                "Remove carbon dioxide from the body",
                "Filter and warm incoming air",
                "Produce sounds for speech",
                "Help maintain pH balance in blood"
            )
        ),
        "digestive" to BodySystem(
            name = "Digestive System",
            icon = Icons.Default.Restaurant,
            description = "The digestive system breaks down food into nutrients that the body can absorb and use for energy.",
            keyFacts = listOf(
                "Food takes 6-8 hours to pass through the stomach and small intestine",
                "The small intestine is about 20 feet long",
                "Stomach acid is strong enough to dissolve metal",
                "The liver performs over 500 different functions"
            ),
            components = listOf(
                "Mouth - Begins mechanical and chemical digestion",
                "Esophagus - Tube that carries food to the stomach",
                "Stomach - Churns food and begins protein digestion",
                "Small Intestine - Main site of nutrient absorption",
                "Large Intestine - Absorbs water and forms waste",
                "Liver - Produces bile and processes nutrients",
                "Pancreas - Produces digestive enzymes"
            ),
            functions = listOf(
                "Break down food into smaller molecules",
                "Absorb nutrients into the bloodstream",
                "Eliminate waste products",
                "Produce digestive enzymes and acids",
                "Store and release energy"
            )
        ),
        "nervous" to BodySystem(
            name = "Nervous System",
            icon = Icons.Default.Psychology,
            description = "The nervous system controls and coordinates body activities through electrical signals.",
            keyFacts = listOf(
                "The brain contains about 86 billion neurons",
                "Nerve signals can travel at speeds up to 120 m/s",
                "The brain uses about 20% of the body's energy",
                "We have over 7 trillion nerve connections"
            ),
            components = listOf(
                "Brain - Control center of the nervous system",
                "Spinal Cord - Main pathway for nerve signals",
                "Neurons - Nerve cells that transmit signals",
                "Sensory Organs - Eyes, ears, nose, tongue, skin",
                "Peripheral Nerves - Connect brain and spinal cord to body"
            ),
            functions = listOf(
                "Process sensory information",
                "Control voluntary and involuntary movements",
                "Regulate body functions like heartbeat and breathing",
                "Enable thinking, memory, and emotions",
                "Coordinate responses to stimuli"
            )
        )
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Human Body Systems") },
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
            // System selector
            LazyColumn(
                modifier = Modifier
                    .width(200.dp)
                    .fillMaxHeight()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                item {
                    Text(
                        text = "Body Systems",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(bottom = 8.dp)
                    )
                }
                
                items(bodySystems.keys.toList()) { systemKey ->
                    val system = bodySystems[systemKey]!!
                    FilterChip(
                        onClick = { selectedSystem = systemKey },
                        label = { 
                            Row(
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    system.icon,
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = system.name.split(" ")[0],
                                    style = MaterialTheme.typography.bodySmall
                                )
                            }
                        },
                        selected = selectedSystem == systemKey,
                        modifier = Modifier.fillMaxWidth(),
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = MaterialTheme.colorScheme.primary,
                            selectedLabelColor = MaterialTheme.colorScheme.onPrimary,
                            containerColor = MaterialTheme.colorScheme.surface,
                            labelColor = MaterialTheme.colorScheme.onSurface
                        )
                    )
                }
            }
            
            // System details
            LazyColumn(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                val currentSystem = bodySystems[selectedSystem]!!
                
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
                                modifier = Modifier.padding(bottom = 8.dp)
                            ) {
                                Icon(
                                    currentSystem.icon,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.primary,
                                    modifier = Modifier.size(32.dp)
                                )
                                Spacer(modifier = Modifier.width(12.dp))
                                Text(
                                    text = currentSystem.name,
                                    style = MaterialTheme.typography.headlineSmall,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onPrimaryContainer
                                )
                            }
                            
                            Text(
                                text = currentSystem.description,
                                style = MaterialTheme.typography.bodyLarge,
                                color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.8f)
                            )
                        }
                    }
                }
                
                item {
                    Card(
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.secondaryContainer
                        )
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp)
                        ) {
                            Text(
                                text = "Key Facts",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(bottom = 12.dp),
                                color = MaterialTheme.colorScheme.onSecondaryContainer
                            )
                            
                            currentSystem.keyFacts.forEach { fact ->
                                Row(
                                    modifier = Modifier.padding(vertical = 4.dp)
                                ) {
                                    Icon(
                                        Icons.Default.Circle,
                                        contentDescription = null,
                                        modifier = Modifier.size(8.dp),
                                        tint = MaterialTheme.colorScheme.primary
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        text = fact,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSecondaryContainer
                                    )
                                }
                            }
                        }
                    }
                }
                
                item {
                    Card(
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.tertiaryContainer
                        )
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp)
                        ) {
                            Text(
                                text = "Main Components",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(bottom = 12.dp),
                                color = MaterialTheme.colorScheme.onTertiaryContainer
                            )
                            
                            currentSystem.components.forEach { component ->
                                val parts = component.split(" - ")
                                Card(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 2.dp),
                                    colors = CardDefaults.cardColors(
                                        containerColor = MaterialTheme.colorScheme.surfaceVariant
                                    )
                                ) {
                                    Column(
                                        modifier = Modifier.padding(12.dp)
                                    ) {
                                        Text(
                                            text = parts[0],
                                            style = MaterialTheme.typography.bodyMedium,
                                            fontWeight = FontWeight.Bold,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                        if (parts.size > 1) {
                                            Text(
                                                text = parts[1],
                                                style = MaterialTheme.typography.bodySmall,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f)
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                
                item {
                    Card(
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.surfaceVariant
                        )
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp)
                        ) {
                            Text(
                                text = "Functions",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(bottom = 12.dp),
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            
                            currentSystem.functions.forEachIndexed { index, function ->
                                Row(
                                    modifier = Modifier.padding(vertical = 4.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Surface(
                                        shape = RoundedCornerShape(12.dp),
                                        color = MaterialTheme.colorScheme.primary,
                                        modifier = Modifier.size(24.dp)
                                    ) {
                                        Text(
                                            text = "${index + 1}",
                                            color = Color.White,
                                            style = MaterialTheme.typography.labelSmall,
                                            textAlign = TextAlign.Center,
                                            modifier = Modifier.padding(4.dp)
                                        )
                                    }
                                    Spacer(modifier = Modifier.width(12.dp))
                                    Text(
                                        text = function,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

data class BodySystem(
    val name: String,
    val icon: androidx.compose.ui.graphics.vector.ImageVector,
    val description: String,
    val keyFacts: List<String>,
    val components: List<String>,
    val functions: List<String>
)
