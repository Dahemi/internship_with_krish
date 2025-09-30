import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\nChoose an option:");
            System.out.println("1. Loading MyClass with AppClassLoader");
            System.out.println("2. Load and run MyClass dynamically (custom loader)");
            System.out.println("3. Exit");
            System.out.print("> ");
            int choice = scanner.nextInt();

            if (choice == 1) {
                Class<?> cls = Class.forName("MyClass"); // <-- uses AppClassLoader
                MyClass obj = new MyClass();
                obj.sayHello();
                System.out.println("Loaded by: " + cls.getClassLoader());

                
            } else if (choice == 2) {
                MyClassLoader loader = new MyClassLoader();
                Class<?> cls = loader.loadClass("MyClass");
                Object newObj = cls.getDeclaredConstructor().newInstance(); 
                cls.getMethod("sayHello").invoke(newObj);
                //MyClass newObj =  new MyClass();
                // newObj.sayHello();

                System.out.println("Loaded by: " + cls.getClassLoader());
            } else if (choice == 3) {
                System.out.println("Exiting...");
                break;
            } 
                
            
        }

        scanner.close();
    }
}
