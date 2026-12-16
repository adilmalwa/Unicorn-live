UNICORN LIVE - ANDROID PROJECT
==============================

Yeh Android Studio / GitHub Actions ke liye starter app project hai.
Package: com.unicornlive.app
Minimum Android: 8.0 (API 26)
Compile/Target SDK: 35

ABHI APP MEIN:
- Discover / home screen
- Sample live-room listing
- Room preview (demo only; real stream nahin)
- Following, Inbox aur Profile placeholders
- Coins display placeholder
- Bottom navigation

ABHI PRODUCTION FEATURES NAHIN HAIN:
- Phone/email registration, login aur OTP verification
- Real-time live video/audio streaming
- Real chat moderation and reporting
- Secure server/database and admin dashboard
- Coin purchase, payment gateway and transaction ledger
- Creator earnings and verified withdrawals
- Push notifications, privacy policy and production security review

APK BUILD - COMPUTER PAR ANDROID STUDIO:
1. ZIP extract karein.
2. Android Studio mein UnicornLive_Android_Project folder open karein.
3. Gradle sync complete hone dein.
4. Build > Build Bundle(s) / APK(s) > Build APK(s) select karein.
5. APK yahan milegi: app/build/outputs/apk/debug/app-debug.apk

APK BUILD - GITHUB ACTIONS:
1. GitHub par sign in karein aur New repository banayein.
2. Is folder ke andar ka tamam project content repository mein upload karein.
3. Repository ke Actions tab mein Build Unicorn Live APK workflow kholein.
4. Run workflow dabayein.
5. Build successful hone ke baad workflow run ke Artifacts section se
   UnicornLive-debug-apk download karein. ZIP artifact ke andar app-debug.apk hogi.

IMPORTANT:
Yeh workflow debug/test APK banata hai, Play Store release ya signed production APK nahin.
Is ZIP mein APK pehle se shamil nahin. GitHub Actions ya Android Studio par build
chalne ke baad APK generate hogi. Real streaming, payments aur withdrawals ke liye
backend, provider setup, security, compliance aur testing alag se zaroori hain.
