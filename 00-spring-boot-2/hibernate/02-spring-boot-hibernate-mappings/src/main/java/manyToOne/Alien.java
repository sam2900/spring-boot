package manyToOne;

import jakarta.persistence.*;

import java.util.List;

//to change entity name
//@Entity(name="")

@Entity
public class Alien {
    @Id
    private int aid;
    @Column(name="alien_name")
    private String aname;
    private String tech;
    //for one to many, we need to have a list
    //also we need to tell alien, you dont have to maintain the mapping, laptop will do it, with the variable <name>
    //otherwise there will be duplicate table, one maintained by alien a 3rd table and with laptop the reference column
//    @OneToMany(mappedBy = "alien")
//    @OneToMany
    //to do eager fetch - default is lazy
    @OneToMany(fetch = FetchType.EAGER)
    private List<Laptop> laptops;

    public Alien() {

    }

    public Alien(int aid, String aname, String tech, List<Laptop> laptops) {
        this.aid = aid;
        this.aname = aname;
        this.tech = tech;
        this.laptops = laptops;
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

    public List<Laptop> getLaptops() {
        return laptops;
    }

    public void setLaptops(List<Laptop> laptops) {
        this.laptops = laptops;
    }

    @Override
    public String toString() {
        return "Alien{" +
                "aid=" + aid +
                ", aname='" + aname + '\'' +
                ", tech='" + tech + '\'' +
                ", laptops=" + laptops +
                '}';
    }
}
