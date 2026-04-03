# Jidnyasa Backend

Spring Boot backend for the Jidnyasa Today school management app.

## Setup
1. Download Firebase service account key from Firebase Console → Project Settings → Service Accounts
2. Place as `src/main/resources/serviceAccountKey.json`
3. Run: `mvn spring-boot:run`
4. Server starts at `http://localhost:8080`

## Android Connection
- Emulator: `http://10.0.2.2:8080/api/`
- Physical: `http://<LAN_IP>:8080/api/`

## API Endpoints
All protected endpoints require `Authorization: Bearer <firebase_id_token>`

| Method | Endpoint | Auth |
|--------|----------|------|
| POST | `/api/auth/verify-token` | No |
| POST | `/api/auth/staff-login` | No |
| GET | `/api/auth/me` | Yes |
| GET | `/api/parents/{uid}` | Yes |
| PUT | `/api/parents/{uid}/complete-profile` | Yes |
| GET | `/api/students?parentId=xxx` | Yes |
| GET | `/api/attendance/{studentId}` | Yes |
| GET | `/api/homework?className=x` | Yes |
| GET | `/api/announcements?schoolId=x` | Yes |
| GET | `/api/fees/{studentId}` | Yes |
| GET | `/api/fees/pending/{parentId}` | Yes |
| POST | `/api/messages` | Yes |
| GET | `/api/messages/{userId}` | Yes |
| GET | `/api/dashboard/{parentId}` | Yes |
| GET | `/api/health` | No |
