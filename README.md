### Build:
- mvn -f auth-api/pom.xml clean package -DskipTests
- mvn -f data-api/pom.xml clean package -DskipTests
- docker compose up -d --build
- docker compose is configured by env vars: POSTGRES_DB/USER/PASSWORD, JWT_SECRET, INTERNAL_TOKEN
   
### Register & Login:
- curl -X POST http://localhost:8080/api/auth/register -H "Content-Type: application/json" -d '{"email":"a@a.com","password":"pass"}'
- curl -X POST http://localhost:8080/api/auth/login -H "Content-Type: application/json" -d '{"email":"a@a.com","password":"pass"}'
- Save token from response

### Process:
- curl -X POST http://localhost:8080/api/process -H "Authorization: Bearer <token>" -H "Content-Type: application/json" -d '{"text":"hello"}'
- Expected: processing_log row saved within postgres db and returned 
