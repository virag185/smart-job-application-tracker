# Smart Job Application Tracker

A full-stack job search workspace with JWT authentication, application tracking, interview scheduling, searchable and filterable application lists, and a skill-gap comparison tool.

## Run with Docker Compose

1. Copy `.env.example` to `.env` and replace `JWT_SECRET` with a random Base64 key of at least 32 bytes.
2. Run `docker compose up --build`.
3. Open [http://localhost:5173](http://localhost:5173).

The API runs at `http://localhost:8080`; MySQL data persists in the `mysql_data` volume. For local development without Docker, start MySQL, set the variables in `.env`, then run `mvn spring-boot:run` in `backend` and `npm install && npm run dev` in `frontend`.

## API

- `POST /api/auth/register`, `POST /api/auth/login`
- `GET|POST /api/applications`, `GET|PUT|DELETE /api/applications/{id}`
- `POST /api/skills/match` with `{ "jobDescription": "...", "skills": ["Java", "SQL"] }`
- `GET /api/health`

Application list query parameters: `page` (zero based), `size`, `search`, `status`, `sort` (company, position, appliedAt, status; optional `,asc`/`,desc`). All application records are scoped to the authenticated user.

## Notes

Register a new account to get started. The API uses BCrypt password hashing and signed JWT bearer tokens. Set a unique, strong `JWT_SECRET` before deployment; do not commit `.env`. The keyword skill matcher is a lightweight helper, not an automated hiring assessment.
<img width="1917" height="913" alt="image" src="https://github.com/user-attachments/assets/d2daae1b-9629-42df-a122-a84fa1cd63d7" />
<img width="1917" height="913" alt="Screenshot 2026-12-09 200323" src="https://github.com/user-attachments/assets/81346a8f-9067-49f0-b5f7-60fb6020a26c" />

