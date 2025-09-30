package AnonymousInnerclass;

public class Main {
    public static void main(String[] args) {
        Human h = new Human() {
            @Override
            public void speak() {
                System.out.println("Anonymous Inner Class Speaking");
            }
        };
        h.speak();
    }
}
