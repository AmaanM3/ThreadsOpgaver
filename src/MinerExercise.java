import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class MinerExercise {
    public static void main() {
        ExecutorService executorService = Executors.newFixedThreadPool(3);

        int miners = 5;
        int bucketCapacity = 100;

        List<Future<MinerResult>> results = new ArrayList<>();

        for (int minerID = 1; minerID <= miners; minerID++) {
            int finalMinerID = minerID;

            Runnable miner = () -> {
                Random random = new Random();
                for (int strike = 1; strike <= 10; strike++) {
                    try {
                        Thread.sleep(random.nextInt(501) + 200);
                    } catch (InterruptedException e) {
                        System.out.printf("Miner" + finalMinerID + "was interrupted");
                    }
                    int gold = random.nextInt(10) + 1;
                    System.out.println("Miner " + finalMinerID + " found " + gold + " gold");
                }
            };
            executorService.execute(miner);
        }
        executorService.shutdown();
    }
}
