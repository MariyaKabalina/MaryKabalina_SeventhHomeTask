public class SeventhHomeTaskTriangle extends SeventhHomeTaskGeometricFigures {
    private double a;
    private double b;
    private double c;

    public SeventhHomeTaskTriangle(double a, double b, double c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }

    @Override
    double square() {
        double p = (a + b + c) / 2;
        return Math.sqrt(p * (p - a) * (p - b) * (p - c));
    }

    @Override
    double perimetr() {
        return a + b + c;
    }
}

