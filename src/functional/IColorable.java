package functional;

public interface IColorable {
    String RED = "RED";
    void printColor(String color);
    // java 8
    default void draw (){ // khong bat buoc phai override
        System.out.println("Drawing...");
    }
    default void saw(){
        System.out.println("Sawing...");
    }
    static void erase(){
        System.out.println("Erasing...");
    }
    private void toStr(){ //java 9

    }
}
