import java.util.Arrays;

public class Bus {
    private int busId;
    private String BusType;
    private String SeatType;
    private boolean[] seats;
    public Bus(int busId,String BusType,String SeatType,int totalseat){
        this.busId =busId;
        this.BusType=BusType;
        this.SeatType =SeatType;
        this.seats = new boolean[totalseat];
    }

    public int getBusId() {
        return busId;
    }

    public void setBusId(int busId) {
        this.busId = busId;
    }

    public String getBusType() {
        return BusType;
    }

    public void setBusType(String busType) {
        BusType = busType;
    }

    public String getSeatType() {
        return SeatType;
    }

    public void setSeatType(String seatType) {
        SeatType = seatType;
    }

    public boolean[] getSeats() {
        return seats;
    }

    @Override
    public String toString() {
        return "Bus{" +
                "busId=" + busId +
                ", BusType='" + BusType + '\'' +
                ", SeatType='" + SeatType + '\'' +
                ", seats=" + Arrays.toString(seats) +
                '}';
    }
    public int aviableSeatCount(){
        int count =0;
        for(boolean Seat : seats){
            if(!Seat) count++;
        }
        return count;
    }
    public void ShowAvaibleSeat(){
        System.out.println("Aviable Seats :");
        for(int i=0;i<seats.length;i++){
            if(!seats[i]){
                System.out.print((i+1)+" ");
            }
            System.out.println();
        }
    }
    public void canalSeat(int seat){
        if(seat >=0 || seat <seats.length){
            seats[seat] =false;
        }
    }
    public boolean bookSet(int seat){
        if(seat <0 || seat >seats.length) return false;
        if(seats[seat] ) return false;
        seats[seat]= true;
        return true;
    }
}
