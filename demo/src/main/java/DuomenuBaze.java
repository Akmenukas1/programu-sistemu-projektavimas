import java.net.ConnectException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DuomenuBaze {
    private static final String URL = "jdbc:sqlite:sistema.db";

    public static Connection prisijungti(){
        Connection connection = null;
        try{
            connection = DriverManager.getConnection(URL);
        }
        catch (SQLException e){
            System.out.println("Klaida jungiantis prie DB: " + e.getMessage());
        }
        return connection;
    }

    public static void sukurtiLenteles(){
        String sqlIrasas = "CREATE TABLE IF NOT EXISTS irasas (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "pavadinimas TEXT, " +
                "suma INTEGER NOT NULL, " +
                "kategorija TEXT, " +
                "data DATE, " +
                "tipas TEXT NOT NULL)";

        try (Connection connection = prisijungti();
             Statement statement = connection.createStatement()){
            if(connection != null){
                statement.execute(sqlIrasas);
            }
        }
        catch (SQLException e){
            System.out.println("Klaida kuriant lenteles: " + e.getMessage());
        }
    }
}
