# MAYMUN AI — Android starter project (Improved)

এটি Premium Black + Gold ডিজাইনের Android Studio প্রজেক্ট।

## নতুন যা যোগ হলো
- সঠিক Material 3 Scaffold, TopAppBar এবং আইকনসহ Bottom Navigation
- পেজ পরিবর্তনে smooth fade অ্যানিমেশন
- Home স্ক্রিনে proper Grid লেআউট (LazyVerticalGrid)
- AI Assistant আর My Personal AI — প্রতিটির আলাদা চ্যাট হিস্ট্রি, এক স্ক্রিন থেকে অন্য স্ক্রিনে গেলেও মুছে যায় না
- চ্যাট বাবল স্টাইল (তোমার মেসেজ ডানে সোনালি, AI-এর উত্তর বামে), "MAYMUN AI is typing…" ইফেক্ট, এবং নতুন মেসেজ এলে অটো-স্ক্রল
- Settings স্ক্রিনে ভাষা পরিবর্তনের Switch (UI পর্যায়ে কাজ করে, এখনো পুরো অ্যাপ অনুবাদ করে না)
- প্রতিটি সাব-স্ক্রিনে Back বাটন (TopAppBar-এ)

## চালানোর নিয়ম
1. Android Studio ইনস্টল করো।
2. ZIP ফাইলটি Extract করো।
3. Android Studio থেকে `MAYMUN_AI_Android` ফোল্ডার Open করো।
4. Gradle Sync শেষ হলে Emulator বা Android ফোনে Run চাপো।

## গুরুত্বপূর্ণ সীমাবদ্ধতা
এটি একটি starter/demo app, সম্পূর্ণ production app নয়। AI-এর বাস্তব উত্তর, image generation, voice, বন্ধুদের live chat, login এবং cloud profile চালু করতে আলাদা backend/API এবং নিরাপদ authentication দরকার। API key কখনো Android app-এর ভিতরে সরাসরি রেখো না; backend-এ রাখবে।

Free Fire অংশটি কেবল গাইড/টুল UI—গেমের সঙ্গে অনুমোদনহীন সংযোগ, cheat বা game modification করে না।

## পরবর্তী উন্নয়ন
- Secure backend + AI provider integration (তাহলে চ্যাট আসল উত্তর দেবে)
- Firebase/Supabase authentication and messaging
- Android speech recognition / text-to-speech (Voice Assistant স্ক্রিনের জন্য)
- Image generation API (AI Image স্ক্রিনের জন্য)
- সম্পূর্ণ বাংলা/ইংরেজি ভাষা সুইচ পুরো অ্যাপ জুড়ে
- Privacy policy, moderation and release signing

## কম্পিউটার ছাড়া, শুধু মোবাইল দিয়ে APK বানানো (GitHub Actions)
এই প্রজেক্টে `.github/workflows/build-apk.yml` যোগ করা আছে, যেটা GitHub-এর নিজস্ব ক্লাউড সার্ভারে অ্যাপ বিল্ড করে দেয় — তোমার ফোনে Android Studio লাগবে না।

1. GitHub-এ ফ্রি অ্যাকাউন্ট বানাও (github.com, ফোনের ব্রাউজার থেকেই করা যায়)
2. "New repository" দিয়ে একটা নতুন repo বানাও (Public রাখলেই সহজ)
3. "Add file" → "Upload files" থেকে এই পুরো প্রজেক্ট ফোল্ডারের সব ফাইল আপলোড করো (zip এক্সট্রাক্ট করে সব ফাইল সিলেক্ট করে দিতে হবে)
4. Commit করলেই উপরে "Actions" ট্যাবে বিল্ড শুরু হয়ে যাবে (২-৪ মিনিট লাগে)
5. বিল্ড শেষ হলে সেই Actions রান-এর ভেতর "MAYMUN-AI-debug-apk" নামে একটা zip ডাউনলোড করতে পারবে — তার ভেতরেই app-debug.apk
6. ফোনে APK ইনস্টল করার আগে Settings → Apps → "Install unknown apps" চালু করতে হবে সেই ব্রাউজার/ফাইল ম্যানেজারের জন্য
