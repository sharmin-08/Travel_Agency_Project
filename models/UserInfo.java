package bd.edu.seu.finalproject.models;

public class UserInfo {

    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private String nid;
    private String address;
    private String contact;


    public UserInfo(String firstName, String lastName, String email,
                    String phone, String nid, String address, String contact) {

        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phone = phone;
        this.nid = nid;
        this.address = address;
        this.contact = contact;
    }

    // Getters
    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public String getNid() {
        return nid;
    }

    public String getAddress() {
        return address;
    }

    public String getContact() {
        return contact;
    }

    // Setters
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setNid(String nid) {
        this.nid = nid;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

}
