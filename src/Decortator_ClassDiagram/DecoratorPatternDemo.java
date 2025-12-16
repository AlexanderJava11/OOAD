package Decortator_ClassDiagram;

public class DecoratorPatternDemo {
    public static void main(String[] args) {

        Shape Circle = new Circle();
        Shape RedCircle = new RedShapeDecorator(new Circle());
        Shape RedRectangle = new RedShapeDecorator(new Rectangle());

        System.out.println("Vanlig cirkel");
        Circle.draw();

        System.out.println("\nRöd Cirkel");
        RedCircle.draw();

        System.out.println("\nRöd Rektangel");
        RedRectangle.draw();
    }
}
