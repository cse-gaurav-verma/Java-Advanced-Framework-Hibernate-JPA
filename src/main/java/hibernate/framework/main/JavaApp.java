package hibernate.framework.main;

import java.util.Scanner;
import hibernate.framework.entity.Employee;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class JavaApp {

    public static void execution() {

        Scanner sc = new Scanner(System.in);

        EntityManagerFactory emf = Persistence.createEntityManagerFactory("Employee");
        EntityManager em = emf.createEntityManager();
        EntityTransaction et = em.getTransaction();

        et.begin();

        System.out.println("Enter Employee ID:");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter Employee Name:");
        String name = sc.nextLine();

        System.out.println("Enter Employee Email:");
        String email = sc.nextLine();

        System.out.println("Enter Employee Salary:");
        double salary = sc.nextDouble();

        Employee emp1 = new Employee();
        emp1.setId(id);
        emp1.setName(name);
        emp1.setEmail(email);
        emp1.setSalary(salary);
        
        Employee emp2 = new Employee();
        emp2.setId(id);
        emp2.setName(name);
        emp2.setEmail(email);
        emp2.setSalary(salary);

        em.merge(emp1);
        em.merge(emp2);

        System.out.println("Employee Inserted");

        System.out.println("Enter Employee ID to update:");
        int uid = sc.nextInt();
        sc.nextLine();

        Employee updateEmp = em.find(Employee.class, uid);

        if(updateEmp != null) {
            System.out.println("Enter new Email:");
            String newEmail = sc.nextLine();
            updateEmp.setEmail(newEmail);
            em.merge(updateEmp);
            System.out.println("Employee Updated");
        } else {
            System.out.println("Employee not found");
        }

        System.out.println("Enter Employee ID to delete:");
        int did = sc.nextInt();

        Employee deleteEmp = em.find(Employee.class, did);

        if(deleteEmp != null) {
            em.remove(deleteEmp);
            System.out.println("Employee Deleted");
        } else {
            System.out.println("Employee not found");
        }

        et.commit();
        em.close();
        emf.close();
        sc.close();
    }
}