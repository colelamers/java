import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class SJF {

    public static void run(String filename) {
        List<Job> jobs = Job.parseFile(filename);
        System.out.printf("\n*** SJF - %s ***\n\n", filename);
        sjfScheduler(jobs);
    }

    private static void sjfScheduler(List<Job> jobs) {

        int n = jobs.size();
        boolean[] completed = new boolean[n];
        int time = 0;
        int totalResponse = 0;
        int totalTurnaround = 0;
        int numCompleted = 0;

        while (numCompleted < n) {
            // Find all jobs arrived and not completed
            List<Integer> availableIndices = new ArrayList<>();
            for (int i = 0; i < n; ++i) {
                if (!completed[i] && jobs.get(i).arrival <= time) {
                    availableIndices.add(i);
                }
            }

            if (!availableIndices.isEmpty()) {
                // Select job with shortest length
                int shortestIndex = availableIndices.get(0);
                for (int idx : availableIndices) {
                    if (jobs.get(idx).length < jobs.get(shortestIndex).length) {
                        shortestIndex = idx;
                    }
                }

                Job job = jobs.get(shortestIndex);
                int responseTime = time - job.arrival;
                int turnaroundTime = responseTime + job.length;

                System.out.println("Job " + job.name + " arrived at " + job.arrival +
                        ". Started at " + time + ". Response time = " + responseTime);

                time += job.length;

                System.out.println("Job " + job.name + " arrived at " + job.arrival +
                        ". Has length " + job.length + ". Finished at " + time +
                        ". Turnaround time = " + turnaroundTime + "\n");

                totalResponse += responseTime;
                totalTurnaround += turnaroundTime;
                completed[shortestIndex] = true;
                ++numCompleted;
            } else {
                // No job arrived yet, idle for 1 second
                ++time;
            }
        }

        System.out.printf("Average response time is %.2f\n", (double) totalResponse / n);
        System.out.printf("Average turnaround time is %.2f\n", (double) totalTurnaround / n);
    }
}
