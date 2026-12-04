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
        double[][] t7 = transpose(M7);
        // StdOut.println(M7);
        StdOut.println(Arrays.deepToString(M7));
        // StdOut.println(Arrays.deepToString(M7));
        // StdOut.println();
        // matPrint(transpose(M7));
        // StdOut.println();
        // matPrint(scalarMult(-3, M7));
        // StdOut.println();
        // matPrint(matAdd(M1, M2));
        // StdOut.println();
        // // check!
        // matPrint(matMult(M1, M2));
        // StdOut.println();
        // matPrint(matMult(M3, M4));
        // StdOut.println();
        // matPrint(matMult(M4, M3));
        // StdOut.println();
        // matPrint(matMult(M5, M6));
        // StdOut.println();
        // matPrint(matMult(transpose(M3), transpose(M4)));
        // StdOut.println();
        // matPrint(matSubtr(matMult(M1, M2), scalarMult(3, matMult(M2, M1))));
        // StdOut.println();
        // matPrint(matMult(matMult(M4, M7), M3));
        // StdOut.println();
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
        // matPrint(inverse(M8));

    }
    
    public static double[][] matMult(double[][] A, double[][] B) {
        double[][] C = new double[A.length][B[0].length];
        if ((A.length != B.length) || (A[0].length != B[0].length)) return null;
        
        for (int i = 0; i < C.length; i++) {
            for (int j = 0; j < C[i].length; j++) {
                for (int n = 0; n < A.length; n++) {
                    C[i][j] = A[i][n] * B[n][j];
                }
            }
        }
        return C;
    }
    
    public static double[][] transpose(double[][] A) {
        System.out.println(Arrays.deepToString(A));
        double[][] C = new double[A[0].length][A.length];
        for (int i = 0; i < A.length; i++) {
            for (int j = 0; j < A[i].length; j++) {
                C[j][i] = A[i][j];
            }
        }
        System.out.println(Arrays.deepToString(C));
        return C;
    }
    
    
    public static void matPrint(double[][] A) {
        if (A == null) StdOut.println(null);
        for (int i = 0; i < A.length; i++) {
            StdOut.println(Arrays.toString(A[i]));
        }
        StdOut.println();
    }
    
    // public static void matPrint(double[] A) {
    //     StdOut.println(Arrays.toString(A));
    // }
    
    public static double[][] scalarMult(double[][] A, int n) {
        double[][] C = new double[A.length][A[0].length];
        for (int i = 0; i < C.length; i++) {
            for (int j = 0; j < C[i].length; j++) {
                C[i][j] = n * A[i][j];
            }
        }
        return C;
    }
    
    public static double[][] scalarMult(int n, double[][] A) {
        double[][] C = new double[A.length][A[0].length];
        for (int i = 0; i < C.length; i++) {
            for (int j = 0; j < C[i].length; j++) {
                C[i][j] = n * A[i][j];
            }
        }
        return C;
    }
    
    // public static double[] scalarMult(double[] A, int n) {
    //     double[] C = new double[A.length];
    //     for (int i = 0; i < C.length; i++) {
    //         C[i] = A[i] * n;
    //     }
    //     return C;
    // }
    
    // public static double[] scalarMult(int n, double[] A) {
    //     double[] C = new double[A.length];
    //     for (int i = 0; i < C.length; i++) {
    //         C[i] = A[i] * n;
    //     }
    //     return C;
    // }
    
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
        return matAdd(A, (scalarMult(B, -1)));
    }
    
    // public static double[] matSubtr(double[] A, double[] B) {
    //     return matAdd(A, (scalarMult(B, -1)));
    // }
    
}