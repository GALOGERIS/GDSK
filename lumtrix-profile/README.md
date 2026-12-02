# LUMTRIX PROFILE extension module

This is an Android **library module** intended to be integrated into the LUMTRIX
modified Telegram Android client. It is not a standalone Telegram client and it
cannot be installed into the official Telegram app as a plug-in.

## Included API

`com.lumtrix.profile.ProfileExtension` stores optional presentation settings
locally using Android SharedPreferences:

- custom display-name override
- profile bio override
- ARGB accent color
- profile badge label
- user-authored collection note

Example:

```java
ProfileExtension profile = new ProfileExtension(context);
profile.setDisplayName("LUMTRIX");
profile.setBio("Digital identity");
profile.setAccentColor(0xFF8B5CFF);
profile.setProfileBadge("LUMTRIX");
```

The host Telegram fork must explicitly add this module as a dependency and call
its API from the profile UI. These values do not automatically modify Telegram
server-side profile fields.

## Collectibles and ownership

Collection notes are local user data. They are **not proof of NFT, username, or
phone-number ownership** and must not be presented as blockchain-verified.

## Build

```bash
gradle :lumtrix-profile:assembleRelease
```

The resulting AAR is written to
`lumtrix-profile/build/outputs/aar/lumtrix-profile-release.aar`.

## License

This module is provided under GPL-2.0-or-later to align with the upstream
Telegram Android client licensing obligations. Review the upstream license and
attribution requirements before distributing a combined client.
