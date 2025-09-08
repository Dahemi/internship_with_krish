import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\nChoose an option:");
            System.out.println("1. Print class loader info");
            System.out.println("2. Load and run MyClass dynamically (custom loader)");
            System.out.println("3. Exit");
            System.out.println("4. Try reloading MyClass with AppClassLoader");
            System.out.print("> ");
            int choice = scanner.nextInt();

            if (choice == 1) {
                System.out.println("Myclass loaded by: " + MyClass.class.getClassLoader());
            } else if (choice == 2) {
                MyClassLoader loader = new MyClassLoader();
                Class<?> cls = loader.loadClass("MyClass");
                Object obj = cls.getDeclaredConstructor().newInstance();
                cls.getMethod("sayHello").invoke(obj);

                System.out.println("Loaded by: " + cls.getClassLoader());
            } else if (choice == 3) {
                System.out.println("Exiting...");
                break;
            } else if (choice == 4) {
                // Try to reload using the same (AppClassLoader)
                Class<?> cls = Class.forName("MyClass"); // <-- uses AppClassLoader
                Object obj = cls.getDeclaredConstructor().newInstance();
                cls.getMethod("sayHello").invoke(obj);
                System.out.println("Loaded by: " + cls.getClassLoader());
            }
        }

        scanner.close();
    }
}
