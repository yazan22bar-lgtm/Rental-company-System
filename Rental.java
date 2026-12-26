import java.time.*;
public class Rental {
    private  String  rentalId;
    Customer customer;
    Vehicle vehicle;
    private LocalDate startDate;// from https://docs.oracle.com/javase/8/docs/api/java/time/package-summary.html.
    private int days;
    private static int counter_rental = 0;
    private boolean returned;

    public static String  countinRentalid()
    {
        counter_rental++;
        // Chicking the figure of the number to know where we should add
        if( counter_rental < 10  )
            return "R000"+counter_rental;
        else if ( counter_rental < 100 )
            return "R00" + counter_rental;
        else if ( counter_rental < 1000 )
            return "R0" + counter_rental;

        return "R" + counter_rental;
    }

    public Rental() {
        this.rentalId =  countinRentalid();
        this.startDate = LocalDate.now();
    }

    public Rental(Customer customer, Vehicle vehicle,  int days, boolean returned) {
        this();
        this.customer = customer;
        this.vehicle = vehicle;
        setDays(days); // Becaus we need to retured the ckecked value for the days we called the seter of the days.
        this.returned = returned;
    }

    public int calculateCoast()
    {
        return days * vehicle.getDailyRate() ;// We get the daily rate from the supper clase .
    }

    public void setRentalId(String rentalId) {
        this.rentalId = rentalId;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public void setDays(int days) {
        if( days >= 1 && days <= 30  )
           this.days = days;

        else
            System.out.println("Invalid input by day");

    }

    public static void setCounter_rental(int counter_rental) {
        Rental.counter_rental = counter_rental;
    }

    public void setReturned(boolean returned) {
        this.returned = returned;
    }

    public  String getRentalId() {
        return rentalId;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public int getDays() {
        return days;
    }

    public static int getCounter_rental() {
        return counter_rental;
    }

    public boolean isReturned() {
        return returned;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public void setVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
    }

    @Override
    public String toString() {
        return "Rental{" + "customer=" + customer + ", vehicle=" + vehicle + ", startDate=" + startDate + ", days=" + days + ", returned=" + returned + calculateCoast() + '}';
    }
}
