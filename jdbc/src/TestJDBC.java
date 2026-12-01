import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * TP2 - Partie 2 : accès à la base isimm_lab2 avec JDBC.
 *
 * Compilation : javac -cp lib/postgresql-42.7.4.jar -d out src/TestJDBC.java
 * Exécution   : java -cp out:lib/postgresql-42.7.4.jar TestJDBC
 */
public class TestJDBC {

    // Le TP donne jdbc:mysql://localhost:3306/isimm_lab2.
    // J'utilise PostgreSQL : seul le préfixe et le port changent.
    private static final String URL = "jdbc:postgresql://localhost:5432/isimm_lab2";
    private static final String USER = "isimm";
    private static final String PASSWORD = "isimm";

    public static void main(String[] args) {
        // On peut passer une autre URL avec -Ddb.url=... (utile pour tester les erreurs)
        String url = System.getProperty("db.url", URL);

        // Q1 : chargement du driver.
        // Depuis JDBC 4 ce n'est plus obligatoire (le driver est trouvé automatiquement
        // dans le .jar), mais je le garde pour voir tout de suite si le .jar manque.
        try {
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e) {
            System.out.println("Driver PostgreSQL introuvable : ajoute le .jar au classpath.");
            return;
        }

        // Q1 + Q5 : la connexion est déclarée dans un try-with-resources,
        // elle est donc fermée automatiquement à la fin du bloc, même en cas d'erreur.
        try (Connection con = DriverManager.getConnection(url, USER, PASSWORD)) {
            System.out.println("Connexion OK : " + url);

            // Q2 : tous les étudiants (Statement)
            titre("Q2 - SELECT * FROM students");
            afficherTous(con);

            // Q3 : filtre par section (PreparedStatement)
            titre("Q3 - Etudiants de la section GL");
            afficherSection(con, "GL");

            // Q4 : INSERT / UPDATE / DELETE (PreparedStatement + executeUpdate)
            titre("Q4 - Mises a jour");
            ajouter(con, "Ahmed", "GL", 16.5);
            modifierNote(con, "Sarra", 13.5);
            supprimer(con, "Youssef");

            // Q5 : vérification finale du contenu de la table
            titre("Q5 - Contenu final de la table");
            afficherTous(con);

        } catch (SQLException e) {
            // Q5 : gestion des erreurs SQL
            System.out.println("Erreur SQL : " + e.getMessage());
            System.out.println("Code SQLState : " + e.getSQLState());
        }
    }

    // ----- Q2 -------------------------------------------------------------

    private static void afficherTous(Connection con) throws SQLException {
        String sql = "SELECT * FROM students ORDER BY id";
        try (Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            afficher(rs);
        }
    }

    // ----- Q3 -------------------------------------------------------------

    private static void afficherSection(Connection con, String section) throws SQLException {
        String sql = "SELECT * FROM students WHERE section = ? ORDER BY id";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, section);
            try (ResultSet rs = ps.executeQuery()) {
                afficher(rs);
            }
        }
    }

    // ----- Q4 -------------------------------------------------------------

    private static void ajouter(Connection con, String name, String section, double grade)
            throws SQLException {
        String sql = "INSERT INTO students (name, section, grade) VALUES (?, ?, ?)";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, name);
            ps.setString(2, section);
            ps.setDouble(3, grade);
            int lignes = ps.executeUpdate();
            System.out.println("INSERT " + name + " (" + section + ", " + grade + ") -> "
                    + lignes + " ligne(s) ajoutee(s)");
        }
    }

    private static void modifierNote(Connection con, String name, double nouvelleNote)
            throws SQLException {
        String sql = "UPDATE students SET grade = ? WHERE name = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setDouble(1, nouvelleNote);
            ps.setString(2, name);
            int lignes = ps.executeUpdate();
            System.out.println("UPDATE note de " + name + " = " + nouvelleNote + " -> "
                    + lignes + " ligne(s) modifiee(s)");
        }
    }

    private static void supprimer(Connection con, String name) throws SQLException {
        String sql = "DELETE FROM students WHERE name = ?";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, name);
            int lignes = ps.executeUpdate();
            System.out.println("DELETE " + name + " -> " + lignes + " ligne(s) supprimee(s)");
        }
    }

    // ----- Affichage ------------------------------------------------------

    private static void afficher(ResultSet rs) throws SQLException {
        System.out.printf("%-4s %-10s %-8s %s%n", "ID", "NOM", "SECTION", "NOTE");
        int nb = 0;
        while (rs.next()) {
            int id = rs.getInt("id");
            String name = rs.getString("name");
            String section = rs.getString("section");
            double grade = rs.getDouble("grade");
            System.out.printf("%-4d %-10s %-8s %.2f%n", id, name, section, grade);
            nb++;
        }
        System.out.println("(" + nb + " etudiant(s))");
    }

    private static void titre(String texte) {
        System.out.println();
        System.out.println("=== " + texte + " ===");
    }
}
