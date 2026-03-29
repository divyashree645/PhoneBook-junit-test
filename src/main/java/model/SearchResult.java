package model;

public class SearchResult {

    private int empId;
    private String firstName;
    private String lastName;
    private String phone;
    private String department;
    private String country;

    // Constructor
    public SearchResult(int empId, String firstName, String lastName,
                        String phone, String department) {
        this.empId = empId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.phone = phone;
        this.department = department;
        this.country = country;
    }

    // Getters
    public int getEmpId() {
        return empId;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public String getPhone() {
        return phone;
    }

    public String getDepartment() {
        return department;
    }

    public String getCountry() {
        return country;
    }

    // Setter for phone (used in formatting)
    public void setPhone(String phone) {
        this.phone = phone;
    }
}