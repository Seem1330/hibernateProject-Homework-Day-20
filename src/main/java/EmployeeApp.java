import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class EmployeeApp {
    public static void main(String[] args) {
        Configuration cfg = new Configuration().configure("hibernate.cfg.xml").addAnnotatedClass(Employee.class);
        SessionFactory sessionFactory = cfg.buildSessionFactory();

        // CREATE
        createEmployee(sessionFactory, "Alice", 50000);
        createEmployee(sessionFactory, "Bob", 60000);
        createEmployee(sessionFactory, "John", 40000);
        createEmployee(sessionFactory, "Charlie", 55000);

        // READ
        getEmployee(sessionFactory, 1);

        // UPDATE
        updateEmployee(sessionFactory, 1, 55000);

        // DELETE
        deleteEmployee(sessionFactory, 2);


    }
    private static void createEmployee(SessionFactory sessionFactory, String name,  double salary) {
        Session session = sessionFactory.openSession();
        Transaction tx = session.beginTransaction();
        Employee emp = new Employee(name, salary);
        session.persist(emp);
        tx.commit();
        session.close();
        System.out.println(" Saved: " + emp);
    }


    private static void getEmployee(SessionFactory sessionFactory, int id) {
        Session session = sessionFactory.openSession();
//        Employee emp = session.get(Employee.class, id);
        Employee emp = session.find(Employee.class, id);
        if (emp != null)
            System.out.println("Fetched employee : " + emp);
        else
            System.out.println("Employee not found!");
        session.close();

    }

    private static void updateEmployee(SessionFactory sessionFactory, int id, double newSalary) {
        Session session = sessionFactory.openSession();
        Transaction tx = session.beginTransaction();
        Employee emp = session.find(Employee.class, id);
        if(emp != null){
            emp.setSalary(newSalary);
            session.merge(emp);
            System.out.println("Updated Employee Salary : " + emp);
        } else {
            System.out.println(" Employee not found for update!");
        }
        tx.commit();
        session.close();

    }

    private static void deleteEmployee(SessionFactory sessionFactory, int id) {
        Session session = sessionFactory.openSession();
        Transaction tx = session.beginTransaction();
        Employee emp = session.find(Employee.class, id);
        if(emp != null){
            session.remove(emp);
            System.out.println("Employee Deleted : " + emp) ;
        } else {
            System.out.println("Employee not found for deletion ");
        }
        tx.commit();
        session.close();

    }






}
