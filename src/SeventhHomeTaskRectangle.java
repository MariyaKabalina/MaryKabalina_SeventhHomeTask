public class SeventhHomeTaskRectangle extends SeventhHomeTaskGeometricFigures {
    private double h;
    private double w;

    public SeventhHomeTaskRectangle(double h, double w) {
        this.h = h;
        this.w = w;
    }

    @Override
    double square() {
        return w * h;
    }

    @Override
    double perimetr() {
        return (w + h) * 2;
    }
}
