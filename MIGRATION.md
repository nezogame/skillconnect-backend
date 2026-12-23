# Database and Migration Management

## Database

The project uses **PostgreSQL** as its relational database management system.

## Database Migrations

Database schema changes are managed using **Flyway**.

Migration scripts are stored in the following directory:

```text
src/main/resources/db/migration/
```

Each migration file follows a timestamp-based naming convention:

```text
V20261217201459__innit.sql
```

The naming convention is:

```text
V<timestamp>__<description>.sql
```

- `V` – Flyway version prefix.
- `<timestamp>` – Timestamp used as the migration version.
- `__` – Separator between the version and description.
- `<description>` – Short migration description, written in snake_case.

Using timestamps as migration versions helps maintain a chronological ordering of database migrations.

## Generating Migration Files

A custom Gradle task named `genmig` has been created to automatically generate migration files with the appropriate timestamp-based version.

Run the following command:

```bash
./gradlew genmig -Pdesc=Innit
```

The `desc` parameter specifies the migration description. It is automatically converted to snake_case when generating the filename.

For example:

```bash
./gradlew genmig -Pdesc=CreateUserTable
```

Generates a migration file following this naming convention:

```text
V<generated_timestamp>__create_user_table.sql
```

This ensures that migration files have consistent names and automatically generated version timestamps.

## Migration Execution

Database migrations are executed automatically during application startup.

This is handled by the `flyway-core` library, which detects and applies pending migrations from the configured migration directory.

Flyway tracks executed migrations and ensures that previously applied migrations are not executed again.

## Hibernate Schema Validation

Hibernate schema management is configured with:

```yaml
ddl-auto: validate
```

This setting instructs Hibernate to validate the application entity mappings against the existing database schema during startup.

Hibernate does not automatically create, update, or modify database tables.

**All database schema changes must therefore be managed through Flyway migration scripts.**

## Summary

- **Database:** PostgreSQL.
- **Migration framework:** Flyway (`flyway-core`).
- **Migration location:** `src/main/resources/db/migration/`.
- **Migration versioning:** Timestamp-based.
- **Migration generation:** Custom Gradle task `genmig`.
- **Migration execution:** Automatically during application startup.
- **Hibernate configuration:** `ddl-auto: validate`.
- **Schema changes:** Managed exclusively through Flyway migrations.
