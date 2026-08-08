# 🛒 E-Commerce Android Application

A modern **E-Commerce Android Application** developed using Kotlin and Jetpack Compose as part of the **TuteDude Android Development Assignment**.

The application provides a complete basic e-commerce workflow where users can register and log in, browse products uploaded by users, view detailed product information, upload their own products with multiple images, and maintain a local favorites list.

---

# 📌 Project Overview

The goal of this project is to build a functional Android e-commerce platform using modern Android development practices.

The application integrates:

- Firebase Authentication
- Firebase Firestore
- Cloudinary
- Room Database
- Hilt Dependency Injection
- MVVM Architecture
- Jetpack Compose
- Navigation Compose
- Coil Image Loading

Users can create accounts, authenticate themselves, browse products, view product details, upload new products and save products to their local favorites list.

---

# 🎯 Objective

The main objectives of the application are:

1. Implement Firebase Email/Password Authentication.
2. Allow users to register and log in.
3. Display products uploaded by users.
4. Display detailed product information.
5. Display uploader information.
6. Allow authenticated users to upload products.
7. Support a minimum of three product images.
8. Store product data in Firebase Firestore.
9. Store product images using Cloudinary.
10. Implement a local favorites system using Room Database.
11. Follow MVVM architecture.
12. Use Hilt for dependency injection.
13. Build the UI using Jetpack Compose.

---

# ✨ Features

## 🔐 1. Authentication

The application provides Firebase Email/Password Authentication.

### Registration

Users can create a new account using:

- Email
- Password

### Login

Existing users can log in using:

- Email
- Password

### Logout

Users can securely log out from the application.

### Authentication Flow

```text
Register
   ↓
Firebase Authentication
   ↓
Account Created
   ↓
Login
   ↓
Home Screen
🏠 2. Home Screen

The Home Screen provides access to the main application functionality.

It includes:

Application title
Logged-in user's email
View Products
Upload Product
Favorites
Logout
Home Screen Flow
Home
 ├── View Products
 ├── Upload Product
 ├── Favorites
 └── Logout
🛍️ 3. Product Listing

The Product Listing screen displays products stored in Firebase Firestore.

Each product can display:

Product image
Product title
Short description
Price

Users can tap a product to open the Product Details screen.

Product Flow
Firestore
    ↓
ProductRepository
    ↓
ProductViewModel
    ↓
ProductListScreen
📱 4. Product Details

The Product Details screen provides complete information about a selected product.

It displays:

Product name
Product images
Full description
Price
Uploader name
Uploader email
Add to Favorites button
Example
Product: iPhone 17

Description:
Apple iPhone 17 with advanced performance,
high-quality cameras and modern display.

Price:
₹79,900

Uploaded by:
User Name

Email:
user@example.com
📤 5. Upload Product

Authenticated users can upload their own products.

The upload form contains:

Product Name
Description
Price
Product Images

The application requires a minimum of 3 product images.

Upload Flow
Upload Product
      ↓
Enter Product Information
      ↓
Select 3 Images
      ↓
Image Preview
      ↓
Cloudinary
      ↓
Image URLs
      ↓
Firebase Firestore
      ↓
Product Listing
🖼️ 6. Product Image Upload

Firebase Storage was not used because the required Firebase Storage workflow requires the Blaze billing plan.

Instead, Cloudinary is used for image hosting.

Image Architecture
Android Gallery
       ↓
Selected Images
       ↓
Cloudinary Upload
       ↓
Secure Image URLs
       ↓
Firebase Firestore

The application stores the resulting image URLs with the product document.

☁️ Cloudinary Configuration

The project uses a Cloudinary upload preset for product image uploads.

Cloudinary configuration includes:

Cloud Name
Upload Preset
Unsigned Upload
Upload Preset
ecommerce_products

The upload preset is configured for unsigned image uploads.

Important

Cloudinary credentials and sensitive configuration should not be committed to a public GitHub repository.

🔥 7. Firebase Firestore

Firebase Firestore is used as the remote database for products.

Collection
products
Product Document

A product document contains fields such as:

id
title
description
price
imageUrls
uploaderId
uploaderName
uploaderEmail
Firestore Architecture
Firebase Firestore
        ↓
ProductRepository
        ↓
ProductViewModel
        ↓
Compose UI
👤 8. Uploader Information

When a product is uploaded, the application reads information from the currently authenticated Firebase user.

The following information is stored:

uploaderId
uploaderName
uploaderEmail

This allows the Product Details screen to display who uploaded the product.

❤️ 9. Favorites

Users can add products to their Favorites list.

Favorites are stored locally using Room Database.

Favorite Flow
Product Details
      ↓
Add to Favorites
      ↓
Room Database
      ↓
Favorites Screen

Users can:

Add a favorite
View favorite products
Remove a favorite

Favorites are stored locally on the device.

🗄️ Room Database

Room is used for local persistence of favorite products.

Entity
FavoriteProduct
DAO
FavoriteDao
Database
AppDatabase
Database Provider
DatabaseProvider
Room Architecture
FavoriteScreen
      ↓
FavoriteViewModel
      ↓
FavoriteDao
      ↓
Room Database
🧠 MVVM Architecture

The application follows the Model-View-ViewModel (MVVM) architecture.

Architecture
┌─────────────────────────┐
│      Jetpack Compose    │
│          UI             │
└────────────┬────────────┘
             ↓
┌─────────────────────────┐
│       ViewModel         │
│                         │
│ ProductViewModel        │
│ FavoriteViewModel       │
└────────────┬────────────┘
             ↓
┌─────────────────────────┐
│       Repository        │
│                         │
│ ProductRepository       │
└────────────┬────────────┘
             ↓
┌─────────────────────────┐
│ Firebase / Room         │
│                         │
│ Firestore               │
│ Room Database            │
└─────────────────────────┘
💉 Hilt Dependency Injection

Hilt is used for dependency injection.

Dependencies such as:

FirebaseAuth
FirebaseFirestore
ProductRepository
ViewModels

are managed using Hilt.

This improves:

Code maintainability
Testability
Dependency management
Separation of concerns
🎨 Jetpack Compose

The application UI is built completely using Jetpack Compose.

Compose is used for:

Login screen
Register screen
Home screen
Product list
Product details
Upload product
Favorites

The application follows Material 3 design principles.

🧭 Navigation

Navigation Compose is used for screen-to-screen navigation.

Routes
login
register
home
products
productDetail/{productId}
upload
favorites
Navigation Flow
Login
  ↓
Home
 ├── Products
 │     ↓
 │ Product Details
 │     ↓
 │ Favorites
 │
 ├── Upload Product
 │
 └── Favorites
🖼️ Coil

Coil is used for loading remote product images inside the Compose UI.

Cloudinary Image URL
        ↓
       Coil
        ↓
   Compose Image
🧰 Technology Stack
Technology	Purpose
Kotlin	Programming Language
Jetpack Compose	UI Development
Material 3	UI Components
Firebase Authentication	User Authentication
Firebase Firestore	Product Database
Cloudinary	Product Image Storage
Room	Local Favorites
Hilt	Dependency Injection
MVVM	Architecture
Navigation Compose	Navigation
Coil	Image Loading
Gradle	Build System
Android Studio	Development Environment
📂 Project Structure
ECommerceApp/
│
├── app/
│   │
│   ├── src/
│   │   └── main/
│   │       │
│   │       ├── java/
│   │       │   └── com/example/ecommerceapp/
│   │       │       │
│   │       │       ├── data/
│   │       │       │   ├── local/
│   │       │       │   │   ├── AppDatabase.kt
│   │       │       │   │   ├── DatabaseProvider.kt
│   │       │       │   │   ├── FavoriteDao.kt
│   │       │       │   │   └── FavoriteProduct.kt
│   │       │       │   │
│   │       │       │   ├── model/
│   │       │       │   │   └── Product.kt
│   │       │       │   │
│   │       │       │   └── repository/
│   │       │       │       └── ProductRepository.kt
│   │       │       │
│   │       │       ├── di/
│   │       │       │
│   │       │       ├── navigation/
│   │       │       │   └── AppNavigation.kt
│   │       │       │
│   │       │       ├── ui/
│   │       │       │   ├── auth/
│   │       │       │   ├── home/
│   │       │       │   ├── product/
│   │       │       │   └── favourite/
│   │       │       │
│   │       │       ├── viewmodel/
│   │       │       │   ├── ProductViewModel.kt
│   │       │       │   └── FavoriteViewModel.kt
│   │       │       │
│   │       │       └── MainActivity.kt
│   │       │
│   │       └── AndroidManifest.xml
│   │
│   └── build.gradle.kts
│
├── gradle/
├── build.gradle.kts
├── settings.gradle.kts
├── gradle.properties
├── gradlew
├── .gitignore
└── README.md
🔐 Security & GitHub

The following files are intentionally excluded from GitHub:

google-services.json
local.properties
.env
*.jks
*.keystore

This prevents sensitive project configuration from being accidentally committed.

For a fresh installation, developers must provide their own Firebase configuration.

🚀 Setup Instructions
1. Clone Repository
git clone <YOUR_GITHUB_REPOSITORY_URL>

Then:

cd ECommerceApp
2. Open in Android Studio

Open the cloned project using Android Studio.

Allow Gradle to sync and download dependencies.

3. Firebase Setup

Create/configure a Firebase project.

Enable:

Firebase Authentication
    ↓
Email/Password

Cloud Firestore
    ↓
Products Collection

Download the Firebase configuration file:

google-services.json

Place it inside:

app/google-services.json
4. Cloudinary Setup

Create a Cloudinary account.

Configure an upload preset for product images.

Example:

ecommerce_products

Configure the application using your own Cloudinary credentials.

5. Build Project

Run:

./gradlew assembleDebug

If successful:

BUILD SUCCESSFUL
📦 APK

The debug APK is generated at:

app/build/outputs/apk/debug/app-debug.apk

Build command:

./gradlew assembleDebug
📱 APK Installation

Using Android Debug Bridge:

~/Android/Sdk/platform-tools/adb install -r app/build/outputs/apk/debug/app-debug.apk

Launch the application:

~/Android/Sdk/platform-tools/adb shell am start -n com.example.ecommerceapp/.MainActivity
🧪 Testing Flow

The application was tested using the following workflow:

Authentication
Register
   ↓
Login
   ↓
Home
Product Browsing
Home
   ↓
View Products
   ↓
Select Product
   ↓
Product Details
Favorites
Product Details
   ↓
Add to Favorites
   ↓
Favorites
   ↓
Remove Favorite
Product Upload
Home
   ↓
Upload Product
   ↓
Enter Name
   ↓
Enter Description
   ↓
Enter Price
   ↓
Select 3 Images
   ↓
Preview Images
   ↓
Upload
   ↓
Product Added
Multi-user Testing

The application supports multiple authenticated users.

Products uploaded by users are stored centrally in Firestore, allowing other authenticated users to view them.


🎥 Demonstration

A screen recording was created demonstrating the main application workflow.

The demonstration includes:

Registration
Login
Home Screen
Product Listing
Product Details
Uploader Information
Add to Favorites
Favorites List
Remove Favorite
Upload Product
Selecting three images
Image previews
Product upload
Newly uploaded product
Logout

💻 Author

Satyam Kumar Singh

Android E-Commerce Application
📄 License

This project was developed for educational and assignment purposes.
