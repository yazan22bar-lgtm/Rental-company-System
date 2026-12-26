public class Customer {
    private static int counter = 0;
    private String customerId;
    private String name;
    private int phone;
    private int licenceNo;

    private static String connectingnum() {
        counter++;
        if (counter < 10)
            return "C00" + counter;

        else if (counter < 100)
            return "C0" + counter;

        return "C" + counter;
    }

    public Customer() {
        this.customerId = connectingnum();
    }

    public Customer(String name, int phone, int licenceNo) {
        this();
        setPhone(phone);
        setLicenceNo(licenceNo);
        setName(name);

    }


    public String getCustomerId() {
        return customerId;
    }

    public String getName() {
        return name;
    }

    public int getPhone() {
        return phone;
    }

    public int getLicenceNo() {
        return licenceNo;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPhone(int phone) {
        if( phone > 0 )
            this.phone = phone;
        else
            System.out.println("rejcted");
    }

    public void setLicenceNo(int licenceNo) {
        if( licenceNo > 0 )
            this.licenceNo = licenceNo;
        else
            System.out.println("rejcted");
    }


    @Override
    public String toString() {
        return "customer ID " + customerId + " name " + name + " phone " + phone + " licence number " + licenceNo;
    }


}
