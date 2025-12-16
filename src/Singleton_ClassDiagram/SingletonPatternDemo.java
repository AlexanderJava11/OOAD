package Singleton_ClassDiagram;

public class SingletonPatternDemo {

    public static void main(String[] args) {
        SingleObject objekt1 = SingleObject.getInstance();
        SingleObject objekt2 = SingleObject.getInstance();

        objekt1.showMessage();

        System.out.println(objekt1 == objekt2);
    }

}
