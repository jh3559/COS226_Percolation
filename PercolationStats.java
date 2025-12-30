import edu.princeton.cs.algs4.StdOut;
import edu.princeton.cs.algs4.StdRandom;
import edu.princeton.cs.algs4.StdStats;
import edu.princeton.cs.algs4.Stopwatch;

public class PercolationStats {

    // the coefficient used in calculation of 95% confidence
    private static final double CONFIDENCE_95 = 1.96;

    // instance variable keeping track of the number of trials
    private int numOfTrials;

    // instance variable that store the ratio of open sites to all sites for each trial
    private double[] results;

    // perform independent trials on an n-by-n grid
    public PercolationStats(int n, int trials) {
        if (n <= 0 || trials <= 0) throw new
                IllegalArgumentException("size and number of trials must be positive");

        numOfTrials = trials;
        results = new double[numOfTrials];

        for (int i = 0; i < trials; i++) {
            Percolation trial = new Percolation(n);
            while (!trial.percolates()) {

                // pick a random site from [0, size - 1]
                int row = StdRandom.uniformInt(0, n);
                int col = StdRandom.uniformInt(0, n);
                trial.open(row, col);
            }

            // ratio of open sites to total
            results[i] = 1.0 * trial.numberOfOpenSites() / (n * n);
        }
    }

    // sample mean of percolation threshold
    public double mean() {
        return StdStats.mean(results);
    }

    // sample standard deviation of percolation threshold
    public double stddev() {
        return StdStats.stddev(results);
    }

    // low endpoint of 95% confidence interval (given formula)
    public double confidenceLow() {
        return mean() - CONFIDENCE_95 * stddev() / Math.sqrt(numOfTrials);
    }

    // high endpoint of 95% confidence interval (given formula)
    public double confidenceHigh() {
        return mean() + CONFIDENCE_95 * stddev() / Math.sqrt(numOfTrials);
    }

    // take in size and number of trials, print all stats
    public static void main(String[] args) {
        // parsing and initializing both the stopwatch and the object
        int n = Integer.parseInt(args[0]);
        int trials = Integer.parseInt(args[1]);
        Stopwatch watch = new Stopwatch();
        PercolationStats test = new PercolationStats(n, trials);

        // record time elapsed
        double time = watch.elapsedTime();

        // report data
        StdOut.println("mean()           = " + test.mean());
        StdOut.println("stddev()         = " + test.stddev());
        StdOut.println("confidenceLow()  = " + test.confidenceLow());
        StdOut.println("confidenceHigh() = " + test.confidenceHigh());
        StdOut.println("elapsed time     = " + time);
    }
}
