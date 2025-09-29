package com.tutorial.collections;

import java.util.Arrays;
import java.util.Random;

/**
 * This class demonstrates matrices in Java.
 * It covers matrix creation, operations, and common algorithms.
 */
public class Matrices {

    public static void main(String[] args) {
        System.out.println("Java Matrices");
        System.out.println("============\n");
        
        // Creating matrices
        demonstrateMatrixCreation();
        
        // Basic matrix operations
        demonstrateBasicOperations();
        
        // Matrix multiplication
        demonstrateMatrixMultiplication();
        
        // Matrix transposition
        demonstrateMatrixTransposition();
        
        // Determinant and inverse
        demonstrateDeterminantAndInverse();
        
        // Special matrices
        demonstrateSpecialMatrices();
        
        // Matrix algorithms
        demonstrateMatrixAlgorithms();
    }
    
    /**
     * Demonstrates creating matrices in Java
     */
    private static void demonstrateMatrixCreation() {
        System.out.println("MATRIX CREATION");
        System.out.println("---------------");
        
        // 1. Creating a matrix using array initialization
        int[][] matrix1 = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };
        
        System.out.println("Matrix 1 (3x3):");
        printMatrix(matrix1);
        
        // 2. Creating a matrix using nested loops
        int rows = 2;
        int cols = 4;
        int[][] matrix2 = new int[rows][cols];
        
        int value = 1;
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                matrix2[i][j] = value++;
            }
        }
        
        System.out.println("\nMatrix 2 (2x4):");
        printMatrix(matrix2);
        
        // 3. Creating a matrix with random values
        double[][] matrix3 = new double[3][3];
        Random random = new Random();
        
        for (int i = 0; i < matrix3.length; i++) {
            for (int j = 0; j < matrix3[i].length; j++) {
                matrix3[i][j] = random.nextDouble() * 10; // Random values between 0 and 10
            }
        }
        
        System.out.println("\nMatrix 3 (3x3 with random values):");
        printMatrix(matrix3);
        
        // 4. Creating a jagged array (rows with different lengths)
        int[][] jaggedMatrix = new int[3][];
        jaggedMatrix[0] = new int[]{1, 2, 3};
        jaggedMatrix[1] = new int[]{4, 5};
        jaggedMatrix[2] = new int[]{6, 7, 8, 9};
        
        System.out.println("\nJagged Matrix:");
        printMatrix(jaggedMatrix);
        
        System.out.println();
    }
    
    /**
     * Demonstrates basic matrix operations
     */
    private static void demonstrateBasicOperations() {
        System.out.println("BASIC MATRIX OPERATIONS");
        System.out.println("----------------------");
        
        int[][] matrixA = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };
        
        int[][] matrixB = {
            {9, 8, 7},
            {6, 5, 4},
            {3, 2, 1}
        };
        
        System.out.println("Matrix A:");
        printMatrix(matrixA);
        
        System.out.println("\nMatrix B:");
        printMatrix(matrixB);
        
        // Matrix addition
        int[][] sumMatrix = new int[3][3];
        for (int i = 0; i < matrixA.length; i++) {
            for (int j = 0; j < matrixA[i].length; j++) {
                sumMatrix[i][j] = matrixA[i][j] + matrixB[i][j];
            }
        }
        
        System.out.println("\nMatrix A + Matrix B:");
        printMatrix(sumMatrix);
        
        // Matrix subtraction
        int[][] diffMatrix = new int[3][3];
        for (int i = 0; i < matrixA.length; i++) {
            for (int j = 0; j < matrixA[i].length; j++) {
                diffMatrix[i][j] = matrixA[i][j] - matrixB[i][j];
            }
        }
        
        System.out.println("\nMatrix A - Matrix B:");
        printMatrix(diffMatrix);
        
        // Scalar multiplication
        int scalar = 2;
        int[][] scaledMatrix = new int[3][3];
        for (int i = 0; i < matrixA.length; i++) {
            for (int j = 0; j < matrixA[i].length; j++) {
                scaledMatrix[i][j] = matrixA[i][j] * scalar;
            }
        }
        
        System.out.println("\nMatrix A * " + scalar + ":");
        printMatrix(scaledMatrix);
        
        System.out.println();
    }
    
    /**
     * Demonstrates matrix multiplication
     */
    private static void demonstrateMatrixMultiplication() {
        System.out.println("MATRIX MULTIPLICATION");
        System.out.println("--------------------");
        
        int[][] matrixA = {
            {1, 2, 3},
            {4, 5, 6}
        }; // 2x3 matrix
        
        int[][] matrixB = {
            {7, 8},
            {9, 10},
            {11, 12}
        }; // 3x2 matrix
        
        System.out.println("Matrix A (2x3):");
        printMatrix(matrixA);
        
        System.out.println("\nMatrix B (3x2):");
        printMatrix(matrixB);
        
        // Matrix multiplication (A * B)
        int rowsA = matrixA.length;
        int colsA = matrixA[0].length;
        int colsB = matrixB[0].length;
        
        int[][] productMatrix = new int[rowsA][colsB];
        
        for (int i = 0; i < rowsA; i++) {
            for (int j = 0; j < colsB; j++) {
                for (int k = 0; k < colsA; k++) {
                    productMatrix[i][j] += matrixA[i][k] * matrixB[k][j];
                }
            }
        }
        
        System.out.println("\nMatrix A * Matrix B (2x2):");
        printMatrix(productMatrix);
        
        // Demonstrating non-commutative property: A*B != B*A
        System.out.println("\nNote: Matrix multiplication is not commutative.");
        System.out.println("B * A would require B to be 2x2 and A to be 2x3, which is not possible with these dimensions.");
        
        System.out.println();
    }
    
    /**
     * Demonstrates matrix transposition
     */
    private static void demonstrateMatrixTransposition() {
        System.out.println("MATRIX TRANSPOSITION");
        System.out.println("-------------------");
        
        int[][] matrix = {
            {1, 2, 3},
            {4, 5, 6}
        }; // 2x3 matrix
        
        System.out.println("Original Matrix (2x3):");
        printMatrix(matrix);
        
        // Transpose the matrix
        int rows = matrix.length;
        int cols = matrix[0].length;
        
        int[][] transpose = new int[cols][rows];
        
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                transpose[j][i] = matrix[i][j];
            }
        }
        
        System.out.println("\nTransposed Matrix (3x2):");
        printMatrix(transpose);
        
        System.out.println();
    }
    
    /**
     * Demonstrates calculating determinant and inverse of a matrix
     */
    private static void demonstrateDeterminantAndInverse() {
        System.out.println("DETERMINANT AND INVERSE");
        System.out.println("---------------------");
        
        // For simplicity, we'll only demonstrate for a 2x2 matrix
        double[][] matrix = {
            {4, 7},
            {2, 6}
        };
        
        System.out.println("Matrix:");
        printMatrix(matrix);
        
        // Calculate determinant for a 2x2 matrix
        double determinant = matrix[0][0] * matrix[1][1] - matrix[0][1] * matrix[1][0];
        System.out.println("\nDeterminant: " + determinant);
        
        // Calculate inverse for a 2x2 matrix
        if (determinant != 0) {
            double[][] inverse = new double[2][2];
            
            inverse[0][0] = matrix[1][1] / determinant;
            inverse[0][1] = -matrix[0][1] / determinant;
            inverse[1][0] = -matrix[1][0] / determinant;
            inverse[1][1] = matrix[0][0] / determinant;
            
            System.out.println("\nInverse Matrix:");
            printMatrix(inverse);
            
            // Verify: A * A^-1 = I
            System.out.println("\nVerification (A * A^-1 should be close to the identity matrix):");
            double[][] product = new double[2][2];
            for (int i = 0; i < 2; i++) {
                for (int j = 0; j < 2; j++) {
                    for (int k = 0; k < 2; k++) {
                        product[i][j] += matrix[i][k] * inverse[k][j];
                    }
                    // Round to handle floating point errors
                    product[i][j] = Math.round(product[i][j] * 1000000) / 1000000.0;
                }
            }
            printMatrix(product);
        } else {
            System.out.println("\nThe matrix is singular (determinant = 0), so it doesn't have an inverse.");
        }
        
        System.out.println();
    }
    
    /**
     * Demonstrates special types of matrices
     */
    private static void demonstrateSpecialMatrices() {
        System.out.println("SPECIAL MATRICES");
        System.out.println("---------------");
        
        // Identity matrix
        int size = 3;
        int[][] identityMatrix = new int[size][size];
        
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                identityMatrix[i][j] = (i == j) ? 1 : 0;
            }
        }
        
        System.out.println("Identity Matrix (3x3):");
        printMatrix(identityMatrix);
        
        // Zero matrix
        int[][] zeroMatrix = new int[3][3];
        // All elements are initialized to 0 by default
        
        System.out.println("\nZero Matrix (3x3):");
        printMatrix(zeroMatrix);
        
        // Diagonal matrix
        int[] diagonalElements = {5, 8, 3};
        int[][] diagonalMatrix = new int[diagonalElements.length][diagonalElements.length];
        
        for (int i = 0; i < diagonalElements.length; i++) {
            diagonalMatrix[i][i] = diagonalElements[i];
        }
        
        System.out.println("\nDiagonal Matrix (3x3):");
        printMatrix(diagonalMatrix);
        
        // Upper triangular matrix
        int[][] upperTriangular = new int[3][3];
        int value = 1;
        
        for (int i = 0; i < 3; i++) {
            for (int j = i; j < 3; j++) {
                upperTriangular[i][j] = value++;
            }
        }
        
        System.out.println("\nUpper Triangular Matrix (3x3):");
        printMatrix(upperTriangular);
        
        // Lower triangular matrix
        int[][] lowerTriangular = new int[3][3];
        value = 1;
        
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j <= i; j++) {
                lowerTriangular[i][j] = value++;
            }
        }
        
        System.out.println("\nLower Triangular Matrix (3x3):");
        printMatrix(lowerTriangular);
        
        System.out.println();
    }
    
    /**
     * Demonstrates common matrix algorithms
     */
    private static void demonstrateMatrixAlgorithms() {
        System.out.println("MATRIX ALGORITHMS");
        System.out.println("----------------");
        
        int[][] matrix = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };
        
        System.out.println("Matrix:");
        printMatrix(matrix);
        
        // Sum of all elements
        int sum = 0;
        for (int[] row : matrix) {
            for (int element : row) {
                sum += element;
            }
        }
        System.out.println("\nSum of all elements: " + sum);
        
        // Sum of each row
        System.out.println("\nSum of each row:");
        for (int i = 0; i < matrix.length; i++) {
            int rowSum = 0;
            for (int j = 0; j < matrix[i].length; j++) {
                rowSum += matrix[i][j];
            }
            System.out.println("Row " + (i + 1) + ": " + rowSum);
        }
        
        // Sum of each column
        System.out.println("\nSum of each column:");
        for (int j = 0; j < matrix[0].length; j++) {
            int colSum = 0;
            for (int i = 0; i < matrix.length; i++) {
                colSum += matrix[i][j];
            }
            System.out.println("Column " + (j + 1) + ": " + colSum);
        }
        
        // Sum of diagonal elements
        int diagonalSum = 0;
        for (int i = 0; i < matrix.length; i++) {
            diagonalSum += matrix[i][i];
        }
        System.out.println("\nSum of diagonal elements: " + diagonalSum);
        
        // Sum of anti-diagonal elements
        int antiDiagonalSum = 0;
        for (int i = 0; i < matrix.length; i++) {
            antiDiagonalSum += matrix[i][matrix.length - 1 - i];
        }
        System.out.println("Sum of anti-diagonal elements: " + antiDiagonalSum);
        
        // Find the maximum element
        int max = matrix[0][0];
        int maxRow = 0, maxCol = 0;
        
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                if (matrix[i][j] > max) {
                    max = matrix[i][j];
                    maxRow = i;
                    maxCol = j;
                }
            }
        }
        
        System.out.println("\nMaximum element: " + max + " at position (" + maxRow + "," + maxCol + ")");
        
        System.out.println();
    }
    
    /**
     * Helper method to print an integer matrix
     */
    private static void printMatrix(int[][] matrix) {
        for (int[] row : matrix) {
            System.out.println(Arrays.toString(row));
        }
    }
    
    /**
     * Helper method to print a double matrix
     */
    private static void printMatrix(double[][] matrix) {
        for (double[] row : matrix) {
            System.out.println(Arrays.toString(row));
        }
    }
}
