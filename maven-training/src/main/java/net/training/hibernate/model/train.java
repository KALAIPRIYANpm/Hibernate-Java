package net.training.hibernate.model;

import javax.persistence.*;

@Entity
@Table(name = "newtable")
public class train {

    @Id  
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "roll_no")
    private int roll_no;

    @Column(name = "name")
    private String name;

    @Column(name = "acc_no")
    private int acc_no;

    public train() {
        super();
    }

    public train(int roll_no, String name, int acc_no) {
        super();
        this.roll_no = roll_no;
        this.name = name;
        this.acc_no = acc_no;
    }

    public int getRoll_no() {
        return roll_no;
    }

    public void setRoll_no(int roll_no) {
        this.roll_no = roll_no;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAcc_no() {
        return acc_no;
    }

    public void setAcc_no(int acc_no) {
        this.acc_no = acc_no;
    }
}
