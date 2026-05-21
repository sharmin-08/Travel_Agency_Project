package bd.edu.seu.finalproject.models;

public class Customer {

    private String name;
    private String email;
    private String phone;
    private String address;
    private String nid;


    public Customer(String name, String email, String phone,
                    String address, String nid) {
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.address = address;
        this.nid = nid;

    }

    // Getter & Setter
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getNid() {
        return nid;
    }

    public void setNid(String nid) {
        this.nid = nid;
    }


}
