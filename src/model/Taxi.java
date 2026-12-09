package model;

public class Taxi {
    private int taxiId;
    private char currentPoint;
    private int freeTime;
    private int totalEarnings;

    public Taxi() {}

    public Taxi(int taxiId) {
        this.taxiId = taxiId;
        this.currentPoint = 'A';
        this.freeTime = 0;
        this.totalEarnings = 0;
    }

    public int getTaxiId() {
        return taxiId;
    }
    public void setTaxiId(int taxiId) {
        this.taxiId = taxiId;
    }
    public char getCurrentPoint() {
        return currentPoint;
    }
    public void setCurrentPoint(char currentPoint) {
        this.currentPoint = currentPoint;
    }
    public int getFreeTime() {
        return freeTime;
    }
    public void setFreeTime(int freeTime) {
        this.freeTime = freeTime;
    }
    public int getTotalEarnings() {
        return totalEarnings;
    }
    public void setTotalEarnings(int totalEarnings) {
        this.totalEarnings = totalEarnings;
    }

    @Override
    public String toString() {
        return "Taxi Id :"+taxiId+
                "\nCurrent Point :"+currentPoint+
                "\nFree Time :"+freeTime+
                "\nTotal Earnings :"+totalEarnings;
    }

}
