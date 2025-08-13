# Lekha Jokha Pro

A comprehensive business management Android application built with Kotlin and Jetpack Compose for managing customers, transactions, inventory, and GST billing.

## Features

### ✅ Completed
- **Modern UI Design**: Built with Jetpack Compose and Material 3
- **Database Architecture**: Room database with proper entities and DAOs
- **Navigation**: Bottom navigation with 6 main sections
- **Dependency Injection**: Hilt setup for clean architecture
- **Basic Dashboard**: Overview cards and recent activities

### 🚧 In Development
- **Customer Management**: Add/View/Edit/Delete customers
- **Contact Integration**: Import customers from device contacts
- **Transaction Management**: Track credits and debits
- **Inventory Management**: Barcode scanning and manual entry
- **GST Billing System**: Create professional invoices
- **SMS Integration**: Auto-read transaction messages
- **Reporting**: GST reports and PDF export

## Technology Stack

- **Language**: Kotlin
- **UI Framework**: Jetpack Compose
- **Architecture**: MVVM with Repository pattern
- **Database**: Room (SQLite)
- **Dependency Injection**: Hilt
- **Navigation**: Navigation Compose
- **Barcode Scanning**: ML Kit
- **PDF Generation**: iText7
- **Camera**: CameraX

## Project Structure

```
app/
├── src/main/java/com/lekha/jokhapro/
│   ├── data/
│   │   ├── entity/          # Room entities
│   │   ├── dao/             # Data Access Objects
│   │   ├── database/        # Database and converters
│   │   └── repository/      # Repository layer
│   ├── di/                  # Dependency injection modules
│   ├── ui/
│   │   ├── screens/         # Compose screens
│   │   ├── components/      # Reusable UI components
│   │   ├── theme/           # App theme and colors
│   │   ├── navigation/      # Navigation setup
│   │   └── viewmodel/       # ViewModels
│   ├── MainActivity.kt
│   └── LekhaJokhaProApplication.kt
└── src/main/res/            # Resources (layouts, strings, etc.)
```

## Database Schema

### Entities
- **Customer**: Customer information with balance tracking
- **Transaction**: Credit/Debit transactions with SMS integration
- **InventoryItem**: Product catalog with barcode support
- **Bill**: GST invoices with multiple line items
- **BillItem**: Individual items in bills

### Key Features of Database
- Foreign key relationships
- Automatic timestamps
- Balance calculation
- GST rate management
- Transaction type tracking

## Permissions Required

- `READ_CONTACTS`: Import customers from contacts
- `CAMERA`: Barcode scanning
- `READ_SMS` / `RECEIVE_SMS`: Auto-read transaction messages
- `WRITE_EXTERNAL_STORAGE`: PDF export
- `INTERNET`: Future cloud sync features

## Installation

1. Clone the repository
2. Open in Android Studio
3. Build and run on device/emulator

## Building APK

```bash
./gradlew assembleDebug
```

The APK will be generated in `app/build/outputs/apk/debug/`

## Future Enhancements

- Cloud backup and sync
- Multi-business support
- Advanced analytics
- WhatsApp integration
- Tax filing integration
- Multi-language support

## Contributing

1. Fork the repository
2. Create feature branch
3. Make changes
4. Test thoroughly
5. Submit pull request

## License

This project is proprietary software for business use.

## Contact

For support or feature requests, please contact the development team.