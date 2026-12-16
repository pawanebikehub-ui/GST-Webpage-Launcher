# GST Search Webpage Launcher

A minimal Android WebView launcher that opens:
https://services.gst.gov.in/services/searchtp

## Build the APK without Android Studio

1. Create a new empty GitHub repository.
2. Upload the contents of this folder to the repository (keep the `.github` folder).
3. Open the repository's **Actions** tab.
4. Select **Build GST Launcher APK** and press **Run workflow**.
5. When it finishes, open the workflow run and download the artifact named
   **GST-Search-Launcher-APK**. It contains `app-debug.apk`.
6. Install the APK on your Android phone. If prompted, allow installation from that source.

The app needs internet access. It keeps GST pages inside the app and supports the Android
Back button for page navigation. GST portal login, CAPTCHA, or other security checks remain
controlled by the official GST website.
