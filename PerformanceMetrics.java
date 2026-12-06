public class PerformanceMetrics {
    public static double calculateSpeedup(long seqTime, long parTime) {
        if (parTime == 0) return 0;
        return (double) seqTime / parTime;
    }
    public static double calculateEfficiency(double speedup, int threads) {
        return (speedup / threads) * 100;
    }
}