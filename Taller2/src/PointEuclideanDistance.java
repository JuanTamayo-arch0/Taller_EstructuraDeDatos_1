import java.util.*;

public class PointEuclideanDistance {

    //Desarrollado conjuntamente por Juan Jose Tamayo Ospina (000193632)  y Maria Lucia Cadavid Martinez (000510397)

    int label;
    double distance;

    public PointEuclideanDistance(int label, double distance) {
        this.label = label;
        this.distance = distance;
    }


    public static int classify(double[][] knownPoints, int[] KnownLables, double[] sample, int k) {

        //Documentation by intellij idea

        /**
         * Classifies the given sample point based on the known points and their labels using the k-nearest neighbors algorithm.
         *
         * @param knownPoints A 2D array representing the known points in the dataset.
         * @param KnownLables An array of integers representing the labels of the known points.
         * @param sample A 1D array representing the sample point to be classified.
         * @param k The number of nearest neighbors to consider for classification.
         * @return The predicted label for the sample point.
         */

        //Define frecuently use variay bles

        int N = knownPoints.length;
        int d = sample.length;
        Map<Integer, Integer> classCounts = new HashMap<>();
        List<PointEuclideanDistance> distances = new ArrayList<>();

        //Euclidean Distance Calculation

        //Desarrollado por Juan Jose Tamayo Ospina

        for (int i = 0; i < N; i++) {

            double distance = 0.0;

            for (int j = 0; j < d; j++) {
                distance += Math.pow(knownPoints[i][j] - sample[j], 2);
            }

            distances.add(new PointEuclideanDistance(KnownLables[i], Math.sqrt(distance)));
        }

        distances.sort(Comparator.comparingDouble(P -> P.distance));

        //Classify the points

        //Desarrollado por Maria Lucia Cadavid Martinez

        for (int i = 0; i < k; i++) {

            int label = distances.get(i).label;

            classCounts.put(label, classCounts.getOrDefault(label, 0) + 1);

        }

        return Collections.max(classCounts.entrySet(), Map.Entry.comparingByValue()).getKey();
    }


}
