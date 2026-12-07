# NEXUS VPN

Android starter project for the NEXUS VPN app.

## Current status

This build is a UI/demo shell. The button changes the demo screen state; it does not establish a VPN tunnel and does not route internet traffic.

## Build

GitHub Actions builds a debug APK on pushes to `main` and can also be started manually from the Actions tab. The APK is uploaded as an artifact named `NEXUS-VPN-debug`.

## Planned next steps

- Integrate the official WireGuard Android tunnel library.
- Add a real VPN service and Android VPN permission flow.
- Add secure per-user configuration provisioning.
- Connect to a properly administered VPN server.

Never commit private keys, server credentials, access tokens, or personal VPN configuration files to this repository.
