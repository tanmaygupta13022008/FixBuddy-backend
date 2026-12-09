package model;

public class Provider {

    private int id;
    private String name;
    private String email;
    private String phone;
    private int serviceId;
    private String location;
    private int experienceYears;
    private boolean isVerified;
    private boolean available;

    public Provider(int id, String name, String email,
                    String phone, int serviceId, String location,
                    int experienceYears, boolean isVerified, boolean available) {

        this.id = id;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.serviceId = serviceId;
        this.location = location;
        this.experienceYears = experienceYears;
        this.isVerified = isVerified;
        this.available = available;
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

    public int getExperienceYears() {
        return experienceYears;
    }

    public boolean isVerified() {
        return isVerified;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }
}