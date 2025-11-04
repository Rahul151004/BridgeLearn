# BridgeLearn: AI-Powered Educational Android App

## Overview
BridgeLearn is an intelligent educational Android application designed for 7th-grade students, featuring an advanced AI-powered learning system. The app combines traditional educational content with modern artificial intelligence to provide personalized learning experiences across Physics, Chemistry, Biology, and Computer Science.

## 🚀 Key Features

### 🤖 AI-Powered Learning System
- **Personalized Recommendations**: AI analyzes performance and suggests tailored content
- **Intelligent Chat Assistant**: Real-time help with Hugging Face API integration
- **Learning Analytics**: Detailed insights into study patterns and progress
- **Topic Mastery Tracking**: Performance-based progress visualization
- **Smart Recommendations**: Content suggestions based on individual learning needs

### 📚 Educational Content
- **Physics**: Forces, energy, electricity, optics, heat, pressure, simple machines
- **Chemistry**: Atomic structure, chemical bonding, acids/bases, organic chemistry
- **Biology**: Cell biology, human body systems, genetics, ecology
- **Computer Science**: Programming basics, algorithms, data structures, binary systems

### 🎯 Core Functionality
- 🏠 **AI-Enhanced Home Dashboard**: Personalized subject recommendations and AI prompt interface
- 📊 **AI Dashboard**: Learning analytics, performance insights, and topic mastery visualization
- 💬 **AI Chat Interface**: Interactive AI assistant for real-time learning support
- 📚 **Interactive Learning**: Simulations, readings, and hands-on educational content
- ✍️ **Adaptive Quiz System**: Performance tracking with AI-powered recommendations
- 👥 **Community Features**: Discussion forums and collaborative learning
- 👤 **Smart Profile Management**: AI-driven progress tracking and personalized insights

### 🛠️ Technical Stack
- **Language**: Kotlin
- **UI Framework**: Jetpack Compose (Modern Android UI)
- **Architecture**: MVVM (Model-View-ViewModel)
- **AI Integration**: Hugging Face OpenAI-compatible API
- **State Management**: Kotlin StateFlow for reactive programming
- **Data Storage**: SharedPreferences with intelligent caching
- **Navigation**: Compose Navigation with deep linking
- **Design System**: Material Design 3 with dark mode support

## Screenshots
| Home | Interactive Learning | Profile & Achievements |
|:----------:|:----------------:|:-----------------:|
| <img src="screenshots/home.png" width="250"/> | <img src="screenshots/learn.png" width="250"/> | <img src="screenshots/profile.png" width="250"/> |
| *Main dashboard with subjects and AI prompt* | *Subject-wise learning materials* | *User profile with learning stats and achievements* |

| Quiz Section | Study Groups | Discussion Forums |
|:----------:|:----------------:|:-----------------:|
| <img src="screenshots/quiz.png" width="250"/> | <img src="screenshots/studygroups.png" width="250"/> | <img src="screenshots/community.png" width="250"/> |
| *Intuitive Quiz Section for Practice and Revision* | *Study Groups According to Subjects* | *Discussion Forums for Doubts* |

## 🚀 Getting Started

### Prerequisites
- **Android Studio**: Hedgehog | 2023.1.1 or later
- **Kotlin**: 1.9.0+
- **Minimum SDK**: 24 (Android 7.0)
- **Target SDK**: 34 (Android 14)
- **JDK**: 17 or later

### 🔧 Setup & Installation
1. **Clone the repository**:
```bash
git clone https://github.com/YOUR-USERNAME/BridgeLearn_App.git
cd BridgeLearn_App
```

2. **Open in Android Studio**:
   - Launch Android Studio
   - Select "Open an existing project"
   - Navigate to the cloned directory

3. **Configure API Keys** (Optional but Recommended):
   - Copy `api_keys.properties.template` to `api_keys.properties`
   - Get a free API key from [Hugging Face](https://huggingface.co/settings/tokens)
   - Replace `your_hugging_face_api_key_here` in `api_keys.properties` with your actual key
   - The `api_keys.properties` file is automatically excluded from version control
   - The app works with intelligent local responses even without an API key

4. **Build and Run**:
   - Sync Gradle files
   - Run on emulator (API 24+) or physical device
   - The app will work immediately with smart local AI responses

### 🧪 Testing the AI Features
1. **Home Screen**: Try the AI prompt card with questions like "What is photosynthesis?"
2. **AI Dashboard**: Navigate to see personalized recommendations (take a few quizzes first)
3. **Chat Interface**: Access full AI chat from the home screen
4. **Take Quizzes**: Complete quizzes to see AI analytics in action

## 🤝 Contributing

### 🎯 Priority Areas for Contribution

1. **AI System Enhancements**
   - Advanced learning analytics algorithms
   - Enhanced AI response processing
   - Multi-modal AI integration (voice, image)
   - Offline AI model implementation

2. **Educational Content**
   - Interactive simulations and labs
   - Advanced quiz question generation
   - Multimedia learning resources
   - Adaptive difficulty algorithms

3. **User Experience**
   - Accessibility improvements
   - Performance optimizations
   - UI/UX enhancements
   - Cross-platform compatibility

4. **Community Features**
   - Real-time collaboration tools
   - Peer learning systems
   - Teacher dashboard integration
   - Parent progress reports

### 📋 Contribution Guidelines
1. **Fork & Branch**: Create a feature branch from `main`
2. **Code Style**: Follow Kotlin coding conventions and Jetpack Compose best practices
3. **Architecture**: Maintain MVVM pattern and repository structure
4. **AI Integration**: Ensure fallback mechanisms for AI features
5. **Testing**: Include unit tests for new functionality
6. **Documentation**: Update relevant documentation files

### 🔄 Pull Request Process
1. Ensure all tests pass and code compiles
2. Update documentation if needed
3. Follow conventional commit message format
4. Submit PR with detailed description of changes
5. Address review feedback promptly

## 📁 Project Structure
```
app/src/main/java/rbhat/bridgelearn/io/
├── ai/                          # AI System Components
│   ├── engine/                  # AI Processing Logic
│   ├── models/                  # AI Data Models
│   ├── network/                 # External API Communication
│   ├── repository/              # AI Data Management
│   └── viewmodel/               # AI State Management
├── data/                        # Data Layer
│   ├── models/                  # Core Data Models
│   ├── repository/              # Data Access Layer
│   └── state/                   # Application State
├── domain/                      # Business Logic Layer
│   └── viewmodels/              # Screen State Management
├── navigation/                  # App Navigation
├── theme/                       # UI Theming
└── ui/                          # User Interface Layer
    ├── components/              # Reusable UI Components
    ├── readings/                # Educational Content Screens
    ├── screens/                 # Main App Screens
    └── simulations/             # Interactive Learning
```

## 📊 AI System Architecture

### 🧠 Core AI Components
- **AIRepository**: Central hub for AI operations and data management
- **AINetworkService**: Handles external API communication with fallback systems
- **RecommendationEngine**: Generates personalized learning suggestions
- **ChatEngine**: Processes conversational AI interactions
- **Analytics Engine**: Tracks and analyzes learning patterns

### 🔄 Data Flow
1. **User Interaction** → Quiz completion, chat messages, content engagement
2. **Data Processing** → Performance analysis, pattern recognition
3. **AI Analysis** → Recommendation generation, insight creation
4. **Personalization** → Tailored content suggestions, adaptive difficulty
5. **UI Updates** → Real-time dashboard updates, progress visualization

## 🚀 Future Roadmap

### 🎯 Short-term Goals
- [ ] Enhanced AI model integration
- [ ] Offline AI capabilities
- [ ] Voice interaction support
- [ ] Advanced analytics dashboard

### 🌟 Long-term Vision
- [ ] Multi-platform support (iOS, Web)
- [ ] Teacher and parent dashboards
- [ ] Real-time collaborative learning
- [ ] Advanced content authoring tools
- [ ] Integration with school management systems

## 📚 Documentation

For detailed technical documentation, see:
- **[Complete Technical Documentation](BRIDGELEARN_AI_SYSTEM_DOCUMENTATION.md)** - In-depth system architecture and implementation details
- **[AI System Report](CHATGPT_REPORT_INPUT.md)** - Structured technical report for academic presentation

## 🛡️ Privacy & Security

- **Local Data Storage**: User data stored locally using SharedPreferences
- **API Security**: Secure HTTPS communication with external AI services
- **Privacy-First Design**: Minimal data collection with user control
- **No Personal Data**: AI interactions don't include personal information
- **API Key Protection**: API keys stored in excluded properties file, never committed to version control
- **Secure Configuration**: Build-time API key injection prevents hardcoded secrets

## 📱 System Requirements

- **Android Version**: 7.0 (API level 24) or higher
- **RAM**: 2GB minimum, 4GB recommended
- **Storage**: 100MB for app installation
- **Network**: Internet connection for AI features (optional - works offline)

## 🏆 Key Achievements

- **Modern Architecture**: MVVM pattern with Jetpack Compose
- **AI Integration**: Real-world machine learning API implementation
- **Educational Focus**: Subject-specific content for 7th-grade curriculum
- **Performance Analytics**: Sophisticated user progress tracking
- **Accessibility**: Material Design 3 with accessibility features


