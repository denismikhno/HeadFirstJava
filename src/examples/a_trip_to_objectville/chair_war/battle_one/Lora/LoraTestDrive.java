package a_trip_to_objectville.chair_war.battle_one.Lora;

public class LoraTestDrive {
    private static final int Square = 1;
    private static final int Circle = 2;
    private static final int Triangle = 3;

    private static void rotate(int shapeNum) {
        if (shapeNum == Square || shapeNum == Circle || shapeNum == Triangle) {
            System.out.println("Поворачиваюсь на 360 градусов по часовой стрелке вокруг центра своей оси");
        }
    }

    private static void playSound(int shapeNum) {
        if (shapeNum == Square || shapeNum == Circle || shapeNum == Triangle) {
            System.out.println("Воспроизвожу свой звук с помощью файла формата AIF");
        }
    }

    public static void main(String[] args) {
        System.out.println("Я КВАДРАТ");
        rotate(Square);
        playSound(Square);

        System.out.println();

        System.out.println("Я КРУГ");
        rotate(Circle);
        playSound(Circle);

        System.out.println();

        System.out.println("Я ТРЕУГОЛЬНИК");
        rotate(Triangle);
        playSound(Triangle);
    }
}
