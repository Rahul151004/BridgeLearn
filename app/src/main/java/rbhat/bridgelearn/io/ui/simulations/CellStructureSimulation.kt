package rbhat.bridgelearn.io.ui.simulations

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController

data class CellOrganelle(
    val name: String,
    val description: String,
    val function: String,
    val position: Offset,
    val size: Float,
    val color: Color
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CellStructureSimulation(navController: NavController) {
    var selectedOrganelle by remember { mutableStateOf<CellOrganelle?>(null) }
    var showLabels by remember { mutableStateOf(false) }
    var cellType by remember { mutableStateOf("animal") } // "animal" or "plant"
    
    val animalCellOrganelles = listOf(
        CellOrganelle("Nucleus", "Control center of the cell", "Controls cell activities and contains DNA", Offset(400f, 300f), 80f, Color(0xFF8E24AA)),
        CellOrganelle("Mitochondria", "Powerhouse of the cell", "Produces energy (ATP) for the cell", Offset(250f, 200f), 60f, Color(0xFF43A047)),
        CellOrganelle("Ribosomes", "Protein factories", "Synthesize proteins", Offset(300f, 350f), 20f, Color(0xFF1E88E5)),
        CellOrganelle("Endoplasmic Reticulum", "Transport system", "Transports materials throughout the cell", Offset(350f, 250f), 40f, Color(0xFFFF7043)),
        CellOrganelle("Golgi Apparatus", "Packaging center", "Modifies and packages proteins", Offset(450f, 200f), 50f, Color(0xFFFFA726)),
        CellOrganelle("Lysosomes", "Cell cleaners", "Digest waste and worn-out organelles", Offset(200f, 300f), 30f, Color(0xFFEF5350))
    )
    
    val plantCellOrganelles = animalCellOrganelles + listOf(
        CellOrganelle("Chloroplasts", "Photosynthesis centers", "Convert sunlight into energy", Offset(150f, 150f), 70f, Color(0xFF66BB6A)),
        CellOrganelle("Cell Wall", "Rigid outer layer", "Provides structure and protection", Offset(400f, 300f), 120f, Color(0xFF8D6E63)),
        CellOrganelle("Large Vacuole", "Storage compartment", "Stores water and maintains cell pressure", Offset(500f, 350f), 90f, Color(0xFF42A5F5))
    )
    
    val currentOrganelles = if (cellType == "plant") plantCellOrganelles else animalCellOrganelles

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Cell Structure Explorer") },
                navigationIcon = {
                    IconButton(onClick = { navController.navigateUp() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                },
                actions = {
                    IconButton(onClick = { showLabels = !showLabels }) {
                        Icon(
                            if (showLabels) Icons.Default.VisibilityOff else Icons.Default.Visibility,
                            contentDescription = if (showLabels) "Hide Labels" else "Show Labels"
                        )
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            // Cell type selector
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalArrangement = Arrangement.Center
            ) {
                FilterChip(
                    onClick = { cellType = "animal" },
                    label = { Text("Animal Cell") },
                    selected = cellType == "animal",
                    modifier = Modifier.padding(end = 8.dp),
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = MaterialTheme.colorScheme.primary,
                        selectedLabelColor = MaterialTheme.colorScheme.onPrimary,
                        containerColor = MaterialTheme.colorScheme.surface,
                        labelColor = MaterialTheme.colorScheme.onSurface
                    )
                )
                FilterChip(
                    onClick = { cellType = "plant" },
                    label = { Text("Plant Cell") },
                    selected = cellType == "plant",
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = MaterialTheme.colorScheme.primary,
                        selectedLabelColor = MaterialTheme.colorScheme.onPrimary,
                        containerColor = MaterialTheme.colorScheme.surface,
                        labelColor = MaterialTheme.colorScheme.onSurface
                    )
                )
            }
            
            Row(
                modifier = Modifier.fillMaxSize()
            ) {
                // Cell visualization
                Box(
                    modifier = Modifier
                        .weight(2f)
                        .fillMaxHeight()
                        .padding(16.dp)
                ) {
                    Card(
                        modifier = Modifier.fillMaxSize(),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFFF5F5F5))
                    ) {
                        Canvas(
                            modifier = Modifier
                                .fillMaxSize()
                                .clickable { selectedOrganelle = null }
                        ) {
                            // Draw cell membrane
                            drawCircle(
                                color = Color(0xFF795548),
                                radius = 280f,
                                center = Offset(size.width / 2, size.height / 2),
                                style = androidx.compose.ui.graphics.drawscope.Stroke(width = 8f)
                            )
                            
                            // Draw cell wall for plant cells
                            if (cellType == "plant") {
                                drawRect(
                                    color = Color(0xFF8D6E63),
                                    topLeft = Offset(size.width / 2 - 300f, size.height / 2 - 300f),
                                    size = androidx.compose.ui.geometry.Size(600f, 600f),
                                    style = androidx.compose.ui.graphics.drawscope.Stroke(width = 12f)
                                )
                            }
                            
                            // Draw organelles
                            currentOrganelles.forEach { organelle ->
                                val center = Offset(
                                    size.width / 2 + organelle.position.x - 400f,
                                    size.height / 2 + organelle.position.y - 300f
                                )
                                
                                drawCircle(
                                    color = organelle.color,
                                    radius = organelle.size,
                                    center = center
                                )
                                
                                // Labels will be drawn as overlay Text composables
                            }
                        }
                    }
                    
                    // Clickable organelles overlay
                    currentOrganelles.forEach { organelle ->
                        Box(
                            modifier = Modifier
                                .offset(
                                    x = (organelle.position.x - organelle.size).dp,
                                    y = (organelle.position.y - organelle.size).dp
                                )
                                .size((organelle.size * 2).dp)
                                .clip(CircleShape)
                                .clickable { selectedOrganelle = organelle }
                        )
                    }
                    
                    // Labels overlay
                    if (showLabels) {
                        currentOrganelles.forEach { organelle ->
                            Text(
                                text = organelle.name,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier
                                    .offset(
                                        x = (organelle.position.x - organelle.name.length * 3).dp,
                                        y = (organelle.position.y + organelle.size + 10).dp
                                    )
                                    .background(
                                        MaterialTheme.colorScheme.surface.copy(alpha = 0.8f),
                                        RoundedCornerShape(4.dp)
                                    )
                                    .padding(horizontal = 4.dp, vertical = 2.dp)
                            )
                        }
                    }
                }
                
                // Information panel
                Card(
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxHeight()
                        .padding(16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surfaceVariant
                    )
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(16.dp)
                    ) {
                        Text(
                            text = "Cell Organelles",
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(bottom = 16.dp),
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        
                        if (selectedOrganelle != null) {
                            OrganelleInfo(selectedOrganelle!!)
                        } else {
                            Text(
                                text = "Click on an organelle to learn more about it!",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f)
                            )
                            
                            Spacer(modifier = Modifier.height(16.dp))
                            
                            Text(
                                text = "Available Organelles:",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            
                            LazyColumn {
                                items(currentOrganelles) { organelle ->
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(vertical = 4.dp)
                                            .clickable { selectedOrganelle = organelle },
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Box(
                                            modifier = Modifier
                                                .size(16.dp)
                                                .background(organelle.color, CircleShape)
                                        )
                                        Spacer(modifier = Modifier.width(8.dp))
                                        Text(
                                            text = organelle.name,
                                            style = MaterialTheme.typography.bodyMedium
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
}

@Composable
fun OrganelleInfo(organelle: CellOrganelle) {
    Column {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(bottom = 8.dp)
        ) {
            Box(
                modifier = Modifier
                    .size(24.dp)
                    .background(organelle.color, CircleShape)
            )
            Spacer(modifier = Modifier.width(12.dp))
            Text(
                text = organelle.name,
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )
        }
        
        Text(
            text = organelle.description,
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.padding(bottom = 8.dp)
        )
        
        Text(
            text = "Function:",
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(bottom = 4.dp)
        )
        
        Text(
            text = organelle.function,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.8f)
        )
    }
}
