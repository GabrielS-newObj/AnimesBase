package AConnectivityTests;

import dataBase.MysqlConnection;

import java.sql.Connection;
import java.sql.SQLException;

public final class ATests {
    public static void main(String[] args) {

        try (Connection connection = MysqlConnection.getConnection()){
            System.out.println("----getAutoCommit "+connection.getAutoCommit());
            System.out.println("----getCatalog "+connection.getCatalog());
            System.out.println("----getHoldability "+connection.getHoldability());
            System.out.println("----getClientInfo "+connection.getClientInfo());
            System.out.println("--------------------------------------------------------");

            System.out.println("----getMetaData "+connection.getMetaData());
            System.out.println("--getCatalogSeparator "+connection.getMetaData().getCatalogSeparator());
            System.out.println("--getCatalogTerm "+connection.getMetaData().getCatalogTerm());
            System.out.println("--getDatabaseProductName "+connection.getMetaData().getDatabaseProductName());
            System.out.println("--getDatabaseProductVersion "+connection.getMetaData().getDatabaseProductVersion());
            System.out.println("--getDriverName "+connection.getMetaData().getDriverName());
            System.out.println("--getDriverVersion "+connection.getMetaData().getDriverVersion());
            System.out.println("--getExtraNameCharacters "+connection.getMetaData().getExtraNameCharacters());
            System.out.println("--getIdentifierQuoteString "+connection.getMetaData().getIdentifierQuoteString());
            System.out.println("--getNumericFunctions "+connection.getMetaData().getNumericFunctions());
            System.out.println("--getProcedureTerm "+connection.getMetaData().getProcedureTerm());
            System.out.println("--getSchemaTerm "+connection.getMetaData().getSchemaTerm());
            System.out.println("--getSearchStringEscape "+connection.getMetaData().getSearchStringEscape());
            System.out.println("--getSQLKeywords "+connection.getMetaData().getSQLKeywords());
            System.out.println("--getTimeDateFunctions "+connection.getMetaData().getTimeDateFunctions());
            System.out.println("--getURL "+connection.getMetaData().getURL());

            System.out.println("--------------------------------------------------------");
            System.out.println("----getNetworkTimeout "+connection.getNetworkTimeout());
            System.out.println("----getSchema "+connection.getSchema());
            System.out.println("----getTransactionIsolation "+connection.getTransactionIsolation());
            System.out.println("----getWarnings "+connection.getWarnings());
            System.out.println("----getClass "+connection.getClass());

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
