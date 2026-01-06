package clinic;

public class Owner {

    private int id;
    private String fullName;
    private String phone;
    private String address;
    private int visitCount;

    public Owner(int id, String fullName, String phone, String address, int visitCount) {
        setId(id);
        setFullName(fullName);
        setPhone(phone);
        setAddress(address);
        setVisitCount(visitCount);
    }

    // Getters
    public int getId() { return id; }
    public String getFullName() { return fullName; }
    public String getPhone() { return phone; }
    public String getAddress() { return address; }
    public int getVisitCount() { return visitCount; }

    // Setters with validation
    public void setId(int id) { this.id = id > 0 ? id : 0; }
    public void setFullName(String fullName)
    { this.fullName = (fullName != null && !fullName.trim().isEmpty()) ? fullName : "Unknown"; }
    public void setPhone(String phone)
    { this.phone = (phone != null && phone.length() >= 10) ? phone : "N/A"; }
    public void setAddress(String address)
    { this.address = (address != null) ? address : "N/A"; }
    public void setVisitCount(int visitCount)
    { this.visitCount = visitCount >= 0 ? visitCount : 0; }

    public boolean isRegular() { return visitCount >= 2; }

    @Override
    public String toString() {
        return "Owner{id=" + id +
                ", fullName='" + fullName + '\'' +
                ", phone='" + phone + '\'' +
                ", address='" + address + '\'' +
                ", visitCount=" + visitCount +
                ", status=" + (isRegular() ? "Regular" : "Irregular") +
                '}';
    }
}

