import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class FIFO {
    public static void run(String filename) {
        List<Job> jobs = Job.parseFile(filename);
        System.out.printf("\n*** FIFO - %s ***\n\n", filename);
        fifoScheduler(jobs);
    }

    private static void fifoScheduler(List<Job> jobs) {

        int time = 0;
        int totalResponse = 0;
        int totalTurnaround = 0;
        int n = jobs.size();
        jobs.sort(Comparator.comparingInt(j -> j.arrival));

        for (Job job : jobs) {
            String name = job.name;
            int arrival = job.arrival;
            int length = job.length;

            if (time < arrival) {
                System.out.println("CPU idle from time " + time + " to " + arrival + "\n");
                time = arrival;
            }

            int responseTime = time - arrival;
            System.out.println("Job " + name + " arrived at " + arrival + ". Started at " + time + ". Response time = " + responseTime);

            time += length;
            int turnaroundTime = time - arrival;
            System.out.println("Job " + name + " arrived at " + arrival + ". Has length " + length + ". Finished at " + time + ". Turnaround time = " + turnaroundTime + "\n");

            totalResponse += responseTime;
            totalTurnaround += turnaroundTime;
        }

        System.out.printf("Average response time is %.2f\n", (double) totalResponse / n);
        System.out.printf("Average turnaround time is %.2f\n", (double) totalTurnaround / n);
    }
}
