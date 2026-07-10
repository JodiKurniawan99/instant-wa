# Project Plan

Create a modern Android WhatsApp direct app named InstantWA. 
The app allows users to send WhatsApp messages to numbers without saving them to contacts.
Key features:
- Home screen with a number input field.
- 'Message on WhatsApp' button.
- 'Scan Number' button that opens a camera view.
- Use Google's ML Kit (Text Recognition) and CameraX to detect numbers from the camera feed and populate the input field.
- Material 3 design with vibrant, energetic colors.
- Header featuring tranquil nature scenes.
- Edge-to-edge display.
- Adaptive app icon.

## Project Brief

# Project Brief: InstantWA

InstantWA is a modern, utility-focused Android application designed to streamline WhatsApp communication by allowing users to message numbers without saving them to their contact list. It leverages OCR technology for quick number entry and adheres to the latest Android design standards for a premium user experience.

## Features

- **Direct Messaging:** Input a phone number manually to launch a WhatsApp chat immediately, bypassing the need to save contacts.
- **Smart Number Scanner:** Integrated camera view using CameraX and ML Kit to automatically detect and extract phone numbers from physical surfaces like business cards or signs.
- **Adaptive Immersive UI:** A full edge-to-edge Material 3 interface with vibrant energetic colors and tranquil nature-themed headers.
- **Dynamic Layouts:** Optimized for various screen sizes (phones, foldables, tablets) using modern adaptive components.

## High-Level Technical Stack

- **Language:** Kotlin
- **UI Framework:** Jetpack Compose with Material 3
- **Navigation:** Jetpack Navigation 3 (State-driven)
- **Adaptive Strategy:** Compose Material Adaptive Library
- **Camera & OCR:** CameraX and Google ML Kit Text Recognition
- **Concurrency:** Kotlin Coroutines & Flow
- **Architecture:** MVVM (Model-View-ViewModel) with modern state management

## Implementation Steps
**Total Duration:** 1h 17m 37s

### Task_1_Setup_Theme_And_Navigation: Configure Material 3 theme with vibrant colors, implement edge-to-edge display, and set up the Navigation 3 architecture.
- **Status:** COMPLETED
- **Updates:** Configured Material 3 theme with WhatsApp green colors, enabled edge-to-edge display, and set up Navigation 3 with a Home screen. Created an adaptive app icon and basic Home screen layout.
- **Acceptance Criteria:**
  - Material 3 theme with vibrant colors is set up
  - Edge-to-edge display is enabled
  - Navigation 3 framework is initialized with a Home screen destination
- **Duration:** 1h 4m 37s

### Task_2_Home_Screen_And_WhatsApp_Logic: Build the Home screen UI including the nature-themed header, number input field, and 'Message on WhatsApp' button. Implement the intent logic to open WhatsApp.
- **Status:** COMPLETED
- **Updates:** Refined Home screen UI with a nature-themed header and validated number input. Implemented WhatsApp intent logic to open chats. Added navigation to the scanner screen.
- **Acceptance Criteria:**
  - Home screen UI matches project description
  - Number input field accepts and validates phone numbers
  - 'Message on WhatsApp' button opens WhatsApp with the provided number
  - Nature-themed header is visible
- **Duration:** 1m 43s

### Task_3_Camera_Scanner_MLKit: Implement the 'Scan Number' feature using CameraX and Google ML Kit. Create a scanner screen that detects phone numbers from the camera feed and populates the input field.
- **Status:** COMPLETED
- **Updates:** Implemented Scanner screen with CameraX and ML Kit. Added camera permissions and dependencies. Integrated text recognition to detect and extract phone numbers. Added a mechanism to return the scanned number to the Home screen.
- **Acceptance Criteria:**
  - Scanner screen opens the camera successfully
  - ML Kit Text Recognition identifies phone numbers in the camera feed
  - Detected numbers are automatically populated into the Home screen input field
- **Duration:** 7m 50s

### Task_4_Final_Polish_And_Icon: Create an adaptive app icon, refine UI components for Material 3 fidelity, and perform a final stability check.
- **Status:** COMPLETED
- **Updates:** Completed final polish, externalized strings, verified Material 3 fidelity, and finalized the adaptive app icon. Conducted stability checks and confirmed edge-to-edge implementation.
- **Acceptance Criteria:**
  - Adaptive app icon is implemented and matches app function
  - UI colors and transitions are vibrant and energetic
  - Final build passes, no crashes, and all features work as expected
- **Duration:** 3m 27s

