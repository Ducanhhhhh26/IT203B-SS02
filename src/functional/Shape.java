package functional;

public class Shape  implements IColorable{
    @Override
    public void printColor(String color) {
        System.out.println("Shape color: " + color);
    }

}
