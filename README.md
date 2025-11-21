# Android Portfolio App

A modern, reusable Android portfolio application template built with Jetpack Compose. Showcase your professional experience, education, highlights, and hobbies with an elegant Material Design 3 interface.

## Features

- **Splash Screen** - Animated splash screen with floating icons and profile picture
- **Navigation** - Multi-screen navigation using Jetpack Compose Navigation
- **Experience** - Detailed work history with roles, companies, and achievements
- **Education** - Academic background and qualifications
- **Highlights** - Key professional strengths and accomplishments
- **Hobbies** - Personal interests with visual representation
- **Responsive Design** - Material Design 3 with custom theming

## Tech Stack

- **Language**: Kotlin
- **UI Framework**: Jetpack Compose
- **Navigation**: Jetpack Compose Navigation
- **Minimum SDK**: 24
- **Target SDK**: 35
- **Compile SDK**: 35
- **Java Version**: 11

## Project Structure

```
app/src/main/java/com/chan/priyanshuyadav/
├── data/
│   ├── model/
│   │   ├── Education.kt
│   │   ├── Experience.kt
│   │   ├── Highlight.kt
│   │   └── Hobby.kt
│   └── DummyData.kt
├── ui/
│   ├── components/
│   │   ├── InfoCard.kt
│   │   ├── ProfileHeader.kt
│   │   └── SectionTitle.kt
│   ├── navigation/
│   │   └── NavGraph.kt
│   ├── screens/
│   │   ├── EducationScreen.kt
│   │   ├── ExperienceScreen.kt
│   │   ├── HighlightsScreen.kt
│   │   ├── HobbiesScreen.kt
│   │   └── HomeScreen.kt
│   └── theme/
│       ├── Color.kt
│       ├── Shape.kt
│       ├── Theme.kt
│       └── Type.kt
├── utils/
│   └── Extensions.kt
└── MainActivity.kt
```

## Getting Started

### Prerequisites

- Android Studio (latest version)
- JDK 11 or higher
- Android SDK 35

### Installation

1. Clone the repository:
```bash
git clone https://github.com/Chandan-Yadav24/Priyanshu-Yadav-Portfolio-App.git
cd PriyanshuYadav
```

2. Open the project in Android Studio

3. Build and run the app:
```bash
./gradlew build
./gradlew installDebug
```

## Key Screens

### Home Screen
Main landing page displaying profile information and navigation to other sections.

### Experience Screen
Shows work history with roles, companies, locations, and detailed achievements.

### Education Screen
Displays educational qualifications with institutions and graduation years.

### Highlights Screen
Professional strengths and key accomplishments.

### Hobbies Screen
Personal interests with visual representation.

## Dependencies

Key dependencies used in the project:

- `androidx.compose.ui:ui` - Compose UI framework
- `androidx.compose.material3:material3` - Material Design 3
- `androidx.navigation:navigation-compose` - Navigation support
- `androidx.lifecycle:lifecycle-runtime-ktx` - Lifecycle management
- `androidx.activity:activity-compose` - Activity Compose integration

## Customization

### Update Profile Information
Edit `app/src/main/res/values/strings.xml` to update:
- Full name
- Role
- Contact information
- Summary

### Modify Data
Update `app/src/main/java/com/chan/priyanshuyadav/data/DummyData.kt` to change:
- Experience entries
- Education details
- Highlights
- Hobbies

### Theme Customization
Modify files in `ui/theme/` to customize:
- Colors
- Typography
- Shapes

## Building for Release

```bash
./gradlew assembleRelease
```

The APK will be generated in `app/build/outputs/apk/release/`

## License

This project is open source and available under the MIT License.

## Contributing

Feel free to fork this project and customize it for your own portfolio. Pull requests are welcome!

## License

MIT License - feel free to use this template for your portfolio.
