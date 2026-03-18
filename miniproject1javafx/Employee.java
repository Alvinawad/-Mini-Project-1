package com.example.miniproject1javafx;

public class Employee {

    private String name;
    private String id;
    private String email;
    private String phone;
    private String gender;
    private String department;
    private String address;

    public Employee(String name, String id, String email, String phone,
                    String gender, String department, String address) {
        this.name = name;
        this.id = id;
        this.email = email;
        this.phone = phone;
        this.gender = gender;
        this.department = department;
        this.address = address;
    }

    public String getName() { return name; }
    public String getId() { return id; }
    public String getEmail() { return email; }
    public String getPhone() { return phone; }
    public String getGender() { return gender; }
    public String getDepartment() { return department; }
    public String getAddress() { return address; }
}