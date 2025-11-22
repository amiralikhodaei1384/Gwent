package model;

import javafx.scene.image.Image;
import javafx.scene.image.PixelReader;
import javafx.scene.image.PixelWriter;
import javafx.scene.image.WritableImage;

import java.io.*;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Base64;

public class SaveUsers {
    public static void saveUsers() {
        try {
            FileOutputStream fileOut = new FileOutputStream("data.ser");
            ObjectOutputStream out = new ObjectOutputStream(fileOut);
            out.writeObject(User.allUsers);
            out.close();
            fileOut.close();
            System.out.println("Data saved successfully");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static ArrayList<User> loadUsers() {
        try {
            FileInputStream fileIn = new FileInputStream("data.ser");
            ObjectInputStream in = new ObjectInputStream(fileIn);
            ArrayList<User> allUsers = (ArrayList<User>) in.readObject();
            in.close();
            fileIn.close();
            System.out.println("Data loaded successfully:");
            for (User user : allUsers) {
                System.out.println(user.getUsername() + " " + user.getPassword());
            }
            return allUsers;
        } catch (Exception e) {
            System.out.println("Felan Khalie");
            e.printStackTrace();
        }
        return new ArrayList<>();
    }

    public static String imageToString(Image image) {
        int width = (int) image.getWidth();
        int height = (int) image.getHeight();
        byte[] buffer = new byte[width * height * 4];

        PixelReader pixelReader = image.getPixelReader();
        ByteBuffer byteBuffer = ByteBuffer.wrap(buffer);

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                int argb = pixelReader.getArgb(x, y);
                byteBuffer.putInt(argb);
            }
        }

        return Base64.getEncoder().encodeToString(buffer);
    }

    public static Image stringToImage(String imageString, int width, int height) {
        byte[] buffer = Base64.getDecoder().decode(imageString);
        ByteBuffer byteBuffer = ByteBuffer.wrap(buffer);

        WritableImage writableImage = new WritableImage(width, height);
        PixelWriter pixelWriter = writableImage.getPixelWriter();

        for (int y = 0; y < height; y++) {
            for (int x = 0; x < width; x++) {
                int argb = byteBuffer.getInt();
                pixelWriter.setArgb(x, y, argb);
            }
        }

        return writableImage;
    }
}