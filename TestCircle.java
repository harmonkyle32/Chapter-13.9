public class TestCircle {
    public static void main(String[] args) {
        Circle c1 = new Circle(5.0);
        Circle c2 = new Circle(5.0);
        Circle c3 = new Circle(7.0);

        System.out.println("Circle 1 radius: " + c1.getRadius());
        System.out.println("Circle 2 radius: " + c2.getRadius());
        System.out.println("Circle 3 radius: " + c3.getRadius());

        System.out.println("c1 equals c2? " + c1.equals(c2));
        System.out.println("c1 equals c3? " + c1.equals(c3));

        System.out.println("Compare c1 to c3: " + c1.compareTo(c3));
        System.out.println("Compare c3 to c1: " + c3.compareTo(c1));
    }
}
