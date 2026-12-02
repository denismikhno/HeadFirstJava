package a_trip_to_objectville.chair_war.battle_one.Brad;

public class Triangle {
    private String shapeName;

    public Triangle(String shapeName) {
        this.shapeName = shapeName;
        System.out.printf("Я %s\n", shapeName);
    }

    public void rotate() {
        System.out.println("Поворачиваюсь на 360 градусов по часовой стрелке вокруг центра своей оси");
    }

    public void playSound() {
        System.out.println("Воспроизвожу свой звук с помощью файла формата AIF");
    }
}
