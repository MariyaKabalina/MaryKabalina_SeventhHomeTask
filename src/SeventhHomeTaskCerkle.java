public class SeventhHomeTaskCerkle extends SeventhHomeTaskGeometricFigures {
    private double r;

    public SeventhHomeTaskCerkle(double r) {
        this.r = r;
    }

    @Override
    double square() {
        return Math.PI * r * r;
    }

    @Override
    double perimetr() {
        return 2 * Math.PI * r;
    }
}
