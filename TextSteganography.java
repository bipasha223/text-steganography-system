package textsteganography;
import java.util.*;
import java.io.*;

public class TextSteganography {

    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter cover text: ");
        String cover = sc.nextLine();

        System.out.print("Enter secret message: ");
        String secret = sc.nextLine();

        String encoded = cover + "###" + secret;

        FileWriter fw = new FileWriter("encoded.txt");
        fw.write(encoded);
        fw.close();

        System.out.println("\nEncoded file saved.");

        BufferedReader br = new BufferedReader(
                new FileReader("encoded.txt"));

        String data = br.readLine();

        String[] parts = data.split("###");

        System.out.println("\nCover Text:");
        System.out.println(parts[0]);

        System.out.println("\nHidden Message:");
        System.out.println(parts[1]);

        br.close();

        sc.close();
    }
}
