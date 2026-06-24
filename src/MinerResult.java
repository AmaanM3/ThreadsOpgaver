public class MinerResult {
    private int minerID;
    private int totalGold;
    private int strikes;
    private long duration;

    public MinerResult(int minerID, int totalGold, int strikes, long duration) {
        this.minerID = minerID;
        this.totalGold = totalGold;
        this.strikes = strikes;
        this.duration = duration;
    }

    public int getMinerID() {
        return minerID;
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
