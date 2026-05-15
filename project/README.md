# Pregnancy Monitor - IoT Android Application

A comprehensive Android application for monitoring pregnancy health through IoT integration. This app connects to a pregnancy monitoring belt via Bluetooth to track and display real-time health data for both mother and baby.

## Features

### 🏠 Dashboard
- Real-time baby heartbeat monitoring with animated visualization
- Live heart rate waveform display
- Blood pressure tracking (SYS/DIA)
- Kick count and movement activity monitoring
- Interactive charts and graphs
- Health statistics overview

### 📅 Calendar View
- Daily health logs and history
- Weekly activity summaries
- Date-specific health data viewing
- Historical trend analysis

### 📊 Reports & Analytics
- Weekly health trend analysis
- Daily activity charts
- Health score calculation
- Statistical summaries
- Progress tracking

### ⚙️ Settings & Configuration
- User profile management
- Alert threshold customization
- Bluetooth device connection
- Notification preferences
- Data export functionality

### 🔔 Smart Notifications
- Real-time health alerts
- Abnormal reading notifications
- Daily health summaries
- Connection status alerts

## Technical Specifications

### Architecture
- **Language**: Java
- **Framework**: Android SDK (API 24+)
- **Database**: SQLite with Room persistence library
- **Charts**: MPAndroidChart library
- **IoT Integration**: Bluetooth Low Energy (BLE)
- **Design**: Material Design with dark theme

### Key Components

#### Data Models
- `HealthData`: Stores sensor readings and health metrics
- `UserProfile`: Manages user information and medical history

#### Services
- `BluetoothService`: Handles IoT device communication
- `NotificationService`: Manages alerts and notifications

#### Database
- SQLite database with Room ORM
- Automatic data backup and sync
- Efficient data querying and storage

#### UI Components
- Custom heartbeat animation view
- Real-time chart updates
- Responsive material design
- Dark theme optimization

## IoT Integration

### Supported Data Types
- Baby's heart rate (BPM)
- Mother's heart rate (BPM)
- Blood pressure (Systolic/Diastolic)
- Kick count and movement activity
- Activity percentage and trends

### Bluetooth Communication
- Automatic device discovery
- Secure BLE connection
- Real-time data streaming
- Connection status monitoring
- Automatic reconnection

### Data Simulation
- Built-in simulation mode for testing
- Realistic health data generation
- Configurable simulation parameters

## Health Monitoring Features

### Alert System
- Configurable threshold alerts
- Heart rate anomaly detection
- Blood pressure monitoring
- Low activity warnings
- Connection loss alerts

### Data Analysis
- Real-time trend analysis
- Weekly health scoring
- Activity pattern recognition
- Historical data comparison

## Installation & Setup

### Prerequisites
- Android Studio Arctic Fox or later
- Android SDK API 24 (Android 7.0) or higher
- Bluetooth-enabled Android device
- IoT pregnancy monitoring belt (optional - app includes simulation)

### Build Instructions
1. Clone the repository
2. Open in Android Studio
3. Sync Gradle dependencies
4. Build and run on device or emulator

### Dependencies
```gradle
// Core Android libraries
implementation 'androidx.appcompat:appcompat:1.6.1'
implementation 'com.google.android.material:material:1.10.0'
implementation 'androidx.constraintlayout:constraintlayout:2.1.4'

// Room database
implementation 'androidx.room:room-runtime:2.6.0'
annotationProcessor 'androidx.room:room-compiler:2.6.0'

// Charts and visualization
implementation 'com.github.PhilJay:MPAndroidChart:v3.1.0'

// Bluetooth Low Energy
implementation 'no.nordicsemi.android:ble:2.6.1'

// Firebase (optional)
implementation 'com.google.firebase:firebase-database:20.3.0'
implementation 'com.google.firebase:firebase-auth:22.3.0'
```

## Usage

### First Time Setup
1. Launch the app and complete profile setup
2. Enter personal information (name, age, pregnancy week)
3. Configure alert thresholds in settings
4. Connect IoT monitoring device (or use simulation mode)

### Daily Monitoring
1. Wear the IoT monitoring belt
2. Open the app to view real-time data
3. Monitor health metrics on the dashboard
4. Review daily logs in calendar view
5. Check weekly reports for trends

### Alert Management
- Customize alert thresholds in settings
- Enable/disable notification types
- Set quiet hours for alerts
- Export health data for medical consultations

## Security & Privacy

### Data Protection
- Local SQLite database encryption
- Secure Bluetooth communication
- No unauthorized data transmission
- User-controlled data export

### Medical Compliance
- Designed for monitoring, not diagnosis
- Encourages professional medical consultation
- Clear data presentation for healthcare providers

## Future Enhancements

### Planned Features
- Cloud data synchronization
- Multi-user support (family sharing)
- Integration with healthcare providers
- Advanced AI-powered health insights
- Wearable device compatibility

### Technical Improvements
- Enhanced battery optimization
- Improved chart performance
- Additional data visualization options
- Extended IoT device support

## Support & Documentation

### Troubleshooting
- Bluetooth connection issues
- Data synchronization problems
- Alert configuration help
- Performance optimization tips

### Medical Disclaimer
This application is designed for monitoring purposes only and should not replace professional medical advice. Always consult with healthcare providers for medical decisions and emergency situations.

## License

This project is licensed under the MIT License - see the LICENSE file for details.

## Contributing

Contributions are welcome! Please read the contributing guidelines and submit pull requests for any improvements.

---

**Note**: This application requires proper IoT hardware for full functionality. The built-in simulation mode allows for testing and demonstration without physical devices.