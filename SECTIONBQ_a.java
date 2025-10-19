/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.groupf.sectionbq_a;

/**
 *
 * @author osama
 */
public class SECTIONBQ_a {
    public static void main(String[] args) {
        // (i) Single Dimensional Array
        int[] singleDimensionalArray = {1, 2, 3, 4, 5};
        for (int i = 0; i < singleDimensionalArray.length; i++) {
            System.out.println("Element at index " + i + ": " + singleDimensionalArray[i]);
        }

        // (ii) Multi-Dimensional Array
        int[][] multiDimensionalArray = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };
        for (int i = 0; i < multiDimensionalArray.length; i++) {
            for (int j = 0; j < multiDimensionalArray[i].length; j++) {
                System.out.print(multiDimensionalArray[i][j] + " ");
            }
            System.out.println();
        }
    }
}

