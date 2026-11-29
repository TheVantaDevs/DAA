
import java.util.*;

public class JobSequencing {

    static class Job {

        String id;
        int deadline, profit;

        Job(String id, int d, int p) {
            this.id = id;
            deadline = d;
            profit = p;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of jobs: ");
        int n = sc.nextInt();
        Job[] jobs = new Job[n];
        int maxDeadline = 0;
        System.out.println("Enter job id, deadline and profit:");
        for (int i = 0; i < n; i++) {
            String id = sc.next();
            int d = sc.nextInt(), p = sc.nextInt();
            jobs[i] = new Job(id, d, p);
            maxDeadline = Math.max(maxDeadline, d);
        }
        Arrays.sort(jobs, (a, b) -> b.profit - a.profit);
        String[] slots = new String[maxDeadline + 1];
        int totalProfit = 0;
        for (Job job : jobs) {
            for (int t = Math.min(job.deadline, maxDeadline); t >= 1; t--) {
                if (slots[t] == null) {
                    slots[t] = job.id;
                    totalProfit += job.profit;
                    break;
                }
            }
        }
        System.out.print("Selected job sequence: ");
        for (int i = 1; i <= maxDeadline; i++) {
            if (slots[i] != null) {
                System.out.print(slots[i] + " ");
            }
        }
        System.out.println("\\nMaximum profit: " + totalProfit);
    }
}
