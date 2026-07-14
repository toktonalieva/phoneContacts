package models;

public class Phone {
    private long id;
    private String brand;
    private String model;
    private String number;

    public Phone(String model, String brand, long id, String number) {
        this.model = model;
        this.brand = brand;
        this.id = id;
        this.number = number;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    @Override
    public String toString() {
        return "Phone{" +
                "brand='" + brand + '\'' +
                ", id=" + id +
                ", model='" + model + '\'' +
                ", number='" + number + '\'' +
                '}';
    }
}
