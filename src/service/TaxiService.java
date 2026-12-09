package service;

import model.Booking;
import model.Taxi;
import util.DataStorage;

public class TaxiService {
    private int calculateDistance(char pickUp,char dropOff){
        return Math.abs(pickUp-dropOff)*15;
    }
    private int calculateFare(int distance){
        return 100+((distance-5)*10);
    }
    private int calculateDropOffTime(char pickUp,char dropOff,int pickUpTime){
        return pickUpTime+Math.abs(dropOff-pickUp);
    }
    private Taxi findTaxi(char pickUpPoint,int pickUpTime){
        Taxi selectedTaxi = null;
        int minDistance = Integer.MAX_VALUE;
        for(Taxi taxi : DataStorage.taxiList){
            if(taxi.getFreeTime() <=  pickUpTime){
                int distance = Math.abs(pickUpPoint-taxi.getFreeTime());
                if(selectedTaxi == null){
                    selectedTaxi = taxi;
                    minDistance = distance;
                }
                else{
                    if(distance < minDistance){
                        selectedTaxi = taxi;
                        minDistance = distance;
                    }
                    else if(distance == minDistance && taxi.getTotalEarnings() < selectedTaxi.getTotalEarnings()){
                        selectedTaxi = taxi;
                    }
                }
            }
        }
        return selectedTaxi;
    }
    public void bookTaxi(int customerId,char pickUpPoint,char dropOffPoint,int pickUpTime){
        Taxi taxi = findTaxi(pickUpPoint,pickUpTime);
        if(taxi==null){
            System.out.println("No taxi available");
            return;
        }
        int distance = calculateDistance(pickUpPoint,dropOffPoint);
        int fare = calculateFare(distance);
        int dropTime = calculateDropOffTime(pickUpPoint,dropOffPoint,pickUpTime);

        Booking booking = new Booking(customerId, taxi.getTaxiId(),pickUpPoint,dropOffPoint,pickUpTime,dropTime,distance,fare);
        DataStorage.bookingList.add(booking);
        taxi.setCurrentPoint(dropOffPoint);
        taxi.setFreeTime(dropTime);
        taxi.setTotalEarnings(taxi.getTotalEarnings() + fare);

        System.out.println("\nTaxi Booked Successfully");
        System.out.println("---------------------------------");
        System.out.println("Taxi Id : "+taxi.getTaxiId());
        System.out.println("Fare : "+fare);
        System.out.println("Drop Time : "+dropTime);

    }
    public void displayTaxiDetails(){
        System.out.println("=========Taxi Details=========");
        for(Taxi taxi : DataStorage.taxiList){
            System.out.println(taxi);
            System.out.println("--------------------------");
        }
        System.out.println();
    }

    public void displayBookingDetails(){
        System.out.println("=========Booking Details=========");
        if(DataStorage.bookingList.isEmpty()){
            System.out.println("No booking available");
        }
        else{
            for(Booking booking : DataStorage.bookingList){
                System.out.println(booking);
                System.out.println("----------------------------");
            }
        }
    }

}
