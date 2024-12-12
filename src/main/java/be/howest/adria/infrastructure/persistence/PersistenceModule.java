package be.howest.adria.infrastructure.persistence;

import be.howest.adria.infrastructure.persistence.migrations.Migration;
import be.howest.adria.infrastructure.persistence.migrations.Seeder;
import be.howest.adria.infrastructure.persistence.repositories.SqliteGetAllSubscriptions;
import be.howest.adria.infrastructure.persistence.repositories.SqliteOrderRepository;
import be.howest.adria.infrastructure.persistence.repositories.SqliteUserRepository;
import be.howest.adria.infrastructure.persistence.repositories.SqliteUserSubscriptionRepository;
import be.howest.adria.infrastructure.persistence.repositories.mappers.SubscriptionsMapper;
import be.howest.adria.infrastructure.persistence.shared.utils.JdbcConnection;
import be.howest.adria.infrastructure.shared.utils.Config;
import java.util.logging.Logger;
import java.util.logging.Level;

public class PersistenceModule {
  private static final Logger LOGGER = Logger.getLogger(PersistenceModule.class.getName());
  private static Config config;

  public static void init(Config cfg) {
    config = cfg;
    JdbcConnection.initialize(config.readSetting("sqlite.connectionString"));
    buildRepositories();
    migrateDatabase();
    seedDatabase();
  }

  private static void buildRepositories() {
    SqliteGetAllSubscriptions.initialize(JdbcConnection.instance(), new SubscriptionsMapper());
    SqliteUserRepository.initialize(JdbcConnection.instance());
    SqliteOrderRepository.initialize(JdbcConnection.instance());
    SqliteUserSubscriptionRepository.initialize(JdbcConnection.instance());
  }

  private static void migrateDatabase() {
    migrateReadDatabase();
  }

  private static void migrateReadDatabase() {
    String migrationFilePath = config.readSetting("sqlite.migration.file");
    LOGGER.log(Level.INFO, "Migrating database with file {0}", migrationFilePath);
    Migration.migrate(migrationFilePath, JdbcConnection.instance());
    LOGGER.info("Migration Completed");
  }

  private static void seedDatabase() {
    LOGGER.info("Creating new seeder");
    Seeder seeder = new Seeder(
            SqliteGetAllSubscriptions.instance()
    );

    seeder.seed();
    LOGGER.info("Seeding Completed");
  }

  private PersistenceModule() {
    throw new IllegalStateException("Utility class");
  }
}