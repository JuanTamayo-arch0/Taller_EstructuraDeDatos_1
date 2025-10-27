public class Taller2 {

    //Desarrollado conjuntamente por Juan Jose Tamayo Ospina (000193632)  y Maria Lucia Cadavid Martinez (000510397)

    public static void main(String[] args) throws Exception {


        System.out.println("-----Bienvenido al desarrollo del taller 2, se recomienda leer el documento AnaslisisDesarrollo.docx antes de comenzar-----\n");


        System.out.println("-----Desarrollo del punto 2-----\n");

        //Desarrollado por Juan Jose Tamayo Ospina

        //Definition of inputs

        double [][] kPoints = {{1.0, 1.0},{2.0, 2.0},{1.0, 3.0},{4.0, 2.0},{5.0, 4.0},{6.0, 3.0}};

        int[] kLables ={1, 1, 1, 2, 2, 2};

        double[] sample1 = {2.0, 3.0};

        double[] sample2 = {6.0, 1.0};

        int k = 3;

        //unit test(assert)

        int Predicted1 = PointEuclideanDistance.classify(kPoints, kLables, sample1, k);

        System.out.println("predicted label = " + Predicted1);

        assert Predicted1 == 1; //True

        // assert Predicted1 == 2; //false

        int Predicted2 = PointEuclideanDistance.classify(kPoints, kLables, sample2, k);

        System.out.println("predicted label = " + Predicted2);

        assert Predicted2 == 2; //True

        // assert Predicted2 == 1; //false

        System.out.println("\n-----Desarrollo del punto 4-----\n");

        //Desarrollado por Maria Lucia Cadavid Martinez

        int n = 500;

        //Loop for multiple n

        for (int i = 0; i < 11; i++) {

            Dataset DkPoints = Dataset.generateClusters2D(n);

            Dataset DuPoints = Dataset.generateClusters2D(10);

            double RuntimeTotal = 0;

            for (int j = 0; j < DuPoints.getPointsArray().length; j++) {


                //Time calculations with 10 unknown points

                double startTime = System.currentTimeMillis();

                int UnknownPointLabel = PointEuclideanDistance.classify(DkPoints.getPointsArray(), DkPoints.getLabelsArray(), DuPoints.getPoint(j), 5);

                double endTime = System.currentTimeMillis();

                double runtime = endTime - startTime;

                RuntimeTotal = RuntimeTotal + runtime;

            }

            System.out.println("------------------------");

            System.out.println("Prueba con N igual a = " + n);

            System.out.println("tiempo total = " + RuntimeTotal);

            System.out.println("promedio del tiempo = " + RuntimeTotal / 10);

            n = n*2;
        }

    }

    }
