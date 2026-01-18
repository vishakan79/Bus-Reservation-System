import java.util.*;
public class BookingSystem {
    private List<Customer> customers = new ArrayList<>();
    private List<Bus> Buses= new ArrayList<>();
    private List<Ticket> tickets = new ArrayList<>();
    int customerId=1;
    int ticketId =1;
    Customer currentCustomer;
   public  BookingSystem (){
        Buses.add( new Bus(1,"AC","Seater",10) );
        Buses.add(new Bus(2,"NON -AC","Sleeper",10));
    }
    public void Signup(Scanner sc){
        System.out.println("Enter the name :");
        String name = sc.nextLine();
        System.out.println("Enter the passward :");
        String password =sc.nextLine();
        for(Customer customer : customers){
            if(customer.getCustomerId() ==1 && customer.getName() == name && customer.getPassword().equals(password)){
                System.out.println("Already the account will be Created");
                return;
            }
        }
        customers.add(new Customer(customerId++,name,password));
        System.out.println("New Account Created Successfully");
    }
    public void login(Scanner sc){
        System.out.println("Enter the name :");
        String name = sc.nextLine();
        System.out.println("Enter the password :");
        String password = sc.nextLine();
        for(Customer customer : customers){
            if(customer.getName().equals(name) && customer.getPassword().equals(password)){
                currentCustomer =customer;
                System.out.println("Welcome : " + customer.getCustomerId() +"." + customer.getName());
                return;
            }
        }
        System.out.println("Invalid the account, Go to Signup ,OtherWise Check the UserName and PassWord");
    }
    public void showBuses(){
       for(Bus bus : Buses){
           System.out.println(bus);
       }
    }
    public void BookTicket(Scanner sc){
       if(currentCustomer == null){
           System.out.println("Go to Login First");
           return;
       }
       showBuses();
        System.out.println("Enter the busId :");
        int busId = sc.nextInt();
        Bus selectedBus = null;
        for(Bus bus : Buses){
            if(bus.getBusId() ==busId){
                selectedBus = bus;
            }
        }
        if(selectedBus == null){
            System.out.println("Invalid the Buses !");
            return;
        }
        selectedBus.ShowAvaibleSeat();
        System.out.println("Enter the seat Count :");
        int BookingSelectcount = sc.nextInt();
        if(BookingSelectcount > selectedBus.aviableSeatCount()){
            System.out.println("Not Enough of Seats ");
            return;
        }
        double fare =(selectedBus.getBusType().equals("AC"))?1000:500;
        if(selectedBus.getSeatType().equals("Sleeper")) fare+=500;
        fare*=BookingSelectcount;
        Ticket ticket = new Ticket(ticketId++,selectedBus,fare,currentCustomer.getCustomerId());
        selectedBus.ShowAvaibleSeat();

        for(int i=0;i<BookingSelectcount;i++){
            System.out.println("Enter the seatNumber :");
            int seat = sc.nextInt()-1;
            if(!selectedBus.bookSet(seat)){
                System.out.println("Seat Already Booked");
                return;
            }
            ticket.addSeat(seat+1);
        }
        tickets.add(ticket);
        System.out.println("Ticket booking successfully ");
        System.out.println(ticket);


    }
    public void viewDetails(){
       for(Ticket ticket :tickets){
           if(ticket.getCustomerId() == currentCustomer.getCustomerId()){
               System.out.println(ticket);
           }
       }
    }

    public static void main(String[] args) {
        BookingSystem system = new BookingSystem();
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n1.SignUp 2.Login 3.ShowBus 4.Book 5.ViewTicket 6.Exit");
            int ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {
                case 1 -> system.Signup(sc);
                case 2 -> system.login(sc);
                case 3 -> system.showBuses();
                case 4 -> system.BookTicket(sc);
                case 5 -> system.viewDetails();
                case 6 -> System.exit(0);
            }
        }

    }
}
