import java.io.*;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Cipher {

    private static int key = 0;

    public static void main(String[] args) {

        int menuOption = 0;
        Scanner scan = new Scanner(System.in);
        while(menuOption != 3) {

            System.out.println("""
                    
                    -----Encrypt/Decrypt-----
                    1). Encrypt file
                    2). Decrypt file
                    3). Exit
                    """);

            menuOption = scan.nextInt();
            switch (menuOption) {
                case 1 : encrypt(); break;
                case 2 : decrypt(); break;
                case 3 : break;
            }

        }


    }

    public static void encrypt() {

        System.out.println("How much should the text be shifted (number). ");
        Scanner scan = new Scanner(System.in);

        try {
            key = scan.nextInt();
        } catch (InputMismatchException e) {
            System.out.println("Invalid input, type a number.");
        }
        System.out.println("Unencrypted: ");
        try (BufferedReader file = new BufferedReader(new FileReader("Test.txt"))){

            String line;
            while ((line = file.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        System.out.println("Encrypted: ");
        try (BufferedReader file = new BufferedReader(new FileReader("Test.txt"))){

            PrintWriter writer = new PrintWriter(new FileWriter("Test(Encrypted).txt"));

            String line;
            while ((line = file.readLine()) != null) {
                char[] letters = line.toCharArray();
                for(char l : letters){
                    l += key;
                    writer.print(l);
                    System.out.print(l);
                }
                System.out.println();
                writer.println();
            }
            writer.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public static void decrypt() {

        try (BufferedReader file = new BufferedReader(new FileReader("Test(Encrypted).txt"))){

            PrintWriter writer = new PrintWriter(new FileWriter("Test(Decrypted).txt"));

            String line;
            while ((line = file.readLine()) != null) {
                char[] letters = line.toCharArray();
                for(char l : letters){
                    l -= key;
                    writer.print(l);
                    System.out.print(l);
                }
                System.out.println();
                writer.println();
            }
            writer.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
