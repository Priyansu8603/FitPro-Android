# 📱 FitPro - End-Customer Android App

**Version:** 1.0.0  
**Platform:** Android (Kotlin + Jetpack Compose)  
**Architecture:** MVVM + Clean Architecture  
**Status:** ✅ Production Ready

---

## 📋 Overview

FitPro is a modern Android application for the end-customer interface of a multi-tenant SaaS pharmacy platform. The app enables customers to discover medicines, upload prescriptions, place orders, and track deliveries in real-time.

### Key Features

- 🔐 **Secure Authentication** - Email/Password & Mobile/OTP login
- 🔍 **Smart Product Search** - Fuzzy search across global medicine catalog
- 💊 **Prescription Management** - Upload and track prescription approvals
- 🛒 **Shopping Cart** - Add/remove items with prescription validation
- 📦 **Order Tracking** - Real-time order status updates with event timeline
- 🚚 **Delivery Options** - Home delivery or pharmacy pickup
- 🔴 **Schedule X Handling** - Automatic pickup enforcement for controlled substances
- 🔔 **Push Notifications** - Order updates and prescription status alerts
- 👤 **Profile Management** - Manage addresses, verify email/mobile

---

## 🏗️ Architecture

### Tech Stack

| Layer | Technology |
|-------|------------|
| **UI** | Jetpack Compose + Material 3 |
| **Architecture** | MVVM + Repository Pattern |
| **Dependency Injection** | Hilt |
| **Networking** | Retrofit + OkHttp |
| **Async** | Kotlin Coroutines + Flow |
| **State Management** | StateFlow |
| **Image Loading** | Coil |
| **JSON Parsing** | Gson |
| **Testing** | JUnit, MockK, Turbine, Truth |

### Project Structure

app/
├── src/
│   ├── main/
│   │   ├── java/com/example/fitpro/
│   │   │   ├── data/
│   │   │   │   ├── models/          # Data models (DTOs)
│   │   │   │   ├── network/         # API services & interceptors
│   │   │   │   └── repository/      # Repository implementations
│   │   │   ├── di/                  # Hilt dependency injection modules
│   │   │   ├── ui/                  # Compose screens
│   │   │   │   ├── auth/           # Login, Signup, OTP
│   │   │   │   ├── home/           # Home screen
│   │   │   │   ├── catalog/        # Product search & detail
│   │   │   │   ├── cart/           # Cart management
│   │   │   │   ├── checkout/       # Checkout flow
│   │   │   │   ├── orders/         # Order history & tracking
│   │   │   │   ├── profile/        # User profile
│   │   │   │   └── notifications/  # Notifications
│   │   │   ├── viewmodel/          # ViewModels for each module
│   │   │   ├── navigation/         # Navigation graph
│   │   │   ├── utils/              # Utilities & helpers
│   │   │   └── MainActivity.kt     # Main entry point
│   │   ├── res/                    # Resources (layouts, strings, etc.)
│   │   └── assets/
│   │       └── mock/               # Mock JSON data for development
│   └── test/                       # Unit tests
│       └── androidTest/            # Instrumented tests
└── build.gradle.kts                # Module build configuration
