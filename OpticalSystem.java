package thin.lens.spherical.mirror.equation.image.classifier;
public class OpticalSystem {
  private String systemType;
    private double focalLength;
    private double objectDistance;

    OpticalSystem() {
        this.systemType = "LENS";
        this.focalLength = 10;
        this.objectDistance = 30;
    }

    OpticalSystem(String systemType, double focalLength,
                  double objectDistance) {

        set_systemType(systemType);
        set_focalLength(focalLength);
        set_objectDistance(objectDistance);
    }

    void set_systemType(String systemType) {
        if (systemType.equalsIgnoreCase("LENS") ||
            systemType.equalsIgnoreCase("MIRROR")) {

            this.systemType = systemType.toUpperCase();

        } else {
            System.out.println("Invalid system type. Using LENS.");
            this.systemType = "LENS";
        }
    }

    void set_focalLength(double focalLength) {
        if (focalLength != 0 &&
            !Double.isNaN(focalLength) &&
            !Double.isInfinite(focalLength)) {

            this.focalLength = focalLength;

        } else {
            System.out.println("Invalid focal length. Using 10 cm.");
            this.focalLength = 10;
        }
    }

    void set_objectDistance(double objectDistance) {
        if (objectDistance > 0 &&
            !Double.isNaN(objectDistance) &&
            !Double.isInfinite(objectDistance)) {

            this.objectDistance = objectDistance;

        } else {
            System.out.println("Invalid object distance. Using 30 cm.");
            this.objectDistance = 30;
        }
    }

    String get_systemType() {
        return this.systemType;
    }

    double get_focalLength() {
        return this.focalLength;
    }

    double get_objectDistance() {
        return this.objectDistance;
    }


    public double solve() {

        double denominator =
                (1 / this.focalLength) -
                (1 / this.objectDistance);

        if (Math.abs(denominator) < 0.000000001) {
            return Double.POSITIVE_INFINITY;
        }

        return 1 / denominator;
    }


    public double solve2() {

        double imageDistance = this.solve();

        if (Double.isInfinite(imageDistance)) {
            return Double.NaN;
        }

        return -imageDistance / this.objectDistance;
    }


    public String solve3() {

        double imageDistance = this.solve();

        if (Double.isInfinite(imageDistance)) {
            return "AT INFINITY";
        } else if (imageDistance > 0) {
            return "REAL";
        } else {
            return "VIRTUAL";
        }
    }

    public String solve4() {

        double magnification = this.solve2();

        if (Double.isNaN(magnification)) {
            return "UNDEFINED";
        } else if (magnification > 0) {
            return "UPRIGHT";
        } else {
            return "INVERTED";
        }
    }

    public String solve5() {

        double magnification = this.solve2();

        if (Double.isNaN(magnification)) {
            return "UNDEFINED";
        } else if (Math.abs(magnification) > 1.0000001) {
            return "ENLARGED";
        } else if (Math.abs(magnification) < 0.9999999) {
            return "REDUCED";
        } else {
            return "SAME SIZE";
        }
    }


    public double[][] simulate(double[] distances) {

        double[][] results = new double[distances.length][3];

        for (int i = 0; i < distances.length; i++) {

            double denominator =
                    (1 / this.focalLength) -
                    (1 / distances[i]);

            results[i][0] = distances[i];

            if (Math.abs(denominator) < 0.000000001) {

                results[i][1] = Double.POSITIVE_INFINITY;
                results[i][2] = Double.NaN;

            } else {

                double imageDistance = 1 / denominator;
                double magnification = -imageDistance / distances[i];

                results[i][1] = imageDistance;
                results[i][2] = magnification;
            }
        }

        return results;
    }
}