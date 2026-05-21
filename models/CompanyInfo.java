package bd.edu.seu.finalproject.models;

public class CompanyInfo {
    private String name;
    private String email;
    private String phone;
    private String address;

    public CompanyInfo( String name, String email, String phone, String address) {

        this.name = name;
        this.email = email;
        this.phone = phone;
        this.address = address;
    }

    public void setName(String name) { this.name = name; }
    public void setEmail(String email) { this.email = email; }
    public void setPhone(String phone) { this.phone = phone; }
    public void setAddress(String address) { this.address = address; }

    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public String getAddress() { return address; }
}
