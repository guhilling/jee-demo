package de.hilling.cdi.sampleapp.testsupport;

import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import de.hilling.junit.cdi.jpa.DatabaseCleaner;

/**
 * cdi-test calls the implementation of {@link DatabaseCleaner} before each test, for each persistence unit that is
 * injected somewhere. So the database doesn't need to be restarted between test cases.
 * <p>
 * cdi-test commits the transaction of each test, so without this cleaner the rows of one test would still be there in
 * the next one. Brute force implementation: empties every table.
 * </p>
 */
public class H2DatabaseCleaner implements DatabaseCleaner {

    private static final String USER_TABLE_IDENTIFIER = "TABLE";

    @Override
    public void run(Connection connection) throws SQLException {
        DatabaseMetaData metaData = connection.getMetaData();
        List<String> tableNames = new ArrayList<>();
        try (ResultSet tables = metaData.getTables(null, "PUBLIC", null, new String[]{USER_TABLE_IDENTIFIER})) {
            while (tables.next()) {
                tableNames.add(tables.getString("TABLE_NAME"));
            }
        }
        try (Statement statement = connection.createStatement()) {
            for (String tableName : tableNames) {
                statement.executeUpdate("delete from " + tableName);
            }
        }
        connection.commit();
    }

}
