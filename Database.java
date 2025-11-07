import java.io.*;
import java.util.*;

public class Database {
    private static final String FILE_PATH = "users.txt";

    public static List<User> loadUsers() {
        List<User> users = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_PATH))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");
                String decryptedPin = EncryptionUtil.decrypt(data[1]);
                users.add(new User(data[0], decryptedPin, Double.parseDouble(data[2])));
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return users;
    }

    public static void saveUsers(List<User> users) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_PATH))) {
            for (User u : users) {
                String encryptedPin = EncryptionUtil.encrypt(u.getPin());
                bw.write(u.getUsername() + "," + encryptedPin + "," + u.getBalance());
                bw.newLine();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
