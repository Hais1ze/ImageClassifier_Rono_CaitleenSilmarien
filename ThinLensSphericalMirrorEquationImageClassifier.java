
package thin.lens.spherical.mirror.equation.image.classifier;

import java.util.Scanner;

public class ThinLensSphericalMirrorEquationImageClassifier {
    public static void main(String[] args) {
 Scanner input = new Scanner(System.in);
        int choice = 0;
        while (choice != 4) {
            System.out.println("OPTICAL IMAGE CLASSIFIER");
            System.out.println("[1] Thin Lens Calculator");
            System.out.println("[2] Spherical Mirror Calculator");
            System.out.println("[3] Object Distance Simulation");
            System.out.println("[4] Exit");
            System.out.print("Enter your choice: ");
            choice = input.nextInt();

            switch (choice) {

                case 1:
                case 2:

                    String type;

                    if (choice == 1) {
                        type = "LENS";
                    } else {
                        type = "MIRROR";
                    }

                    System.out.print("Enter focal length (cm): ");
                    double focalLength = input.nextDouble();

                    System.out.print("Enter object distance (cm): ");
                    double objectDistance = input.nextDouble();

                    OpticalSystem A = new OpticalSystem(
                            type, focalLength, objectDistance
                    );

                    System.out.println("\n========== RESULTS ==========");

                    System.out.println("Optical System: "
                            + A.get_systemType());

                    System.out.println("Focal Length: "
                            + A.get_focalLength() + " cm");

                    System.out.println("Object Distance: "
                            + A.get_objectDistance() + " cm");

                    System.out.println("Image Distance: "
                            + A.solve() + " cm");

                    System.out.println("Magnification: "
                            + A.solve2());

                    System.out.println("Image Type: "
                            + A.solve3());

                    System.out.println("Orientation: "
                            + A.solve4());

                    System.out.println("Image Size: "
                            + A.solve5());

                    System.out.println("==============================");

                    break;

                case 3:

                    System.out.println("\nOBJECT DISTANCE SIMULATION");

                    System.out.println("[1] Thin Lens");
                    System.out.println("[2] Spherical Mirror");

                    System.out.print("Choose optical system: ");
                    int systemChoice = input.nextInt();

                    String system = null;

                    switch (systemChoice) {

                        case 1:
                            system = "LENS";
                            break;

                        case 2:
                            system = "MIRROR";
                            break;

                        default:
                            System.out.println("Invalid choice.");
                            break;
                    }

                    if (systemChoice == 1 || systemChoice == 2) {

                        System.out.print("Enter focal length (cm): ");
                        double f = input.nextDouble();

                        OpticalSystem B = new OpticalSystem(
                                system, f, 30
                        );

                        double[] distances = {
                            10, 15, 20, 25, 30, 40, 50, 60
                        };

                        double[][] results = B.simulate(distances);

                        System.out.println("\n========== SIMULATION TABLE ==========");

                        System.out.printf("%-18s %-18s %-18s%n",
                                "Object Distance",
                                "Image Distance",
                                "Magnification");

                        System.out.println("-----------------------------------------------");

                        for (int i = 0; i < results.length; i++) {

                            System.out.printf("%-18.2f", results[i][0]);

                            if (Double.isInfinite(results[i][1])) {
                                System.out.printf("%-18s", "Infinity");
                            } else {
                                System.out.printf("%-18.2f", results[i][1]);
                            }

                            if (Double.isNaN(results[i][2])) {
                                System.out.printf("%-18s%n", "Undefined");
                            } else {
                                System.out.printf("%-18.2f%n", results[i][2]);
                            }
                        }

                        System.out.println("===============================================");
                    }

                    break;


                case 4:

                    System.out.println("Thank you for using the program!");
                    break;

                default:

                    System.out.println("Invalid choice. Please try again.");
                    break;
            }
        }

        input.close();
    }
    
}
