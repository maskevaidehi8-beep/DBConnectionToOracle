import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection{
    public static void main(String[] args) {
        String oracleDriver="oracle.jdbc.OracleDriver";
        String oracleUrl="jdbc:oracle:thin:@localhost:1521:XE";
        String userName="system";
        String password="Ir0nm@n8";
        try{
            Class.forName(oracleDriver);

            Connection con= DriverManager.getConnection(oracleUrl,userName,password);
            System.out.println("Connection successful...");
            con.close();
        }catch(Exception e){
            e.printStackTrace();
        }
    }
}