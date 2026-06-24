import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class MinerExercise {
    public static void main(String[] args) throws Exception {

        ExecutorService executor = Executors.newFixedThreadPool(3);

        int numberOfMiners = 5;
        int bucketCapacity = 100;

        List<Future<MinerResult>> results = new ArrayList<>();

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

                    System.out.println("Miner " + finalMinerId + " struck and found " + gold + " gold (total=" + totalGold + ")");
                }

                long endTime = System.currentTimeMillis();
                long duration = endTime - startTime;

                return new MinerResult(finalMinerId, totalGold, strikes, duration);
            };

            Future<MinerResult> result = executor.submit(miner);
            results.add(result);
        }

        for (Future<MinerResult> future : results) {
            MinerResult result = future.get();

            System.out.println(
                    "Miner " + result.getMinerId()
                            + " finished with " + result.getTotalGold()
                            + " gold after " + result.getStrikes()
                            + " strikes"
                            + " (took " + result.getDuration() + " ms)"
            );
        }

        executor.shutdown();
    }
}
