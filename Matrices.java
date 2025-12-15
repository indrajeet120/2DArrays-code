//package 2DArray;

import java.util.*;
//FORMATION OF MATRIX-----------------------------------------

public class Matrices {

    public static void main(String[] args) {
        //matrix define
       int matrix[][] = new int[3][3];
       int n = matrix.length, m = matrix[0].length;
       // input lenge
       Scanner sc = new Scanner(System.in);
       for(int i =0; i<n; i++){
        for(int j =0; j<m; j++){
            matrix[i][j] = sc.nextInt();
        }
       }
       //output
       for(int i =0; i<n; i++){
        for(int j=0; j<m; j++){
            System.out.print(matrix[i][j] + " ");
        }
        System.out.println();
       }
    }
}























