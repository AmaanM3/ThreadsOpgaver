public class MinerResult {
    private int minerId;
    private int totalGold;
    private int strikes;
    private long duration;

    public MinerResult(int minerId, int totalGold, int strikes, long duration) {
        this.minerId = minerId;
        this.totalGold = totalGold;
        this.strikes = strikes;
        this.duration = duration;
    }

    public int getMinerId() {
        return minerId;
    }

    public int getTotalGold() {
        return totalGold;
    }

    public int getStrikes() {
        return strikes;
    }

    public long getDuration() {
        return duration;
    }
}