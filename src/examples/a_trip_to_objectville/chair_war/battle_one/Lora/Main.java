package a_trip_to_objectville.chair_war.battle_one.Lora;

public class Main {
    private static final int Square = 1;
    private static final int Circle = 2;
    private static final int Triangle = 3;

   private static void rotate(int shapeNum) {
        switch (shapeNum) {
            case 1:
                System.out.println("Я КВАДРАТ. Поворачиваюсь на 360 градусов по часовой стрелки вокруг центра своей оси");
                break;
            case 2:
                System.out.println("Я КРУГ. Поворачиваюсь на 360 градусов по часовой стрелки вокруг центра своей оси");
                break;
            case 3:
                System.out.println("Я ТРЕУГОЛЬНИК. Поворачиваюсь на 360 градусов по часовой стрелки вокруг центра своей оси");
                break;
        }
    }

    static void playSound(int shapeNum) {
        switch (shapeNum) {
            case 1:
                System.out.println("Я КВАДРАТ. Воспроизвожу свой звук с помощью файла формата AIF");
                break;
            case 2:
                System.out.println("Я КРУГ. Воспроизвожу свой звук с помощью файла формата AIF");
                break;
            case 3:
                System.out.println("Я ТРЕУГОЛЬНИК. Воспроизвожу свой звук с помощью файла формата AIF");
                break;
        }
    }

    public static void main(String[] args) {
        rotate(Square);
        playSound(Square);

        System.out.println();

        rotate(Circle);
        playSound(Circle);

        System.out.println();

        rotate(Triangle);
        playSound(Triangle);
    }
}
