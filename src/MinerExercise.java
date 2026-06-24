import java.util.Random;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorCompletionService;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class MinerExercise {
    public static void main(String[] args) throws Exception {

        ExecutorService executor = Executors.newFixedThreadPool(3);
        ExecutorCompletionService<MinerResult> completionService = new ExecutorCompletionService<>(executor);

        int numberOfMiners = 5;
        int bucketCapacity = 100;

        for (int minerId = 1; minerId <= numberOfMiners; minerId++) {
            int finalMinerId = minerId;

            Callable<MinerResult> miner = () -> {
                Random random = new Random();

                int totalGold = 0;
                int strikes = 0;
                long startTime = System.currentTimeMillis();

                while (totalGold < bucketCapacity) {
                    Thread.sleep(random.nextInt(501) + 200);

                    int gold = random.nextInt(10) + 1;
                    totalGold += gold;
                    strikes++;

                    System.out.println("Miner " + finalMinerId + " found " + gold + " gold. Total: " + totalGold);
                }

                long endTime = System.currentTimeMillis();
                long duration = endTime - startTime;

                return new MinerResult(finalMinerId, totalGold, strikes, duration);
            };

            completionService.submit(miner);
        }

        Future<MinerResult> firstFinished = completionService.take();
        MinerResult winner = firstFinished.get();

        System.out.println();
        System.out.println("Winner: Miner " + winner.getMinerId());
        System.out.println("Gold: " + winner.getTotalGold());
        System.out.println("Strikes: " + winner.getStrikes());
        System.out.println("Time: " + winner.getDuration() + " ms");

        executor.shutdownNow();
    }
}