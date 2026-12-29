import static java.lang.Math.PI;

public class Circle implements Shape {
    double radius;
    String fillcolor;
    String bordercolor;

    public Circle(double radius, String fillcolor, String bordercolor){
        this.radius = radius;
        this.fillcolor = fillcolor;
        this.bordercolor = bordercolor;
    }

    @Override
    public double square() {
        return PI * (radius * radius);
    }

    @Override
    public double Perimetr() {
        return 2 * PI * radius;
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
