# DisasterModeOn2 - SACHET-Inspired Disaster Alert System

DisasterModeOn2 is an Android-based disaster management and early-warning ecosystem inspired by the Government of India's SACHET platform. It leverages geo-intelligence to deliver authorized disaster warnings, weather reports, and preparedness resources to citizens in real-time.

## 🛡️ Core Features

*   **🚨 Real-Time Disaster Alerts:** Receives authorized warnings with severity, impact, and actionable instructions.
*   **📍 Geo-Targeted Intelligence:** Delivers alerts relevant to the user's specific geographical location (District/State).
*   **🗺️ Affected Area Visualization:** Integrated Google Maps view showing the disaster "Danger Zone" to help users identify their proximity to the hazard.
*   **🌦️ Weather Reports (IMD Source):** Real-time weather monitoring and 7-day forecasts.
*   **🔊 Multilingual & Accessibility:** Supports Indian languages (Hindi implementation) with an **Alert Read-Out** facility for better accessibility.
*   **📖 Disaster Preparedness (Dos & Don'ts):** Survival guidance for multiple hazards (Earthquake, Flood, Cyclone, Heatwave, etc.).
*   **☎️ Emergency SOS:** One-tap emergency broadcast that sends GPS coordinates and a Google Maps link to saved contacts via SMS.
*   **🛰️ Satellite Ready:** Status indicators for NavIC/GAGAN satellite receiver connectivity for communication in remote areas.

## 🛠️ Technology Stack

*   **Language:** Java
*   **Architecture:** MVC
*   **APIs & SDKs:**
    *   Google Maps SDK (Mapping & Visualization)
    *   Google ML Kit (Multilingual Translation)
    *   WorkManager (Background Disaster Monitoring)
    *   Android Geocoder (Geo-intelligence)
    *   Text-to-Speech (Accessibility)

## 📸 Screenshots
*(Add your app screenshots here)*

## 🚀 Getting Started

1.  Clone this repository.
2.  Open in Android Studio.
3.  Add your `GOOGLE_MAPS_API_KEY` in `AndroidManifest.xml`.
4.  Sync Gradle and Run.

## 🏛️ Acknowledgments
This project is inspired by the **National Disaster Management Authority (NDMA)** and **C-DOT's SACHET** portal.

---
**Disclaimer:** This is a developer version for educational and safety awareness purposes.
