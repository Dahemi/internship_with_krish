public class Employee {
    
    public void Load() {
        System.out.println("Employee class loaded by: " + Employee.class.getClassLoader());
    }
}
