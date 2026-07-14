import java.io.*;

public class FileManager {
    private static final String FILE_NAME = "library_data.dat";

    public static void save(LibraryData data) {
        try (ObjectOutputStream output =
                     new ObjectOutputStream(
                             new FileOutputStream(FILE_NAME))) {

            output.writeObject(data);

        } catch (IOException e) {
            System.out.println(
                    "Warning: Data could not be saved: " +
                            e.getMessage()
            );
        }
    }

    public static LibraryData load() {
        File file = new File(FILE_NAME);

        if (!file.exists())
            return new LibraryData();

        try (ObjectInputStream input =
                     new ObjectInputStream(
                             new FileInputStream(file))) {

            return (LibraryData) input.readObject();

        } catch (IOException | ClassNotFoundException e) {
            System.out.println(
                    "Warning: Saved data could not be loaded."
            );
            return new LibraryData();
        }
    }
}