import java.util.ArrayList;

public class RentalComany {
    String name;
    ArrayList<Vehicle> vehicles = new ArrayList<>();
    ArrayList<Customer> customers = new ArrayList<>();
    ArrayList<Rental> rentals = new ArrayList<>();


    public RentalComany() {
    }

    public RentalComany(String name, ArrayList<Vehicle> vehicles, ArrayList<Customer> customers, ArrayList<Rental> rentals) {
        this.name = name;
        this.vehicles = vehicles;
        this.customers = customers;
        this.rentals = rentals;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public ArrayList<Vehicle> getVehicles() {
        return vehicles;
    }

    public void addvhiechel(Vehicle vehicle) {
        if (vehicle.isAvailable() == false) {
            System.out.println("A vehcile that is rnted out can not be rented again  until is retured ");
            return;
        }
        if ( searchvehicle(vehicle.getPlateNo()) != null) {
            System.out.println("rejected: duplicate plate number");
            return; // this means that there is a vhicel has the same plate munber.
        }

        vehicles.add(vehicle);
    }

    public void addCustomor(Customer customer) {
        customers.add(customer);
    }

    private int checkNumberofrentals(Customer customer) {
        int counter = 0;
        for (Rental r : rentals) {
            if (!r.isReturned() && r.getCustomer().getCustomerId().equalsIgnoreCase(customer.getCustomerId())) {
                counter++;
            }
        }

        return counter;
    }

    public void addRentals(Rental rental) {
        if (checkNumberofrentals(rental.getCustomer()) < 2) {
            rentals.add(rental);
        }
    }

    public Vehicle searchvehicle(String palateNo) {
        for (Vehicle v : vehicles) {
            if (v.getPlateNo() != null && v.getPlateNo().equalsIgnoreCase(palateNo)) {
                return v;
            }
        }
        return null;
    }

    public Vehicle searchvehicle(String brand, int model) {

        for (Vehicle v : vehicles) {
            if (v.getModel() == model && v.getBrand().equalsIgnoreCase(brand)) {
                return v;
            }
        }
        return null;
    }

    public Customer searchCustomer(String customerId) {
        for (Customer c : customers) {
            if (c.getCustomerId().equalsIgnoreCase(customerId)) {
                return c;
            }
        }

        return null;
    }
    public Rental searchRental(String rentalId) {
        if (rentalId == null) {
            return null;
        }
        for (Rental r : rentals) {
            if (r.getRentalId() != null && r.getRentalId().equalsIgnoreCase(rentalId)) {
                return r;
            }
        }
        return null;
    }


    public void listVhicel() {
        if (vehicles.isEmpty()) {
            System.out.println("No vehicle ");
            return;
        }

        for (Vehicle v : vehicles) {
            System.out.println(v);
        }
    }

    public void listCustomer() {
        for (Customer c : customers) {
            System.out.println(c);
        }
    }

    public void listRental() {
        for (Rental r : rentals) {
            System.out.println(r);
        }
    }

    public void rentaVhicle(String customerId, String palteNo, int days) {
        Customer customer = searchCustomer(customerId);
        Vehicle vehicle = searchvehicle(palteNo);
        if (customer == null || vehicle == null) {
            System.out.println("Customer or vehicle not found.");
            return;
        }

        if ( vehicle.isAvailable() == false) {
            System.out.println(" Vehicle is not available.");
            return;
        }

        if (checkNumberofrentals(customer) >= 2) {
            System.out.println("Customer reached max active rentals.");
            return;
        }

        vehicle.setAvailable(false);
        Rental rental = new Rental(customer, vehicle, days, false);
        rentals.add(rental);

        System.out.println("Renta " + rental.getRentalId() + " confirmed " + " : " + vehicle.getBrand() +" for " + customer.getName() + " " +rental.getDays() + " days " + " , " + rental.calculateCoast() + " RM " );
    }

    public void returndVehicel(String rentId) {
        Rental rental = searchRental(rentId);

        if (rental == null) {
            System.out.println("Rental not found.");
            return;
        }

        if (!rental.isReturned()) {
            rental.setReturned(true);

            if (rental.getVehicle() != null) {
                Vehicle v = searchvehicle(rental.getVehicle().getPlateNo());
                if (v != null) {
                    v.setAvailable(true);
                }
                rental.getVehicle().setAvailable(true);
            }

            System.out.println("Vehicle returned successfully.");
        } else {
            System.out.println("Rental is already returned.");
        }
    }

    public void printRevenue() {
        int sum = 0;
        for (Rental r : rentals) {
            sum += r.calculateCoast();
        }
        System.out.println("The total is " + sum);
    }

    public void printRentedOut() {
        for (Rental r : rentals) {
            if (!r.isReturned()) {
                System.out.println(r);
            }
        }

    }

    public void listAvalibal() {
        int count = 0;
        for (Vehicle v : vehicles) {
            if (v.isAvailable()) {
                System.out.println(v);
                count++;
            }
        }

        if (count == 0) {
            System.out.println("No available vehicles");
        }
    }

    public void listActiveRents()
    {
        if( rentals.isEmpty() ) {
            System.out.println("No active rentals ");
            return;
        }
        for( Rental r : rentals)
        {
            if(!r.isReturned())
                System.out.println(r);
        }
    }

    @Override
    public String toString() {
        return "RentalComany{" + rentals + '}';
    }
}
