# activity-sync

Syncs activity titles from Strava to Garmin Connect and Komoot.

When you rename an activity on Strava, this service detects the change via webhook and propagates the new title to Garmin Connect and Komoot.

## Running

1. Run `mvn clean install` to build your application
1. Start application with `java -jar target/activitysync-1.0-SNAPSHOT.jar server config.yml`
1. To check that your application is running enter url `http://localhost:8080`
1. Health check: `http://localhost:8081/healthcheck`

## Architecture

```
Internet (Strava webhook)
    │
    ▼ Cloudflare Tunnel
    │
┌───┴──────────────────────────────────────────────┐
│  Ubuntu PC                                       │
│                                                  │
│  docker compose up -d                            │
│                                                  │
│  ┌────────────────────────────────────────────┐  │
│  │  Dropwizard Service (JVM)       :8080      │  │
│  │                                            │  │
│  │  - Strava webhook endpoint                 │  │
│  │  - Business logic (detect rename, map IDs) │  │
│  │  - REST client → Python sidecar            │  │
│  │  - JDBI → SQLite                           │  │
│  └──────────────────┬─────────────────────────┘  │
│                     │ HTTP (localhost)            │
│                     ▼                            │
│  ┌────────────────────────────────────────────┐  │
│  │  Python Sidecar (FastAPI)       :8081      │  │
│  │                                            │  │
│  │  - POST /garmin/rename  {id, title}        │  │
│  │  - POST /komoot/rename  {id, title}        │  │
│  │  - Wraps python-garminconnect + kompy      │  │
│  └────────────────────────────────────────────┘  │
│                                                  │
│  ┌────────────────────────────────────────────┐  │
│  │  SQLite                                    │  │
│  │                                            │  │
│  │  - activity_mappings (strava ↔ garmin ↔    │  │
│  │    komoot IDs)                             │  │
│  │  - sync_log (timestamp, status, error)     │  │
│  │  - oauth_tokens (platform, tokens, expiry) │  │
│  └────────────────────────────────────────────┘  │
│                                                  │
│  cloudflared service                             │
└──────────────────────────────────────────────────┘
```

## Sync Flow

1. You rename an activity on Strava
2. Strava sends a webhook to the Dropwizard service
3. Dropwizard looks up mapped Garmin/Komoot IDs in SQLite
4. Dropwizard calls the Python sidecar to rename on each platform
5. Sidecar calls the unofficial APIs (python-garminconnect, kompy)
6. Result is logged in sync_log

## Tech Stack

- **Dropwizard** — Java REST framework (webhook handling, business logic)
- **Python sidecar (FastAPI)** — wraps unofficial Garmin/Komoot libraries
- **SQLite + JDBI** — lightweight persistence
- **Docker Compose** — deployment
- **Cloudflare Tunnel** — exposes webhook endpoint to the internet

## Platform APIs

| Platform | API | Auth | Stability |
|----------|-----|------|-----------|
| Strava | Official webhook API | OAuth2 | Stable |
| Garmin Connect | Unofficial (python-garminconnect) | Mobile SSO + token refresh | Fragile — breaks when Garmin changes auth |
| Komoot | Unofficial REST (`api.komoot.de/v007`) | HTTP Basic | Stable |
