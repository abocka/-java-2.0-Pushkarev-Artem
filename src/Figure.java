import static java.lang.Math.PI;

public class Figure {

    public interface shape {
        double square();
        double[] getPerimetrParts();
        String getFillcolor();
        String getBordercolor();

        default double perimetr() {
            double result = 0;
            for (double part : getPerimetrParts()) {
                result += part;
            }
            return result;
        }
    }

    public static class Circle implements shape {
        double radius;
        String fillcolor;
        String bordercolor;

        public Circle(double radius, String fillcolor, String bordercolor){
            this.radius = radius;
            this.fillcolor = fillcolor;
            this.bordercolor = bordercolor;
        }

        public double square() {
            return PI * (radius * radius);
        }

        public double[] getPerimetrParts() {
            return new double[]{2 * PI * radius};
        }

        public String getFillcolor() {
            return fillcolor;
        }

        public String getBordercolor() {
            return bordercolor;
        }
    }

    public static class Rectangle implements shape {
        double a;
        double b;
        String fillcolor;
        String bordercolor;

        public  Rectangle(double a, double b, String fillcolor, String bordercolor) {
        this.a = a;
        this.b = b;
        this.fillcolor = fillcolor;
        this.bordercolor = bordercolor;
        }

        public double square() {
            return a * b;
        }

        public double[] getPerimetrParts() {
            return new double[] {a, b, a, b};
        }

        public String getFillcolor() {
            return fillcolor;
        }

        public String getBordercolor() {
            return bordercolor;
        }
    }

    public static class Triangle implements  shape {
        double a;
        double b;
        double c;
        String fillcolor;
        String bordercolor;

        public Triangle(double a, double b, double c, String fillcolor, String bordercolor) {
        this.a = a;
        this.b = b;
        this.c = c;
        this.fillcolor = fillcolor;
        this.bordercolor = bordercolor;
        }
        public double square() {
            double p = (a + b + c) / 2;
            return Math.sqrt(p * (p - a) * (p - b) * (p - c));
        }
        public double[] getPerimetrParts() {
            return new double[] {a, b, c};
        }

        public String getFillcolor() {
            return fillcolor;
        }

        public String getBordercolor() {
            return bordercolor;
        }
    }

    public static void main(String[] args) {
        shape[] shapes = {
                new Circle(5, "Красный", "Чёрный"),
                new Rectangle(4, 6, "Синий", "Белый"),
                new Triangle(3, 4, 5, "Зелёный", "Чёрный")
        };

        for (shape figure : shapes) {
            System.out.println("Периметр: " + figure.perimetr());
            System.out.println("Площадь: " + figure.square());
            System.out.println("Цвет заливки: " + figure.getFillcolor());
            System.out.println("Цвет границы: " + figure.getBordercolor());
        }
    }
}

