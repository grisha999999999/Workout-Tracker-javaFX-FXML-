package tracker.service.util;

import tracker.service.User;

import java.io.*;

public class ObjectManager {

    public void saveUser(User user) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("User.dat"))) {
            oos.writeObject(user);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public User loadUser() throws IOException, ClassNotFoundException {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream("User.dat"))){
            return (User) ois.readObject();
        }
    }
}
