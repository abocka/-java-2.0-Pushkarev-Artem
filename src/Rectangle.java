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

    @Override
    public double square() {
        return a * b;
    }
    @Override
    public double Perimetr() {
        return 2 * (a + b);
    }

    @Override
    public String getFillcolor() {
        return fillcolor;
    }

    @Override
    public String getBordercolor() {
        return bordercolor;
    }
}