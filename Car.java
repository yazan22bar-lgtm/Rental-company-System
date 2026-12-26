public class Car extends Vehicle {
    private int seats;
    private int transmission;

    public Car()
    {}

    public Car(String plateNo, String brand, int model, int dailyRate, boolean available ,int seats , int transmission ) {
        super(plateNo, brand, model, dailyRate, available);
        setSeats(seats);
        setTransmission(transmission);

    }

    public int getSeats() {
        return seats;
    }

    public int getTransmission() {
        return transmission;
    }

    public void setSeats(int seats) {
        if(seats > 0 )
             this.seats = seats;
        else
            System.out.println("rejcted by number of seets");
    }


    public void setTransmission(int transmission) {
        if( transmission > 0  )// Al lest the transmission stats from zero ( جير ) .
            this.transmission = transmission;
        else
            System.out.println("rejcted by transmition");
    }

    @Override
    public String toString() {
        return super.toString() + " seats = " + seats + " transmission = " + transmission ;
    }
}
