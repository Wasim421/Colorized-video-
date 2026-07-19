# AI Video Studio — Native Android (JDK + SDK) build via GitHub Actions

Ei version-e Flutter nai — pure Java + Android Gradle Plugin diye, GitHub Actions e JDK 17 + Android SDK install kore build hoy.

## Termux theke push korar steps

```bash
cd ~
rm -rf ai-video-app
cp /sdcard/Download/ai-video-app.zip ~/
unzip ai-video-app.zip
cd ai-video-app

git init
git branch -M main
git add .
git commit -m "Native Android build (JDK + SDK)"
git remote add origin https://github.com/Wasim421/Colorized-video-.git
git push -u origin main --force
```

Push korar shomoy:
- Username: `Wasim421`
- Password: GitHub Personal Access Token (repo scope soho)

## Build check

Push shesh hole GitHub repo-r **Actions** tab e giye build dekho. Shesh hole **Artifacts** section theke `app-debug-apk` download korte parba — oita e APK thakbe (unsigned debug build, direct install kora jabe).

## Porer step

Ei version-e UI-te dui-ta card ache — Upscale o Colorize — kintu actual AI processing baki, karon heavy AI model phone-e direct চালানো jay na. Video select + backend AI API (Replicate.com er Real-ESRGAN/DeOldify) call kora code porer step-e add korbo.
