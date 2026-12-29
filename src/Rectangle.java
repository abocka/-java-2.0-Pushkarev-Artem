public class Rectangle implements Shape {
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

    public double Perimetr() {
        return 2 * (a + b);
    }

    public String getFillcolor() {
        return fillcolor;
    }

    public String getBordercolor() {
        return bordercolor;
    }
}