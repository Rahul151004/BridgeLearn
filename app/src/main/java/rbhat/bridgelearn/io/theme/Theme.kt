package rbhat.bridgelearn.io.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// Color definitions
val Purple80 = Color(0xFFD0BCFF)
val PurpleGrey80 = Color(0xFFCCC2DC)
val Pink80 = Color(0xFFEFB8C8)

val Purple40 = Color(0xFF6650a4)
val PurpleGrey40 = Color(0xFF625b71)
val Pink40 = Color(0xFF7D5260)

val bloomBlue = Color(0xFF136FFD)

// Custom colors for EduBridge
val LightBlue = Color(0xFF6B9AC4)
val DarkBlue = Color(0xFF2E4057)
val AccentOrange = Color(0xFFF78154)
val BackgroundLight = Color(0xFFF8F9FA)
val BackgroundDark = Color(0xFF1A1B1E)

val updatedDarkColorScheme = darkColorScheme(
    primary = Color(0XFF37B6E9),       // Light blue for dark theme
    secondary = Color(0xFF03DAC6),     // Aqua Green
    tertiary = Color(0xFFFFB74D),      // Warm Amber
    background = Color(0xFF222834),    // Soft Black
    surface = Color(0xFF353F54),       // Darker Gray
    surfaceVariant = Color(0XFF37B6E9), // Blue surface variants for dark theme
    primaryContainer = Color(0XFF37B6E9), // Blue container
    secondaryContainer = Color(0xFF03DAC6), // Aqua container
    tertiaryContainer = Color(0xFFFFB74D), // Amber container
    onPrimary = Color.Black,           // Text/icons on primary buttons
    onSecondary = Color.Black,         // Text/icons on secondary buttons
    onTertiary = Color.Black,          // Text/icons on tertiary elements
    onBackground = Color(0xFFE0E0E0),  // Light Gray for text
    onSurface = Color(0xFFFFFFFF),     // White for high-emphasis content
    onSurfaceVariant = Color.White,    // White text on blue surface variant
    onPrimaryContainer = Color.Black,  // Black text on blue container
    onSecondaryContainer = Color.Black, // Black text on aqua container
    onTertiaryContainer = Color.Black, // Black text on amber container
    error = Color(0xFFCF6679),         // Muted Red
)

val LightColorScheme = lightColorScheme(
    primary = bloomBlue,                    // Use your blue theme
    secondary = LightBlue,                  // Light blue for secondary elements
    tertiary = AccentOrange,                // Orange accent
    background = BackgroundLight,           // Light background
    surface = Color.White,                  // White surfaces
    surfaceVariant = bloomBlue,             // Blue surface variants - this is key!
    primaryContainer = Color(0xFFE3F2FD),  // Light blue container
    secondaryContainer = Color(0xFFF0F8FF), // Very light blue container
    tertiaryContainer = Color(0xFFFFE0B2), // Light orange container
    onPrimary = Color.White,                // White text on blue
    onSecondary = Color.Black,              // Black text on light blue
    onTertiary = Color.White,               // White text on orange
    onBackground = Color.Black,             // Black text on light background
    onSurface = Color.Black,                // Black text on white surface
    onSurfaceVariant = Color.White,         // White text on blue surface variant
    onPrimaryContainer = bloomBlue,         // Blue text on light blue container
    onSecondaryContainer = DarkBlue,        // Dark blue text on very light container
    onTertiaryContainer = AccentOrange,     // Orange text on light orange container
)

@Composable
fun HomeTheme(darkTheme:Boolean,
              content: @Composable () -> Unit){
    val colorscheme=if(darkTheme){
        updatedDarkColorScheme
    }
    else{
        LightColorScheme
    }
    MaterialTheme(
        colorScheme = colorscheme,
        typography = Typography,
        content=content

    )

}
