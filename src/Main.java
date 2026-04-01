
public class Main {
    public static void main(String[] args) {

        Car c1 = new Car("Civic", "Honda", 2020, 20000, "Blue", 5);
        Car c2 = new Car("Civic", "Honda", 2020, 20000, "Blue", 5);

        System.out.println(c1.equals(c2));
        System.out.println(c1.hashCode());
        System.out.println(c2.hashCode());
    }
}
