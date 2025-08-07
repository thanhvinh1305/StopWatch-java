public class Main {
    public static void main(String[] args) throws InterruptedException {
        StopWatch stopwatch  = new StopWatch();
        stopwatch.start();
        Thread.sleep(2000);
        stopwatch.stop();
        System.out.println("Elapsed Time: " + stopwatch.getElapsedTime());
    }
}
