package model;
public class GameState {
    private int sticksLeft;
    private int maxTake;
    public GameState(int initialSticks, int maxTake) {
        this.sticksLeft = initialSticks;
        this.maxTake = maxTake;
    }
    public int getSticksLeft() {
        return sticksLeft;
    }
    public int getMaxTake() {
        return maxTake;
    }
    public void removeSticks(int count) {
        sticksLeft -= count;
    }
}