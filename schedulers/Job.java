import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Job {
    String name;
    int arrival;
    int length;

    Job(String name, int arrival, int length) {
        this.name = name;
        this.arrival = arrival;
        this.length = length;
    }

    public static List<Job> parseFile(String filename) {
        List<Job> jobs = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) {
                    continue;
                }

                String[] tokens = line.split("\\s+");
                String name = tokens[0];
                int arrival = Integer.parseInt(tokens[1]);
                int length = Integer.parseInt(tokens[2]);
                jobs.add(new Job(name, arrival, length));
            }
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
        }
        return jobs;
    }
}
