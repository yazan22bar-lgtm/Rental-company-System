public class Motorcycel extends Vehicle {
    private int engincc;

    public Motorcycel()
    {}
    public Motorcycel(String plateNo, String brand, int model, int dailyRate, boolean available, int engincc) {
        super(plateNo, brand, model, dailyRate, available);
        setEngincc(engincc);
    }

    public int getEngincc() {
        return engincc;
    }

    public void setEngincc(int engincc) {
       if( engincc > 0 )
            this.engincc = engincc;
       else
           System.out.println("rejcted by engin");
    }

    @Override
    public String toString() {
        return super.toString() + "Engin " +engincc ;
    }
}
