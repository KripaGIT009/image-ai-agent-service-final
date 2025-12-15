# Agentic Image Backend

Run locally (dev):

```bash
mvn -DskipTests package
java -jar target/agentic-image-backend-1.0.0.jar --spring.profiles.active=dev
```

- `--spring.profiles.active=dev` uses in-memory H2 with seeded `image_info` rows (see `src/main/resources/data.sql`).
- To enable LLM-enhanced output, set `openai.apiKey` in `application-dev.yml` or provide via `-Dopenai.apiKey=...` or environment variable `OPENAI_APIKEY`.

Postgres sample config: `src/main/resources/application-postgres.yml`.

Endpoints:
- POST `/api/image/analyze` form-data `file` -> returns structured JSON (LLM if API key present)
- GET `/api/image/info` -> list seeded DB rows
- POST `/api/image/info` -> add a row (JSON body)
- DELETE `/api/image/info/{id}` -> delete row

If you want, I can revert to langchain4j-based runtime instead of the small OpenAI wrapper.
