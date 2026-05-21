package bd.edu.seu.finalproject.models;

public class TravelPackage {

    private int id;
    private String packageName;
    private String destination;
    private int duration;
    private double price;
    private int maxPerson;
    private String transportation;


    public TravelPackage() {
    }

    // Constructor without id (for insert)
    public TravelPackage(String packageName, String destination, int duration,
                         double price, int maxPerson, String transportation) {
        this.packageName = packageName;
        this.destination = destination;
        this.duration = duration;
        this.price = price;
        this.maxPerson = maxPerson;
        this.transportation = transportation;
    }

    // Constructor with id
    public TravelPackage(int id, String packageName, String destination, int duration,
                         double price, int maxPerson, String transportation) {
        this.id = id;
        this.packageName = packageName;
        this.destination = destination;
        this.duration = duration;
        this.price = price;
        this.maxPerson = maxPerson;
        this.transportation = transportation;
    }


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getPackageName() {
        return packageName;
    }

    public void setPackageName(String packageName) {
        this.packageName = packageName;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        this.duration = duration;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getMaxPerson() {
        return maxPerson;
    }

    public void setMaxPerson(int maxPerson) {
        this.maxPerson = maxPerson;
    }

    public String getTransportation() {
        return transportation;
    }

    public void setTransportation(String transportation) {
        this.transportation = transportation;
    }

}
