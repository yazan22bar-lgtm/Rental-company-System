import java.util.*;

public class Main {

    // after I find an error that if I rent a valid vehicle with valid id the program prints as they are null so after thinking I mad the object statis that
    // print a valid input.

    static RentalComany sharedRentalComany = new RentalComany();

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int choice;

        while (true) {
            System.out.println("===== RentWheels =====");
            System.out.println("1. Vehicles  2. Customers  3. Rentals  4. Reports  0. Exit");

            while (!scan.hasNextInt()) {// i have learn the baisic  from https://youtu.be/csVbwrxJyss?si=Ae8XibtsY2cTr_MF  and build on it
                scan.next();
                System.out.println("Invalid input, enter a number from 0 to 4");
            }
            choice = scan.nextInt();

            switch (choice) {
                case 0:
                    System.out.println("Exiting");
                    scan.close();
                    return;

                case 1:
                    VehicleMinue();
                    break;

                case 2:
                    CustomerMinue();
                    break;

                case 3:
                    RentalMinue();
                    break;

                case 4:
                    ReportMinue();
                    break;

                default:
                    System.out.println("invalid input, you should enter from 0 to 4");
                    break;
            }
        }
    }

    public static void VehicleMinue() {
        Scanner VehicleMinueScan = new Scanner(System.in);
        RentalComany rental = sharedRentalComany;
        int VehicleMinueChoice;
        String brand;
        String plateNo;
        int dailyRate;
        int model;
        int seats;
        int tran;
        int engin;

        while (true) {
            System.out.println("--- Vehicles ---");
            System.out.println("1. Add car 2. Add motorcycle 3. List all 4. List available 5. Search by plate 6. Search by brand and midel 0. Back");

            while (!VehicleMinueScan.hasNextInt()) {
                VehicleMinueScan.next();
                System.out.println("Invalid input, enter a number from 0 to 6");
            }
            VehicleMinueChoice = VehicleMinueScan.nextInt();

            System.out.println("Choose " + VehicleMinueChoice);

            switch (VehicleMinueChoice) {
                case 0:
                    System.out.print("Going back to minue");
                    return;

                case 1:
                    Car car = new Car();
                    VehicleMinueScan.nextLine(); // to clean the buffer.

                    System.out.println("Brand ");
                    brand = VehicleMinueScan.nextLine();

                    System.out.println("Plate number ");
                    plateNo = VehicleMinueScan.nextLine();

                    System.out.println("Daily rate ");
                    while (!VehicleMinueScan.hasNextInt()) {
                        VehicleMinueScan.next();
                        System.out.println("Invalid input, enter Daily rate again");
                    }
                    dailyRate = VehicleMinueScan.nextInt();

                    System.out.println("Model ");
                    while (!VehicleMinueScan.hasNextInt()) {
                        VehicleMinueScan.next();
                        System.out.println("Invalid input, enter Model again");
                    }
                    model = VehicleMinueScan.nextInt();

                    System.out.println("Number of Seats ");
                    while (!VehicleMinueScan.hasNextInt()) {
                        VehicleMinueScan.next();
                        System.out.println("Invalid input, enter Seats again");
                    }
                    seats = VehicleMinueScan.nextInt();

                    System.out.println("Transmitioin ");
                    while (!VehicleMinueScan.hasNextInt()) {
                        VehicleMinueScan.next();
                        System.out.println("Invalid input, enter Transmission again");
                    }
                    tran = VehicleMinueScan.nextInt();

                    car.setPlateNo(plateNo);
                    car.setBrand(brand);
                    car.setModel(model);
                    car.setDailyRate(dailyRate);
                    car.setAvailable(true);
                    car.setSeats(seats);
                    car.setTransmission(tran);

                    // Now we need to add the inputs
                    rental.addvhiechel(car);
                    break;

                case 2:
                    Motorcycel motorcycel = new Motorcycel();
                    VehicleMinueScan.nextLine(); // to clean the buffer.

                    System.out.println("Brand ");
                    brand = VehicleMinueScan.nextLine();

                    System.out.println("Plate number ");
                    plateNo = VehicleMinueScan.nextLine();

                    System.out.println("Daily rate ");
                    while (!VehicleMinueScan.hasNextInt()) {
                        VehicleMinueScan.next();
                        System.out.println("Invalid input, enter Daily rate again");
                    }
                    dailyRate = VehicleMinueScan.nextInt();

                    System.out.println("Model ");
                    while (!VehicleMinueScan.hasNextInt()) {
                        VehicleMinueScan.next();
                        System.out.println("Invalid input, enter Model again");
                    }
                    model = VehicleMinueScan.nextInt();

                    System.out.println("Emgin ");
                    while (!VehicleMinueScan.hasNextInt()) {
                        VehicleMinueScan.next();
                        System.out.println("Invalid input, enter Engine again");
                    }
                    engin = VehicleMinueScan.nextInt();

                    motorcycel.setPlateNo(plateNo);
                    motorcycel.setBrand(brand);
                    motorcycel.setModel(model);
                    motorcycel.setDailyRate(dailyRate);
                    motorcycel.setAvailable(true);
                    motorcycel.setEngincc(engin);

                    // Now we need to add the inputs
                    rental.addvhiechel(motorcycel);
                    break;

                case 3:
                    rental.listVhicel();
                    break;

                case 4:
                    rental.listAvalibal();
                    break;

                case 5:
                    String plate;

                    System.out.println("Enter the plate number");
                    VehicleMinueScan.nextLine(); // to clean the buffer
                    plate = VehicleMinueScan.nextLine();

                    while (plate.isEmpty()) {
                        System.out.println("Invalid input , Enter the input again :");
                        plate = VehicleMinueScan.nextLine();
                    }

                    Vehicle found = rental.searchvehicle(plate);

                    if (found == null)
                        System.out.println("No vihcle found");
                    else
                        System.out.println(found);

                    break;

                case 6:
                    int modelSearch;
                    String brandSearch;

                    VehicleMinueScan.nextLine();

                    System.out.println("Enter the Brand name ");
                    brandSearch = VehicleMinueScan.nextLine();

                    System.out.println("Enter the model date ");
                    while (!VehicleMinueScan.hasNextInt()) {
                        VehicleMinueScan.next();
                        System.out.println("Invalid input, enter Model again");
                    }
                    modelSearch = VehicleMinueScan.nextInt();

                    Vehicle found2 = rental.searchvehicle(brandSearch, modelSearch);

                    if (found2 == null )
                        System.out.println("Not found");
                    else
                        System.out.println(found2);

                    break;

                default:
                    System.out.println("invalid input");
            }
        }
    }

    public static void CustomerMinue() {
        Scanner CustomerSacan = new Scanner(System.in);
        RentalComany rentalComany = sharedRentalComany;
        String name;
        int phoneNumber;
        int lincesNumber;
        int choice;

        System.out.println("---Customer---");

        while (true) {
            // get input and setter
            System.out.println("1. Register 2. list all 3. Search by ID 0. Back");
            System.out.println("Choose");

            while (!CustomerSacan.hasNextInt()) {
                CustomerSacan.next();
                System.out.println("Invalid input, enter a number from 0 to 3");
            }
            choice = CustomerSacan.nextInt();

            switch (choice) {
                case 0:
                    System.out.println("Going home");
                    return;

                case 1:
                    Customer customer = new Customer();

                    System.out.println("Enter the name");
                    CustomerSacan.nextLine(); // clean buffer after nextInt
                    while (true) {
                        name = CustomerSacan.nextLine();

                        if (name.isEmpty())
                            System.out.println("The name cant be emty , enter the name again");

                        if (!name.isEmpty())
                            break;
                    }

                    System.out.println("Enter the phone number ");
                    while (!CustomerSacan.hasNextInt()) {
                        CustomerSacan.next();
                        System.out.println("Invalid phone number, enter again");
                    }
                    phoneNumber = CustomerSacan.nextInt();

                    System.out.println("Enter the linces number ");
                    while (!CustomerSacan.hasNextInt()) {
                        CustomerSacan.next();
                        System.out.println("Invalid licence number, enter again");
                    }
                    lincesNumber = CustomerSacan.nextInt();

                    customer.setName(name);
                    customer.setPhone(phoneNumber);
                    customer.setLicenceNo(lincesNumber);

                    // adding
                    rentalComany.addCustomor(customer);
                    System.out.println("Your ID is  " + customer.getCustomerId());
                    break;

                case 2:
                    rentalComany.listCustomer();
                    break;

                case 3:
                    String ID;
                    System.out.println("Enter the ID ");
                    CustomerSacan.nextLine(); // clean buffer after nextInt

                    while (true) {
                        ID = CustomerSacan.nextLine();

                        if (ID.isEmpty())
                            System.out.println("Empty input , Enter again");

                        if (!ID.isEmpty())
                            break;
                    }

                    Customer found = rentalComany.searchCustomer(ID);

                    if (found == null)
                        System.out.println("No customer found ");
                    else
                        System.out.println(found);

                    break;
            }
        }
    }

    public static void RentalMinue() {
        Scanner RentalMinuescan = new Scanner(System.in);
        RentalComany rentalComany = sharedRentalComany;
        int choice;

        System.out.println("--- Rentals ---");

        while (true) {
            System.out.println("1. Rent a vehicle 2. return a vehicle 3. list active rentals 0. Back");
            System.out.println("Choose ");

            // To avoid infinite loop.
            while (!RentalMinuescan.hasNextInt()) {
                RentalMinuescan.next();
                System.out.println("Invalid input, Enter the value again from 0 to 3 ");
            }
            choice = RentalMinuescan.nextInt();

            switch (choice) {
                case 0:
                    System.out.println("Going home");
                    return;

                case 1:
                    String ID;
                    String palteNumber;
                    int days;

                    System.out.println("Enter the ID number ");
                    RentalMinuescan.nextLine();
                    ID = RentalMinuescan.nextLine();
                    while (ID.isEmpty()) {
                        System.out.println("Invalid input , Enter the input again :");
                        ID = RentalMinuescan.nextLine();
                    }

                    System.out.println("Enter the plate number ");
                    palteNumber = RentalMinuescan.nextLine();
                    while (palteNumber.isEmpty()) {
                        System.out.println("Invalid input , Enter the input again :");
                        palteNumber = RentalMinuescan.nextLine();
                    }

                    System.out.println("Enter the number of days :");
                    while (!RentalMinuescan.hasNextInt()) {
                        RentalMinuescan.next();
                        System.out.println("Invalid input, enter days again");
                    }
                    days = RentalMinuescan.nextInt();
                    while (days < 0 || days > 30) {
                        System.out.println("Ivalid input , days must be 0 to 30 , enter again ");
                        while (!RentalMinuescan.hasNextInt()) {
                            RentalMinuescan.next();
                            System.out.println("Invalid input, enter days again");
                        }
                        days = RentalMinuescan.nextInt();
                    }
                    
                    rentalComany.rentaVhicle(ID, palteNumber, days);
                    break;

                case 2:
                    RentalComany rentalComany1 = new RentalComany();
                    String rentID;
                    System.out.println("Enter your rent ID to return ");
                    RentalMinuescan.nextLine();
                    rentID = RentalMinuescan.nextLine();
                    while (rentID.isEmpty()) {
                        System.out.println("Invalid input , Enter the input again :");
                        rentID = RentalMinuescan.nextLine();
                    }
                    rentalComany.returndVehicel(rentID);
                    break;

                case 3:
                    rentalComany.listActiveRents();
                    break;

                default:
                    System.out.println("Invalid choice");
                    break;
            }
        }
    }

    public static void ReportMinue() {
        Scanner reportScan = new Scanner(System.in);
        RentalComany rentalComany = sharedRentalComany;
        int choice;
        System.out.println("--- Reports --- ");

        while (true) {
            System.out.println(" 1. Total revenue 2. Vehicles currently returned out 0. Back ");
            System.out.println("Choose");
            while (!reportScan.hasNextInt()) {
                reportScan.next();
                System.out.println("Invalid input, Enter the value again from 0 to 2 ");
            }
            choice = reportScan.nextInt();

            switch (choice) {
                case 0:
                    System.out.println("Going home  ");
                    return;
                case 1:
                    rentalComany.printRevenue();
                    break;
                case 2:
                    rentalComany.printRentedOut();
                    break;

                default:
                    System.out.println("Invalid input, Enter the value again from 0 to 2 ");
                    break;
            }
        }
    }
}