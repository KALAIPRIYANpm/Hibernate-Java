package net.training.hibernate.data;

import net.training.hibernate.model.train;
import net.training.hibernate.dao.trainDAO;

public class sample {
    public static void main(String[] args) {
        trainDAO dao = new trainDAO(); 
        train t1 = new train(101, "Kalaipriyan", 2323);
        train t2 = new train(102, "Arun", 4455);
        train t3 = new train(103, "Meena", 5566);  
        train t4 = new train(105,"Moulee",1166);
        dao.saveStudent(t1);
        dao.saveStudent(t2);
        dao.saveStudent(t3);
        dao.saveStudent(t4);
        System.out.println("Inserted -> " + t1.getName() + ", Acc No: " + t1.getAcc_no());
        System.out.println("Inserted -> " + t2.getName() + ", Acc No: " + t2.getAcc_no());
        System.out.println("Inserted -> " + t3.getName() + ", Acc No: " + t3.getAcc_no());      
        System.out.println("Inserted -> " + t4.getName() + ", Acc No: " + t4.getAcc_no());
        t2.setName("Karthi");
        dao.updateStudent(t2);
        
        System.out.println("Updated Name -> " + t2.getName());    
        train fetched = dao.getStudentById(t3.getRoll_no());
        if (fetched != null) {
            System.out.println("Fetched -> Name: " + fetched.getName() + ", Acc No: " + fetched.getAcc_no());
        } else {
            System.out.println("No record found with ID " + t3.getRoll_no());
        }
    }
}
