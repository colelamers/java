import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class STCF {

    public static void run(String filename) {
        List<Job> jobs = Job.parseFile(filename);
        System.out.printf("\n*** STCF - %s ***\n\n", filename);
        stcfScheduler(jobs);
    }

    private static void stcfScheduler(List<Job> jobs) {
        int n = jobs.size();
        int time = 0;
        int[] remaining = new int[n];
        int[] response = new int[n];
        boolean[] finished = new boolean[n];
        int numCompleted = 0;
        int totalResponse = 0;
        int totalTurnaround = 0;

        for (int i = 0; i < n; ++i) {
            remaining[i] = jobs.get(i).length;
            response[i] = -1;
        }

        while (numCompleted < n) {
            // Get all available jobs at current time
            List<Integer> candidates = new ArrayList<>();
            for (int i = 0; i < n; ++i) {
                if (jobs.get(i).arrival <= time && remaining[i] > 0) {
                    candidates.add(i);
                }
            }

            if (candidates.isEmpty()) {
                ++time;
                continue;
            }

            // Find shortest remaining time in a job
            int current = candidates.get(0);
            for (int i : candidates) {
                if (remaining[i] < remaining[current]) {
                    current = i;
                }
            }

            // Record response time if first run
            if (response[current] == -1) {
                response[current] = time - jobs.get(current).arrival;
                System.out.printf("Job %s arrived at %d. Started at %d. Response time = %d%n%n",
                        jobs.get(current).name, jobs.get(current).arrival, time, response[current]);
            }

            int startTime = time;
            ++time;
            --remaining[current];

            if (remaining[current] > 0) {
                System.out.printf("Running job %s from time %d to %d.%n%n",
                        jobs.get(current).name, startTime, time);
            } else {
                int turnaround = time - jobs.get(current).arrival;
                totalResponse += response[current];
                totalTurnaround += turnaround;
                ++numCompleted;
                finished[current] = true;
                System.out.printf("Job %s arrived at %d. Has length %d. Finished at %d. Turnaround time = %d%n%n",
                        jobs.get(current).name, jobs.get(current).arrival, jobs.get(current).length, time, turnaround);
            }
        }

        System.out.printf("Average response time is %.2f%n", (double) totalResponse / n);
        System.out.printf("Average turnaround time is %.2f%n", (double) totalTurnaround / n);
    }
}
