import java.util.Arrays;

public class Matrix {
    public static void main(String[] args) {
        double[][] M1 = {{7, -2, 1}, {5, 3, 1}, {-3, -4, -2}};
        double[][] M2 = {{2, 8, -5}, {3, -13, 7}, {-9, 34, 21}};
        double[][] M3 = {{12, 3, -1}, {9, 9, -1}, {8, 4, 0}, {-15, -12, -9}};
        double[][] M4 = {{2, 3, 7, 5}, {7, 5, 11, 13}, {3, -2, -17, 17}};
        double[][] M5 = {{-1, -2}};
        double[][] M6 = {{3, -4, 5}, {-6, -7, -8}};
        double[][] M7 = {{11, -13, 12, 11}, {-2, 13, 9, 4}, {17, -4, 4, 12}, {21, 1, -19, -6}};
        double[][] M8 = {{1, 3, -2}, {-4, 7, 12}, {-8, -5, 20}};
        
        
        // double[][] M = {{1, 1, 1}, {1, 2, 2}, {1, 2, 3}};
        // double[][] I = inverse(M);
        // matPrint(I);
        // matPrint(matMult(M, identity(M)));
        // matPrint(matMult(M, I));

        // next step
        // double[][] I1 = inverse(M1);
        // matPrint(I1);
        // StdOut.println();
        // matPrint(matMult(I1, M1));
        // StdOut.println();
        // matPrint(matMult(M1, I1));
        // StdOut.println();
        // double[][] I7 = inverse(M7);
        // matPrint(I7);
        // StdOut.println();
        // matPrint(matMult(I7, M7));
        // StdOut.println();
        // matPrint(matMult(M7, I7));
        // StdOut.println();
        matPrint(inverse(M8));


        // system of equations
        // a + 2b - 2c = -15
        // wa + b - 5c = 21
        // a - 4b +c = 19
        // coeffs = {}
            // {1 2 -2}
            // {2 1 -5}
            // {1 -4 1}
        // constants = {{-15} {-21} {18}}
        // variables = {{a} {b} {c}}
        // variables = inverseConstants * constants
    }

    public static double[][] rowSwapId(int n, int i, int j) {
        double[][] Id = identity(n);
        double[] transit = Id[i];
        Id[i] = Id[j];
        Id[j] = transit;
        return Id;
    }

    public static double[][] identity(int n) {
        double[][] C = new double[n][n];
        for (int i = 0; i < n; i++) {
            C[i][i] = 1;
        }
        return C;
    }
    
    public static double[][] identity(double[][] A) {
        double[][] C = new double[A.length][A[0].length];
        for (int i = 0; i < A.length; i++) {
            C[i][i] = 1;
        }
        return C;
    }
    
    public static double[][] lowerZeros(double[][] C, double[][] I) {
        double cancel = 0.0;
        for (int pivot = 0; pivot < C.length-1; pivot++) {
            if (inverseCheck(pivot, C, I)) {
                StdOut.println("Break");
                return null;
            }

            for (int i = pivot+1; i < C.length; i++) {
                cancel = -(C[i][pivot] / C[pivot][pivot]);
                
                for (int j = 0; j < C.length; j++) {
                    C[i][j] += cancel * C[pivot][j];
                
                    I[i][j] += cancel * I[pivot][j];
                }
            }
        }
        double[][] x = new double[2][3];
        return x;
    }
    
    public static void upperZeros(double[][] C, double[][] I) {
        double cancel = 0.0;
        for (int pivot = C.length-1; pivot > 0; pivot--) {
            
            for (int i = pivot-1; i >= 0; i--) {
                cancel = -(C[i][pivot] / C[pivot][pivot]);

                for (int j = C.length-1; j >= 0; j--) {
                    C[i][j] += cancel * C[pivot][j];

                    I[i][j] += cancel * I[pivot][j];
                }
            }
        }
    }
    
    public static void diaganolOnes(double[][] C, double[][] I) {
        for (int pivot = 0; pivot < C.length; pivot++) {
            double n = (1.0 / C[pivot][pivot]);
            C[pivot] = scalarMult(n, C[pivot]);
            I[pivot] = scalarMult(n, I[pivot]);
        }
    }
    
    public static boolean inverseCheck(int pivot, double[][] C, double[][] Inv) {
        // for (int pivot = 0; pivot < C.length-1; pivot++) {
        // StdOut.print("Hello?");
        if (C[pivot][pivot] < 0.000000001) {
            if (pivot == C.length) return false;
            int swap = -1;
            int k;
            for (k = pivot + 1; k < C.length; k++) {
                if (C[k][pivot] > 0.0000000001) {
                    swap = k;
                    break;
                }
            }
            if (k != swap) return false;
            
            else {
                // StdOut.print("swap");
                double[] transit = C[pivot];
                double[] itransit = Inv[pivot];
                C[pivot] = C[swap];
                C[swap] = transit;
                Inv[pivot] = Inv[swap];
                Inv[swap] = itransit;
            }
        }
        return true;
    }

    public static double[][] inverse(double[][] A) {
        double[][] C = new double[A.length][A.length];
        double[][] Inv = identity(A.length);
        
        C = copy(A);

        double[][] x = lowerZeros(C, Inv);
        if (x == null) return null;

        upperZeros(C, Inv);

        diaganolOnes(C, Inv);
        StdOut.println("diagaol ones");

        return Inv;
    }
    
    public static double[][] copy(double[][] A) {
        double[][] C = new double[A.length][A.length];
        for (int i = 0; i < A.length; i++) {
            for (int j = 0; j < A[i].length; j++) {
                C[i][j] = A[i][j];
            }
        }
        return C;
    }
    
    
    public static double[][] matMult(double[][] A, double[][] B) {
        double[][] C = new double[A.length][B[0].length];
        if (A[0].length != B.length) return null;
        
        for (int i = 0; i < C.length; i++) {
            for (int j = 0; j < C[i].length; j++) {
                for (int n = 0; n < A[0].length; n++) {
                    C[i][j] += A[i][n] * B[n][j];
                }
            }
        }
        return C;
    }
    
    public static double[][] transpose(double[][] A) {
        // System.out.println(Arrays.deepToString(A));
        double[][] C = new double[A[0].length][A.length];
        for (int i = 0; i < A.length; i++) {
            for (int j = 0; j < A[i].length; j++) {
                C[j][i] = A[i][j];
            }
        }
        // System.out.println(Arrays.deepToString(C));
        return C;
    }
    
    
    public static void matPrint(double[][] A) {
        if (A == null)
            StdOut.println(null);
        else {
            for (int i = 0; i < A.length; i++) {
                for (int j = 0; j < A[0].length; j++) {
                    StdOut.print(round(A[i][j], 4));
                    StdOut.print(" ");
                }
                StdOut.println(" ");
            }
            StdOut.println();
        }
    }
    
    // public static void matPrint(double[] A) {
    //     StdOut.println(Arrays.toString(A));
    // }
    
    public static double[][] scalarMult(int n, double[][] A) {
        double[][] C = new double[A.length][A[0].length];
        for (int i = 0; i < C.length; i++) {
            for (int j = 0; j < C[i].length; j++) {
                C[i][j] = n * A[i][j];
            }
        }
        return C;
    }
    
    public static double[][] scalarMult(double n, double[][] A) {
        double[][] C = new double[A.length][A[0].length];
        for (int i = 0; i < C.length; i++) {
            for (int j = 0; j < C[i].length; j++) {
                C[i][j] = n * A[i][j];
            }
        }
        return C;
    }
    
    public static double[] scalarMult(int n, double[] A) {
        double[] C = new double[A.length];
        for (int i = 0; i < C.length; i++) {
            C[i] = A[i] * n;
        }
        return C;
    }
    
    public static double[] scalarMult(double n, double[] A) {
        double[] C = new double[A.length];
        for (int i = 0; i < C.length; i++) {
            C[i] = A[i] * n;
        }
        return C;
    }
    
    public static double[][] matAdd(double[][] A, double[][] B) {
        // StdOut.print(B[0].length);
        double[][] C = new double[A.length][A[0].length];
        // if (!(A.length == B.length) || !(A[0].length == B[0].length)) {
            // return null;
        // }
        for (int i = 0; i < C.length; i++) {
            for (int j = 0; j < C[i].length; j++) {
                C[i][j] = A[i][j] + B[i][j];
            }
        }
        return C;
    }
    
    // public static double[] matAdd(double[] A, double[] B) {
    //     double[] C = new double[A.length];
    //     if (!(A.length == B.length)) {
    //         return null;
    //     }
    //     for (int i = 0; i < C.length; i++) {
    //         C[i] = A[i] + B[i];
    //     }
    //     return C;
    // }
    
    public static double[][] matSubtr(double[][] A, double[][] B) {
        return matAdd(A, (scalarMult(-1, B)));
    }
    
    // public static double[] matSubtr(double[] A, double[] B) {
    //     return matAdd(A, (scalarMult(B, -1)));
    // }

    public static boolean isIdentity(double[][] A) {
        int n = A.length;
        double TOLERANCE = 0.000001;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i == j) {
                    if (Math.abs(A[i][j] - 1.0) > TOLERANCE) return false;
                }
                if (i != j) {
                    if (Math.abs(A[i][j]) > TOLERANCE) return false;
                }
            }
        }
        return true;
    }
    public static double round(double value, int places) {
        // from Stack Overflow
        // stackoverflow.com/questions/2808535/round-a-double-to-n-decimal-places
        if (places < 0) throw new IllegalArgumentException();
        long factor = (long) Math.pow(10, places);
        value = value * factor;
        long tmp = Math.round(value);
        return (double) tmp / factor;
    }


    
}