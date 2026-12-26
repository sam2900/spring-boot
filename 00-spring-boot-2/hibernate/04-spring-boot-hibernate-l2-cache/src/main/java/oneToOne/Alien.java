package oneToOne;

import jakarta.persistence.*;

//to change entity name
//@Entity(name="")

@Entity
public class Alien {
    @Id
    private int aid;
    @Column(name="alien_name")
    private String aname;
    private String tech;
    @OneToOne
    private Laptop laptop;

    public Alien() {

    }

    public Alien(int aid, String aname, String tech, Laptop laptop) {
        this.aid = aid;
        this.aname = aname;
        this.tech = tech;
        this.laptop = laptop;
    }

    public int getAid() {
        return aid;
    }

    public void setAid(int aid) {
        this.aid = aid;
    }

    public String getAname() {
        return aname;
    }

    public void setAname(String aname) {
        this.aname = aname;
    }

    public String getTech() {
        return tech;
    }

    public void setTech(String tech) {
        this.tech = tech;
    }

    public Laptop getLaptop() {
        return laptop;
    }

    public void setLaptop(Laptop laptop) {
        this.laptop = laptop;
    }

    @Override
    public String toString() {
        return "oneToMany.Alien{" +
                "aid=" + aid +
                ", aname='" + aname + '\'' +
                ", tech='" + tech + '\'' +
                ", laptop=" + laptop +
                '}';
    }
}
