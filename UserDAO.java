import java.sql.*;
import java.security.*;
import java.util.Base64;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

public class UserDAO {

    private static final int ITERATIONS = 120000;

    public static String hashPassword(String password) throws Exception {
        byte[] salt = new byte[16];
        SecureRandom random = new SecureRandom();
        random.nextBytes(salt);

        PBEKeySpec spec = new PBEKeySpec(
            password.toCharArray(), salt, ITERATIONS, 256
        );

        SecretKeyFactory factory =
            SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");

        byte[] hash = factory.generateSecret(spec).getEncoded();
        spec.clearPassword();

        return "pbkdf2$" + ITERATIONS + "$"
            + Base64.getEncoder().encodeToString(salt) + "$"
            + Base64.getEncoder().encodeToString(hash);
    }

    public static boolean authenticate(String username, String password)
            throws Exception {

        String sql = "SELECT password_hash FROM users WHERE username = ?";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement pst = con.prepareStatement(sql)
        ) {
            pst.setString(1, username);

            try (ResultSet rs = pst.executeQuery()) {
                if (!rs.next()) return false;

                String[] parts = rs.getString("password_hash").split("\\$");

                int iterations = Integer.parseInt(parts[1]);
                byte[] salt = Base64.getDecoder().decode(parts[2]);
                byte[] storedHash = Base64.getDecoder().decode(parts[3]);

                PBEKeySpec spec = new PBEKeySpec(
                    password.toCharArray(), salt, iterations, 256
                );

                SecretKeyFactory factory =
                    SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");

                byte[] enteredHash = factory.generateSecret(spec).getEncoded();
                spec.clearPassword();

                return MessageDigest.isEqual(storedHash, enteredHash);
            }
        }
    }

    public static void createUser(String username, String password)
            throws Exception {

        String sql = "INSERT INTO users (username, password_hash, role) VALUES (?, ?, ?)";

        String hashedPassword = hashPassword(password);

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement pst = con.prepareStatement(sql)
        ) {
            pst.setString(1, username);
            pst.setString(2, hashedPassword);
            pst.setString(3, "ADMIN");

            pst.executeUpdate();
        }
    }
}