public class SeventhHomeTaskGeoFigArr {
    public static void main(String[] args) {
        SeventhHomeTaskGeometricFigures[] geoFigArrs = new SeventhHomeTaskGeometricFigures[5];
        geoFigArrs[0] = new SeventhHomeTaskRectangle(12.3, 9);
        geoFigArrs[1] = new SeventhHomeTaskCerkle(8);
        geoFigArrs[2] = new SeventhHomeTaskTriangle(5, 8.75, 32);
        geoFigArrs[3] = new SeventhHomeTaskCerkle(10);
        geoFigArrs[4] = new SeventhHomeTaskRectangle(3,72);

        double allPerimetr = 0;
        for (SeventhHomeTaskGeometricFigures geometricFigures: geoFigArrs) {
            allPerimetr += geometricFigures.perimetr();
        }
        System.out.println(allPerimetr);
    }
}
