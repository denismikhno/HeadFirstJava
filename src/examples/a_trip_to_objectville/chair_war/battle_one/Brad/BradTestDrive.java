package a_trip_to_objectville.chair_war.battle_one.Brad;

public class BradTestDrive {
    public static void main(String[] args) {
        Square sq = new Square("КВАДРАТ");
        sq.rotate();
        sq.playSound();

        System.out.println();

        Circle ci = new Circle("КРУГ");
        ci.rotate();
        ci.playSound();

        System.out.println();

        Triangle tr = new Triangle("ТРЕУГОЛЬНИК");
        tr.rotate();
        tr.playSound();
    }
}
