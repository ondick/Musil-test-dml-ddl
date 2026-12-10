import java.sql.*;

void main() throws SQLException {
    String URL = "jdbc:mysql://localhost:3306/musil_test";
    String USER = "root";
    String PASSWORD = "";

    try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD)){
        System.out.println("Pripojeno k databazi.");
        /*String query = "DROP TABLE IF EXISTS Sobi";
        Statement stmt1 = conn.createStatement();
        stmt1.executeUpdate(query);*/

        //UKOL 1
        String sql = "CREATE TABLE IF NOT EXISTS Sobi (id_soba INT PRIMARY KEY," +
                     " jmeno VARCHAR(50), energie INT, aktivni BOOLEAN)";
        Statement stmt = conn.createStatement();
        stmt.execute(sql);


        sql = "CREATE TABLE IF NOT EXISTS Treninky (id_treninku INT AUTO_INCREMENT PRIMARY KEY," +
                " id_soba INT NOT NULL, datum DATE NOT NULL, typ VARCHAR(15) NOT NULL, minuty INT NOT NULL DEFAULT 0)";
        stmt = conn.createStatement();
        stmt.execute(sql);


        /*sql = "ALTER TABLE sobi ADD postoj VARCHAR(20)";
        stmt.execute(sql);*/


        sql = "DROP TABLE IF EXISTS StaryRozpis";
        stmt = conn.createStatement();
        stmt.executeUpdate(sql);

        //UKOL 2
        /*sql = "INSERT INTO Sobi (id_soba, jmeno, energie, aktivni,postoj) VALUES (8,'Vločka',55,TRUE,'Červený')";
        stmt.executeUpdate(sql);
        sql = "INSERT INTO Sobi (id_soba, jmeno, energie, aktivni,postoj) VALUES (4,'Mrkvožrout',55,TRUE,'Modrý')";
        stmt.executeUpdate(sql);
        sql = "INSERT INTO Sobi (id_soba, jmeno, energie, aktivni,postoj) VALUES (1,'Chrupka',54,TRUE,'Zelený')";
        stmt.executeUpdate(sql);
        sql = "INSERT INTO Sobi (id_soba, jmeno, energie, aktivni,postoj) VALUES (2,'Šlofík',55,FALSE,'Červený')";
        stmt.executeUpdate(sql);
        sql = "INSERT INTO Sobi (id_soba, jmeno, energie, aktivni) VALUES (3,'Rolnička',55,TRUE)";
        stmt.executeUpdate(sql);
        sql = "INSERT INTO Sobi (id_soba, jmeno, energie, aktivni,postoj) VALUES (6,'Turbo',90,TRUE,'Zlatý')";
        stmt.executeUpdate(sql);*/

        //UKOL 3
        /*sql = "INSERT INTO treninky(id_soba,datum,typ,minuty) VALUES (4,'2026-12-23','ROZVOZ',35), (8,'2026-12-23','SIMULACE',20)";
        stmt.executeUpdate(sql);*/


        /*sql = "UPDATE sobi " +
                "SET energie = energie + 10 " +
                "WHERE aktivni = TRUE AND energie<90";
        stmt.executeUpdate(sql);*/


        /*sql = "DELETE FROM Treninky " +
                "WHERE typ = 'SIMULACE' AND datum < '2026-12-24' ";
        stmt = conn.createStatement();
        stmt.executeUpdate(sql);*/

        sql = "SELECT jmeno, datum, minuty" +
                "FROM sobi" +
                "INNER JOIN treninky ON sobi.id_soba = treninky.id_soba " +
                "WHERE treninky.typ = 'ROZVOZ' AND sobi.aktivni = TRUE AND treninky.datum > 2026-12-20 AND treninky.datum <= 2026-12-24 " +
                "ORDER BY treninky.datum DESC";
        stmt = conn.createStatement();
        stmt.executeQuery(sql);



    }catch(SQLException e){
        System.err.println(e.getMessage());
    }
}
