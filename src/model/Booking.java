package model;

public class Booking {
    private static int counter = 1;

    private int bookingId;
    private int customerId;
    private int taxiId;
    private char pickUpPoint;
    private char dropOffPoint;
    private int pickUpTime;
    private int dropOffTime;
    private int distance;
    private int earnings;

    public Booking(int customerId,int taxiId,char pickUpPoint,char dropOffPoint,int pickUpTime
            ,int dropOffTime,int distance,int earnings){
        this.bookingId = counter++;
        this.customerId = customerId;
        this.taxiId = taxiId;
        this.pickUpPoint = pickUpPoint;
        this.dropOffPoint = dropOffPoint;
        this.pickUpTime = pickUpTime;
        this.dropOffTime = dropOffTime;
        this.distance = distance;
        this.earnings = earnings;
    }
    public int getTaxiId() {
        return taxiId;
    }
    @Override
    public String toString() {
        return "\nBooking Id : "+bookingId+"\nCustomer Id : "+customerId+
                "\nTaxi Id : "+taxiId+"\nPickUpPoint : "+pickUpPoint +
                "\nDropOffPoint : "+dropOffPoint+"\nPickUpTime : "+pickUpTime+
                "\nDropOffPoint : "+dropOffTime+"\nDistance : "+distance +"Km"
                +"\nEarnings : $ "+earnings;
    }
}
