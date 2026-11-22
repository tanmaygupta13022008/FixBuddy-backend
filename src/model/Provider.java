package model;

public class Provider {

    private int id;
    private String name;
    private String email;
    private String phone;
    private int serviceId;
    private String location;

    public Provider(int id, String name, String email,
                    String phone, int serviceId, String location) {

        this.id = id;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.serviceId = serviceId;
        this.location = location;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public int getServiceId() {
        return serviceId;
    }

    public String getLocation() {
        return location;
    }
}