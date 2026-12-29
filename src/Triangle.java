public class Triangle implements Shape {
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
    @Override
    public double square() {
        double p = (a + b + c) / 2;
        return Math.sqrt(p * (p - a) * (p - b) * (p - c));
    }
    @Override
    public double Perimetr() {
        return (a + b + c);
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
