public class Figure {

    public static void main(String[] args) {
        Shape[] shapes = {
                new Circle(5, "Красный", "Чёрный"),
                new Rectangle(4, 6, "Синий", "Белый"),
                new Triangle(3, 4, 5, "Зелёный", "Чёрный")
        };

        for (Shape figure : shapes) {
            System.out.println("Периметр: " + figure.Perimetr());
            System.out.println("Площадь: " + figure.square());
            System.out.println("Цвет заливки: " + figure.getFillcolor());
            System.out.println("Цвет границы: " + figure.getBordercolor());
        }
    }
}

