# Quantum Pick — Human Actions to MVP

Everything Claude Code can't do for you. Do these in order.

---

## PHASE 1: Accounts & Config (Do First, ~1 hour)

- [ ] **Complete Google Play Console phone verification**
      Status: waiting on code. Try voice call if SMS hasn't come through in 48hrs.

- [ ] **Create AdMob account** → https://admob.google.com
      Sign in with same Google account as Play Console.
      Add new app → Android → "Quantum Pick"
      Create 3 ad units: Banner, Interstitial, Rewarded Video.
      Copy the App ID and all 3 Ad Unit IDs into docs/admob-config.md.

- [ ] **Create In-App Product in Play Console**
      Play Console → Quantum Pick → Monetize → Products → In-app products
      Product ID: quantum_pick_pro
      Price: $2.99
      Title: "Quantum Pick Pro"
      Description: "Remove all ads and unlock advanced statistical filters"
      Save to docs/billing-config.md.

- [ ] **Host privacy policy**
      Upload privacy-policy.md to GitHub Pages, ourania.world, or any public URL.
      Copy the live URL — you'll need it for both Play Console and the app's Settings screen.

- [ ] **Generate signing keystore**
      Run in terminal:
      keytool -genkey -v -keystore quantum-pick-release.jks -keyalg RSA -keysize 2048 -validity 10000 -alias quantum_pick
      Store the .jks file OUTSIDE the project repo (never commit it).
      Save alias + file location to docs/signing-config.md. Passwords go in env vars only.
      Get SHA-256: keytool -list -v -keystore quantum-pick-release.jks
      Add SHA-256 to Play Console → App signing.

---

## PHASE 2: Build (Claude Code, ~2-4 hours)

- [ ] **Paste kickoff prompt into Claude Code**
      Use quantum-pick-claude-code-prompt.txt. Let it scaffold everything.

- [ ] **Review & test on emulator or device**
      Run the app. Check: theme looks right, generator works, animations feel good, navigation flows.

- [ ] **Hand Claude Code the AdMob IDs**
      Tell it: "Wire in these AdMob IDs: [paste from admob-config.md]. Use test IDs for debug builds, real IDs for release builds."

- [ ] **Hand Claude Code the billing product ID**
      Tell it: "Wire in Google Play Billing with product ID 'quantum_pick_pro'. Pro purchase should remove ads and unlock filters 3-4."

- [ ] **Hand Claude Code the privacy policy URL**
      Tell it: "Add the privacy policy link [your URL] to the Settings screen and the About section."

- [ ] **Test ads on physical device**
      Ads don't render on emulator reliably. Test banner, interstitial, and rewarded flow on your actual phone.

- [ ] **Test Pro purchase flow**
      Use Google Play Console license testers (Settings → License testing → add your email).
      Verify: purchase completes, ads disappear, advanced filters unlock.

---

## PHASE 3: Polish & Submit (~1-2 hours)

- [ ] **Take 6 screenshots on device**
      1. Home screen (game grid)
      2. Generator screen mid-reveal
      3. Generator screen all balls revealed + stats
      4. Filter panel expanded
      5. History screen
      6. Pro upgrade / Settings
      Screenshots must be phone-sized: min 320px, max 3840px, 16:9 or 9:16.

- [ ] **Create feature graphic**
      1024x500 PNG. Dark background, floating green lottery balls, "Quantum Pick" in Orbitron.
      Option: ask Claude Code to generate an HTML version you can screenshot, or use Canva.

- [ ] **Create app icon**
      512x512 PNG for Play Store, plus adaptive icon in res/mipmap.
      Concept: atomic/quantum symbol in green (#00FFAA) on dark (#0A0A0F).
      Option: have your brother design this since he does graphic design.

- [ ] **Build signed release AAB**
      Claude Code: "Build a signed release bundle using the keystore at [path] with alias quantum_pick"
      Or run: ./gradlew bundleRelease

- [ ] **Submit to Play Console**
      Play Console → Create app → fill in:
      - App name: Quantum Pick — Smart Lottery Generator
      - Short description: Statistically-smart lottery picks for Powerball, Mega Millions & more
      - Full description: (from blueprint Section 6.2)
      - Category: Tools
      - Content rating: complete questionnaire (mention lottery/gambling reference)
      - Privacy policy URL
      - Upload AAB, screenshots, feature graphic, icon
      - Target audience: 18+
      - Ads declaration: Yes, contains ads
      - Set pricing: Free (contains in-app purchases)

- [ ] **Swap AdMob test IDs to production IDs**
      CRITICAL: Do this in the release build before final submission.
      Claude Code: "Swap all AdMob test IDs to production IDs for the release build"

- [ ] **Submit for review**
      Google review typically takes 1-3 days for new developer accounts, sometimes up to 7.

---

## POST-LAUNCH (Week 1)

- [ ] Monitor AdMob dashboard for impressions and eCPM
- [ ] Monitor Play Console for installs, ratings, and crash reports
- [ ] Respond to any reviews within 24 hours
- [ ] Plan v1.1: add more state-specific lottery games based on install geography
