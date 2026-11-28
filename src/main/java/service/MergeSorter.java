/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import model.Employee;

/**
 *
 * @author Ruggery
 */

/* Recursive merge sort (divide and conquer).
 * It never changes the list it receives: it returns a NEW sorted list.*/
public class MergeSorter {

    // Default: alphabetical by full name.
    public static List<Employee> mergeSort(List<Employee> employees) {
        return mergeSort(employees, Employee.BY_NAME);
    }

    // The ordering is a parameter, so the same algorithm can also sort by rank (used by the tree).
    public static List<Employee> mergeSort(List<Employee> employees, Comparator<Employee> order) {
        // Base case: 0 or 1 element is already sorted. A copy avoids sharing the caller's list.
        if (employees.size() <= 1) {
            return new ArrayList<>(employees);
        }

        // Recursive case: sort each half (smaller problems), then merge the two sorted halves.
        int mid = employees.size() / 2;
        List<Employee> left = mergeSort(employees.subList(0, mid), order);
        List<Employee> right = mergeSort(employees.subList(mid, employees.size()), order);
        return merge(left, right, order);
    }

    private static List<Employee> merge(List<Employee> left, List<Employee> right, Comparator<Employee> order) {
        List<Employee> result = new ArrayList<>();
        int i = 0;
        int j = 0;

        while (i < left.size() && j < right.size()) {
            // "<= 0" takes from the left on a tie, which keeps equal items in their original order (stable).
            if (order.compare(left.get(i), right.get(j)) <= 0) {
                result.add(left.get(i));
                i++;
            } else {
                result.add(right.get(j));
                j++;
            }
        }

        // One side is empty: copy whatever is left of the other side.
        while (i < left.size()) {
            result.add(left.get(i));
            i++;
        }
        while (j < right.size()) {
            result.add(right.get(j));
            j++;
        }
        return result;
    }
}
