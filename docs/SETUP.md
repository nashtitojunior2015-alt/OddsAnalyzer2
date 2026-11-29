# Setup Notes

## Environment variables
Backend:
- `SPRING_DATASOURCE_URL`
- `SPRING_DATASOURCE_USERNAME`
- `SPRING_DATASOURCE_PASSWORD`
- `ODDS_PROVIDER`
- `ODDS_PROVIDER_API_KEY` (only after provider is selected)

Web:
- `NEXT_PUBLIC_API_BASE_URL`

Never place provider keys in Android or browser-visible variables.

## Local database
Run `docker compose up -d` from the repository root. The credentials in compose are local-development defaults only.

## GitHub Actions
Each workflow builds one component:
- `backend-ci.yml`
- `android-ci.yml`
- `web-ci.yml`

The workflows do not deploy production services. Deployment requires choosing hosting and configuring secrets.

## Android API URL
For Android emulator, the host computer is usually reachable at `http://10.0.2.2:8080`.
For a physical phone, use the computer's LAN IP on the same Wi-Fi network or a deployed HTTPS API URL. Do not use `localhost` on the phone to refer to the development computer.
