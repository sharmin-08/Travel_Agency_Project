package bd.edu.seu.finalproject.models;

public class BookingInfo {
    private String email;
    private int packageId;
    private String packageName;
    private String date;
    private double price;
    private int person;
    private int acCount;

    public BookingInfo(String email, int packageId, String packageName,
                       String date, double price, int person, int acCount) {
        this.email = email;
        this.packageId = packageId;
        this.packageName = packageName;
        this.date = date;
        this.price = price;
        this.person = person;
        this.acCount = acCount;
    }

    public String getEmail() { return email; }
    public int getPackageId() { return packageId; }
    public String getPackageName() { return packageName; }
    public String getDate() { return date; }
    public double getPrice() { return price; }
    public int getPerson() { return person; }
    public int getAcCount() { return acCount; }
}
