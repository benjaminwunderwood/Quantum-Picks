# AdMob Configuration

## App ID
- **AdMob App ID:** `ca-app-pub-8807556955029835~2060935246`

## Ad Unit IDs (Production — Release Builds Only)
| Ad Type       | Ad Unit ID                                  |
|---------------|---------------------------------------------|
| Banner        | `ca-app-pub-8807556955029835/5781887515`    |
| Interstitial  | `ca-app-pub-8807556955029835/9227276102`    |
| Rewarded      | `ca-app-pub-8807556955029835/2341335952`    |

## Test Ad Unit IDs (Debug Builds)
| Ad Type       | Ad Unit ID                                        |
|---------------|---------------------------------------------------|
| Banner        | `ca-app-pub-3940256099942544/6300978111`          |
| Interstitial  | `ca-app-pub-3940256099942544/1033173712`          |
| Rewarded      | `ca-app-pub-3940256099942544/5224354917`          |
| Test App ID   | `ca-app-pub-3940256099942544~3347511713`          |

## Build Configuration

Debug builds use Google's official test ad unit IDs to comply with AdMob policy.
Production IDs are only compiled into release builds via `BuildConfig` fields
and Gradle `manifestPlaceholders`.

See `app/build.gradle.kts` for the implementation.
