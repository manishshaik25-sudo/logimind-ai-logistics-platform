# LogiMind AI — deployment and verification

This is a source upgrade of commit 129f948, not a verified release. Java 21 and original Spring Boot version retained. Docker builds React and packages it in the Spring Boot JAR. PostgreSQL is the default Docker database; existing Oracle configuration remains for local backend use. Existing Oracle data is not migrated.

## Windows / Docker Desktop
Extract into a NEW folder, not over your existing repository. Start Docker Desktop. Open PowerShell in the extracted folder:

```powershell
Copy-Item .env.example .env
notepad .env
```
Set unique strong DB_PASSWORD and APP_PASSWORD (at least 12 characters), optionally set OPENAI_API_KEY from your API account. Never commit .env. API calls are separately billed. Use synthetic data only. Without an API key, CRUD works but AI returns 503.

```powershell
docker compose up --build -d
docker compose logs -f app
```
Open http://localhost:8080 and sign in as operator using APP_PASSWORD. Ctrl+C exits log following, not the app. Stop with `docker compose down` (keeps data). Do not use `down -v` unless intentionally deleting the database.

## Smoke test
Create a shipment, update status, create another shipment, delete the second shipment. Select the first shipment and submit a synthetic issue. The AI makes two bounded API calls: a forced read-only get_shipment tool request, then JSON recommendation. Only shipment status is returned by the tool. The issue text is sent to the provider. Validate category, priority and recommendation, save case, approve or reject. Review persists reviewer and timestamp; approval records a decision only, does not execute shipment updates. Refresh to verify persistence. Try invalid input and a missing API key. Sign out and confirm access is denied. Run `docker compose logs app` if errors occur.

## Public deployment
The Compose port is intentionally loopback-only. Deploy behind an HTTPS reverse proxy with restricted access; do not expose raw HTTP publicly. Set secrets on host, use strong passwords, backups and provider usage limits. This is a single-operator portfolio demo, not production RBAC. No public registration, per-user permissions, rate limiting, database migrations, full immutable audit trail or compliance certification. Hibernate update is retained for demo use. Add these before real customer use. No real customer or employer data. No automated changes from AI.

## Verification status
Original tests retained; three AI output validation tests added. Maven and Docker builds require external dependency downloads, unavailable in the authoring environment. Build and smoke test before publishing. The frontend dependency lockfile is not generated; run npm install and commit the lockfile after verification. Direct OpenAI HTTP integration is used instead of Spring AI to avoid unverified dependency compatibility with the original Spring Boot version. It is a bounded tool-calling workflow, not a multi-agent framework. The model is configurable; confirm availability for your API account.
