# The Testcontainers images of the test suites, never built: Dependabot's docker ecosystem keeps them current.
# The root build passes each `FROM <image> AS <name>` stage to every test JVM as system property `s2.<name>.image`.
FROM postgres:16-alpine AS postgres
FROM mongo:9.0 AS mongo
FROM redis/redis-stack:7.4.0-v8@sha256:5d5154123426693540ea6c1d9e638eae2bf2024879c839db6fcfdd7717e817c7 AS redis
