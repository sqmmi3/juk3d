# Team24-Backend

This is the back-end repository for Team 24.

## Running the Back-End Locally

1. Open `backend/src/main/resources/application.yaml`.
    - Set `spring.profile.active` to `local` (instead of `cloud`).
2. Open `backend/src/main/resources/conf.yaml`.
    - Set `datasource.username` and `datasource.password` to your credentials.
    - Ensure the `url` port is correct.

<br>
<br>
<br>

**If `conf.yaml` does not exist, create it with the following content:**

```yaml
datasource:
  url: jdbc:postgresql://localhost:5433/postgres?currentSchema=jukebox
  username: postgres
  password: postgres
```