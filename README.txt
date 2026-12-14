SITE ENGINEER PRO - GET YOUR APK (no coding, about 10 minutes)

A) Build in the cloud with GitHub (free)
1. Create a free account at github.com and make a new PRIVATE repository.
2. Upload everything from this folder (www, package.json, capacitor.config.json and the
   hidden .github folder). Easiest: install GitHub Desktop and drag the folder in, or use
   "Add file > Upload files" and drop the whole folder contents.
3. Open the repository > Actions tab > "Build Android APK" > Run workflow.
4. After about 5 minutes open the finished run and download "SiteEngineerPro-APK".
   Unzip it: app-debug.apk is your Android app.
5. Copy the APK to the phone, open it and allow "Install unknown apps" when asked.

B) Build on your own computer
Install Node 20, Java 17 and Android Studio, then in this folder run:
   npm install
   npx cap add android
   npx cap sync android
   npx cap open android      (Android Studio > Build > Build APK)
Add to android/app/src/main/AndroidManifest.xml, before <application>:
   <uses-permission android:name="android.permission.WRITE_EXTERNAL_STORAGE" android:maxSdkVersion="29"/>

WHERE THE DAILY FILES GO (APK)
Documents/SiteEngineerPro/<date>/ on the phone: report (txt, pdf), attendance, stock, work and payment sheets (csv, xlsx). Exports you save go to Documents/SiteEngineerPro/Exports/.
payments-expenses.csv. They update automatically while you work.

PHOTOS
Progress, worker, ID card and material photos are stored on the phone inside the app (not in Documents).
Use Backup in More > Daily report to keep a copy; the backup file includes all photos.
The Camera button asks for camera permission the first time.

NOTES
- This is a debug APK for your own use. For Google Play you need a signed release build.
- iPhone: use Safari > Share > Add to Home Screen with the hosted www/index.html, or build with
  Xcode (npx cap add ios) on a Mac.
- Windows/Mac desktop: open www/index.html in Chrome or Edge and use Install, or wrap with Electron.
