package util;

import model.Booking;
import model.Taxi;
import java.util.ArrayList;
import java.util.List;

public class DataStorage {
    public static List<Taxi> taxiList = new ArrayList<Taxi>();
    public static List<Booking> bookingList = new ArrayList<Booking>();
    static{
        for(int i=1;i<=4;i++){
            taxiList.add(new Taxi(i));
        }
    }

}
