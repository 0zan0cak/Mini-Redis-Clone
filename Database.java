
import java.io.*;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class Database {

    private final ConcurrentHashMap<String, String> store;

    public Database() {
        this.store = new ConcurrentHashMap<>();
        load();
    }

    public String set(String key, String value) {
        store.put(key, value);
        return "Ok";
    }

    public String get(String key) {
        if (store.containsKey(key)) {
            return store.get(key);
        } else {
            return "(nil)";
        }
    }

    public String delete(String key) {
        return store.remove(key) != null ? "1" : "0";
    }

    public String save() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("dump.db"))) {

            for (Map.Entry<String, String> entry : store.entrySet()) {
                writer.write(entry.getKey() + "," + entry.getValue());
                writer.newLine();
            }
            return "OK - The database has been saved to disk!";
        } catch (Exception e) {
            return "ERROR: Could not write to file!";
        }
    }

    private void load() {
        File file = new File("dump.db");
        if (!file.exists()) {
            return;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 2) {
                    store.put(parts[0], parts[1]);
                }
            }
            System.out.println("The old database was successfully loaded into RAM!");
        } catch (Exception e) {
            System.out.println("Error loading database: " + e.getMessage());
        }
    }
}
