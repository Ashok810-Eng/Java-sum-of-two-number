import java.io.*;
import java.util.*;

class PartA {
    public static void main(String[] args) {
        Integer a = 10, b = 20;
        int sum = a + b;
        System.out.println("Sum: " + sum);
    }
}

class Student implements Serializable {
    int id;
    String name;
    transient double marks;
    Student(int id, String name, double marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }
}

class PartB {
    public static void main(String[] args) throws Exception {
        Student s1 = new Student(1, "Ashok", 89.5);
        ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("student.ser"));
        oos.writeObject(s1);
        oos.close();
        ObjectInputStream ois = new ObjectInputStream(new FileInputStream("student.ser"));
        Student s2 = (Student) ois.readObject();
        ois.close();
        System.out.println(s2.id + " " + s2.name + " " + s2.marks);
    }
}

class Employee implements Serializable {
    int id;
    String name;
    double salary;
    Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }
    public String toString() {
        return id + " " + name + " " + salary;
    }
}

class PartC {
    static Scanner sc = new Scanner(System.in);
    static File file = new File("employees.dat");
    public static void main(String[] args) throws Exception {
        while (true) {
            System.out.println("1.Add 2.View 3.Search 4.Delete 5.Exit");
            int ch = sc.nextInt();
            switch (ch) {
                case 1 -> addEmployee();
                case 2 -> viewEmployees();
                case 3 -> searchEmployee();
                case 4 -> deleteEmployee();
                case 5 -> System.exit(0);
            }
        }
    }
    static void addEmployee() throws Exception {
        System.out.println("Enter id name salary:");
        int id = sc.nextInt();
        String name = sc.next();
        double salary = sc.nextDouble();
        Employee e = new Employee(id, name, salary);
        List<Employee> list = readAll();
        list.add(e);
        writeAll(list);
    }
    static void viewEmployees() throws Exception {
        List<Employee> list = readAll();
        for (Employee e : list) System.out.println(e);
    }
    static void searchEmployee() throws Exception {
        System.out.println("Enter id:");
        int id = sc.nextInt();
        List<Employee> list = readAll();
        for (Employee e : list) if (e.id == id) System.out.println(e);
    }
    static void deleteEmployee() throws Exception {
        System.out.println("Enter id:");
        int id = sc.nextInt();
        List<Employee> list = readAll();
        list.removeIf(e -> e.id == id);
        writeAll(list);
    }
    @SuppressWarnings("unchecked")
    static List<Employee> readAll() throws Exception {
        if (!file.exists()) return new ArrayList<>();
        ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file));
        List<Employee> list = (List<Employee>) ois.readObject();
        ois.close();
        return list;
    }
    static void writeAll(List<Employee> list) throws Exception {
        ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(file));
        oos.writeObject(list);
        oos.close();
    }
}
