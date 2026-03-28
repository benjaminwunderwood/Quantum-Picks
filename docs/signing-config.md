# Signing Configuration

## Keystore Setup

The release signing keystore should be stored **outside** the project directory to avoid accidental commits.

### Generate the Keystore

Run this command in your terminal:

```bash
keytool -genkey -v \
  -keystore ~/quantum-pick-release.jks \
  -keyalg RSA \
  -keysize 2048 \
  -validity 10000 \
  -alias quantum_pick
```

Recommended storage location: `C:\Users\benja\quantum-pick-release.jks`

### Environment Variables

Set these environment variables (never commit passwords):

```bash
export QUANTUM_PICK_KEYSTORE_PATH="C:\Users\benja\quantum-pick-release.jks"
export QUANTUM_PICK_KEYSTORE_PASSWORD="<your-keystore-password>"
export QUANTUM_PICK_KEY_ALIAS="quantum_pick"
export QUANTUM_PICK_KEY_PASSWORD="<your-key-password>"
```

### Gradle Signing Config (for release builds)

Add to `app/build.gradle.kts` inside `android { }` when ready for release:

```kotlin
signingConfigs {
    create("release") {
        storeFile = file(System.getenv("QUANTUM_PICK_KEYSTORE_PATH") ?: "")
        storePassword = System.getenv("QUANTUM_PICK_KEYSTORE_PASSWORD") ?: ""
        keyAlias = System.getenv("QUANTUM_PICK_KEY_ALIAS") ?: ""
        keyPassword = System.getenv("QUANTUM_PICK_KEY_PASSWORD") ?: ""
    }
}

buildTypes {
    release {
        signingConfig = signingConfigs.getByName("release")
    }
}
```

### Get SHA-256 Fingerprint (for Play Console)

```bash
keytool -list -v -keystore ~/quantum-pick-release.jks
```

Copy the SHA-256 fingerprint and add it to:
- Google Play Console > App signing
- AdMob app settings (if required)

## Important

- **NEVER** commit the `.jks` file to version control
- **NEVER** commit passwords to any file in the repo
- Add `*.jks` to `.gitignore`
