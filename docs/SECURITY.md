# Security Architecture

## Authentication Flow
1. User registers/logs in via `/api/v1/auth/**`
2. User Service validates credentials and issues JWT
3. Client includes token in `Authorization: Bearer <token>` header
4. API Gateway validates token via `AuthenticationFilter`
5. Gateway forwards `X-User-Id` and `X-User-Role` headers downstream

## Token Details
- Algorithm: HS256, Expiry: 24h, Claims: userId, username, role

## Public Endpoints (No Auth Required)
- POST /api/v1/auth/register, POST /api/v1/auth/login
- GET /api/v1/live-scores/public/**, GET /api/v1/news/public/**
- GET /api/v1/teams/public/**

## Best Practices
- BCrypt password hashing (strength: 10)
- JWT secret as environment variable in production
- Rate limiting, CORS restriction, input validation
- SQL injection prevention via JPA parameterized queries
