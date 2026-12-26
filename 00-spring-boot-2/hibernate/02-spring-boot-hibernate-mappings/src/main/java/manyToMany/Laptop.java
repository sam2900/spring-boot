package manyToMany;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;

import java.util.List;

@Entity
public class Laptop {
    @Id
    private int lid;
    private String brand;
    private String model;
    private int ram;

    //for many to many, this has to maintain the list
    @ManyToMany(mappedBy = "laptops")
    private List<Alien> aliens;

    public Laptop() {
    }

    public Laptop(int lid, String brand, String model, int ram) {
        this.lid = lid;
        this.brand = brand;
        this.model = model;
        this.ram = ram;
    }

    public Laptop(int lid, String brand, String model, int ram, List<Alien> aliens) {
        this.lid = lid;
        this.brand = brand;
        this.model = model;
        this.ram = ram;
        this.aliens = aliens;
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

    public int getRam() {
        return ram;
    }

    public void setRam(int ram) {
        this.ram = ram;
    }

    public int getLid() {
        return lid;
    }

    public void setLid(int lid) {
        this.lid = lid;
    }

    public List<Alien> getAliens() {
        return aliens;
    }

    public void setAliens(List<Alien> aliens) {
        this.aliens = aliens;
    }

    @Override
    public String toString() {
        return "Laptop{" +
                "lid=" + lid +
                ", brand='" + brand + '\'' +
                ", model='" + model + '\'' +
                ", ram=" + ram +
                ", aliens=" + aliens +
                '}';
    }
}
