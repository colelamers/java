import java.io.*;
import java.util.Random;

public class RandomArray {

    public static void writeArrayToFile(int[] array, String filename) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            for (int value : array) {
                writer.write(Integer.toString(value));
                writer.newLine();
            }
        }
    }

    public static int[] readArrayFromFile(String filename, int size) throws IOException {
        int[] array = new int[size];
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            for (int i = 0; i < size; ++i) {
                array[i] = Integer.parseInt(reader.readLine());
            }
        }
        return array;
    }

    public static int[] createRandomArray(int size) {
        final Random RAND = new Random(42); // 42 is just a random seed
        int[] array = new int[size];
        for (int i = 0; i < size; i++) {
            array[i] = RAND.nextInt();  // Or bound it like RAND.nextInt(1000000)
        }
        return array;
    }
}
