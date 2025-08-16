package util;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileHandler<T> {

    private final String filename;

    public FileHandler(String filename) {
        this.filename = filename;
    }

    public void saveList(List<T> list) throws IOException {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(filename))) {
            oos.writeObject(list);
        }
    }

    @SuppressWarnings("unchecked")
    public List<T> loadList() {
        File file = new File(filename);
        if (!file.exists()) {
            return new ArrayList<>();
        }
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(filename))) {
            return (List<T>) ois.readObject();
        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
}
