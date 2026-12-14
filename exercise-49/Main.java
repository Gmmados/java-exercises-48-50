public class Main {
    public static void main(String[] args) {
        Circle firstCircle = new Circle(2.0);
        Circle secondCircle = new Circle(3.5);
        secondCircle.setRadius(4.0);

        displayCircle(firstCircle);
        displayCircle(secondCircle);
    }

    private static void displayCircle(Circle circle) {
        System.out.printf("Radius: %.2f, area: %.2f%n",
                circle.getRadius(), circle.calculateArea());
    }
}
