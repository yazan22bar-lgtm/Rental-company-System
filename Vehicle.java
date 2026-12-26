public class Vehicle {
    private String plateNo;
    private String brand;
    private int model;
    private  int dailyRate;
    private boolean available;

    public Vehicle() {
    }

    public Vehicle(String plateNo, String brand, int model, int dailyRate, boolean available) {
       setPlateNo(plateNo);
        this.brand = brand;
        setModel(model);
        setDailyRate(dailyRate);
        this.available = available;
    }

    public String getPlateNo() {
        return plateNo;
    }

    public void setPlateNo(String plateNo) {
        if(plateNo.isEmpty())
            System.out.println("rejcted by palte number");


        else
            this.plateNo = plateNo;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public int getModel() {
        return model;
    }

    public void setModel(int model) {
        if(model > 1800 )
            this.model = model;
        else
            System.out.println("rejcted by model");

    }

    public int getDailyRate() {
        return dailyRate;
    }

    public void setDailyRate(int dailyRate) {
        if(dailyRate > 0 )
            this.dailyRate = dailyRate;
        else
            System.out.println("rejcted");
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public String toString() {
        return "plate number = " + plateNo + " brand = " + brand + " model "  + model + " daily Rate " + dailyRate +" available";
    }
}
