package alvitogamestore.application;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class ReadApp {
    public static void main(String[] args) {
//        BufferedReader reader = null;
        try (BufferedReader reader = new BufferedReader(new FileReader("README.md"))){
            while(true) {
                String text = reader.readLine();
                if(text == null) {
                    break;
                }
                System.out.println(text);
            }
        } catch (Throwable throwable) {
            System.out.println("Error membaca file " + throwable.getMessage());
        } // finally {
//            if(reader != null) {
//                try {
//                    reader.close();
//                    System.out.println("Sukses menutup resource");
//                } catch (IOException exception) {
//                    System.out.println("Error menutup resource " + exception.getMessage());
//                }
//            }
//        }
    }
}
