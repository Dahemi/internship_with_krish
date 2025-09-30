package Lambda;

public class Main {

    public static void main(String[] args) {
        Human h = () -> System.out.println("Lambda Speaking");
        h.speak();
    }
}
