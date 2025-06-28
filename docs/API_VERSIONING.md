# API Versioning Strategy

## Current Version: v1

All CricketVerse APIs follow URI-based versioning: `/api/v1/{service-path}`

## Rules
1. Minor changes (adding optional fields) — no version bump
2. Breaking changes (removing fields) — version bump required
3. Deprecated endpoints maintained for at least 6 months

## Headers
- `X-API-Version: 1.0`
- `X-Deprecation-Notice: <date>` (when applicable)
