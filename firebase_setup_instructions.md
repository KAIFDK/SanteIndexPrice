# Firebase Setup Instructions

To get real-time price updates from Firebase, follow these instructions to link your Firebase project to this app.

## 1. Create a Firebase Project
1. Go to the [Firebase Console](https://console.firebase.google.com/).
2. Click **Add project** and name it (e.g., "Sante-Price Index").
3. Disable Google Analytics for this test project (optional) and click **Create project**.

## 2. Register Your App
1. In the center of the Firebase project overview page, click the **Android** icon.
2. Enter the app's package name: `com.example.santepriceindex`.
3. Click **Register app**.

## 3. Download google-services.json
1. Click **Download google-services.json**.
2. Move the downloaded `google-services.json` file into the `app/` directory of this Android project (`c:\Users\Moham\OneDrive\Documents\zayaans project\SantePriceIndex\app\`).
3. Click **Next**, and skip the SDK setup steps (they are already included in the `build.gradle.kts` files).
4. Click **Continue to console**.

## 4. Setup Realtime Database
1. In the left navigation pane of the Firebase console, click on **Build** > **Realtime Database**.
2. Click **Create Database**.
3. Choose a location and click **Next**.
4. Start in **Test mode** (allows read/write without authentication for now) and click **Enable**.

## 5. Add Mock Data to Firebase
1. Once the database is created, hover over the root node and click the `+` icon to add a new child.
2. Name the key `commodities`.
3. Inside `commodities`, add nodes for each item:
   - `1` 
     - `id`: "1"
     - `name`: "Onion"
     - `mandiPrice`: 25.0
     - `trend`: "UP"
   - `2`
     - `id`: "2"
     - `name`: "Tomato"
     - `mandiPrice`: 40.0
     - `trend`: "DOWN"
4. You can update these prices in real-time, and the app will automatically fetch the new prices if it is running.

## Note
If you do not configure Firebase, the app will fall back to using static mock data provided in `PriceRepository.kt`.
