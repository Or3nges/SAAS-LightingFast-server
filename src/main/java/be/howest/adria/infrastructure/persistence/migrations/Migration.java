package be.howest.adria.infrastructure.persistence.migrations;

import be.howest.adria.infrastructure.persistence.shared.utils.JdbcConnection;
import be.howest.adria.infrastructure.persistence.shared.utils.JdbcDatabase;

import java.util.logging.Logger;

public class Migration {
  private static final Logger LOGGER = Logger.getLogger(Migration.class.getName());
  public static void migrate(String migrationFilePath, JdbcConnection jdbcConnection) {

    try {
        LOGGER.info("Starting migration");
      JdbcDatabase.executeSqlFile(jdbcConnection, migrationFilePath);
        LOGGER.info("Migration completed");
    } catch (IllegalStateException e) {
      throw new IllegalStateException("Failed to migrate database", e);
    }
  }

  private Migration() {
    throw new IllegalStateException("Utility class");
  }
}

