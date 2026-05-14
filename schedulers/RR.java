import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Deque;
import java.util.List;

public class RR {

    public static void run(String filename, int epoch) {
        List<Job> jobs = Job.parseFile(filename);
        System.out.printf("\n*** RR using epoch = %d - %s ***\n\n", epoch, filename);
        rrScheduler(jobs, epoch);
    }

    private static void rrScheduler(List<Job> jobs, int epoch) {

        int n = jobs.size();
        jobs.sort(Comparator.comparingInt(j -> j.arrival));

        int time = 0;
        int[] remaining = new int[n];
        int[] response = new int[n];
        int[] completion = new int[n];
        int completedJobs = 0;
        int k_index = 0;  // hold index for jobs that haven't arrived yet

        Deque<Integer> processingQ = new ArrayDeque<>();
        Deque<Integer> processedQ = new ArrayDeque<>();

        for (int i = 0; i < n; ++i) {
            remaining[i] = jobs.get(i).length;
            response[i] = -1;
        }

        while (completedJobs < n) {
            // If queue empty, jump to next job arrival if any
            if (processingQ.isEmpty()) {
                if (k_index < n && jobs.get(k_index).arrival > time) {
                    System.out.printf("CPU idle at time %d to %d%n", time, jobs.get(k_index).arrival);
                    time = jobs.get(k_index).arrival;
                }
                if (k_index < n) {
                    processingQ.addLast(k_index);
                    ++k_index;
                }
            }

            // Process jobs in queue
            while (!processingQ.isEmpty()) {
                int p = processingQ.removeFirst();
                Job job = jobs.get(p);

                if (response[p] == -1) {
                    response[p] = time - job.arrival;
                    System.out.printf("Job %s arrived at %d. Started at %d. Response time = %d%n",
                            job.name, job.arrival, time, response[p]);
                }

                if (remaining[p] <= epoch) {
                    int startTime = time;
                    time += remaining[p];
                    System.out.printf("Job %s runs from time %d to %d.%n", job.name, startTime, time);

                    completion[p] = time;
                    int turnaround = time - job.arrival;
                    System.out.printf("Job %s arrived at %d. Has length %d. Finished at %d. Turnaround time = %d%n%n",
                            job.name, job.arrival, job.length, time, turnaround);

                    remaining[p] = 0;
                    ++completedJobs;
                } else {
                    int startTime = time;
                    time += epoch;
                    remaining[p] -= epoch;
                    processedQ.addLast(p);
                    System.out.printf("Job %s runs from time %d to %d.%n", job.name, startTime, time);
                }

                // Add new jobs from this slice
                while (k_index < n && jobs.get(k_index).arrival <= time) {
                    processingQ.addLast(k_index);
                    ++k_index;
                }
            }

            // Move remaining jobs back into processingQ
            while (!processedQ.isEmpty()) {
                processingQ.addLast(processedQ.removeFirst());
            }
        }

        int totalResponse = 0;
        int totalTurnaround = 0;
        for (int i = 0; i < n; ++i) {
            totalResponse += response[i];
            totalTurnaround += (completion[i] - jobs.get(i).arrival);
        }

        System.out.printf("Average response time is %.2f%n", (double) totalResponse / n);
        System.out.printf("Average turnaround time is %.2f%n", (double) totalTurnaround / n);
    }
}
