/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

import java.util.List;
import java.util.Optional;
import model.Employee;

/**
 *
 * @author Ruggery
 */

/*Recursive binary search by full name.
 * The list MUST already be sorted with Employee.BY_NAME (the same rule used here).*/
public class BinarySearcher {

    public static Optional<Employee> findByName(List<Employee> sortedEmployees, String name) {
        return search(sortedEmployees, name, 0, sortedEmployees.size() - 1);
    }

    private static Optional<Employee> search(List<Employee> sorted, String name, int low, int high) {
        // Base case 1: the search area is empty, so the name is not in the list.
        if (low > high) {
            return Optional.empty();
        }

        // low + (high - low) / 2 avoids integer overflow on huge lists.
        int mid = low + (high - low) / 2;
        int comparison = Employee.NAME_ORDER.compare(name, sorted.get(mid).getFullName());

        if (comparison == 0) {
            // Base case 2: found it.
            return Optional.of(sorted.get(mid));
        } else if (comparison < 0) {
            // Recursive case: the name comes before mid, so keep only the lower half.
            return search(sorted, name, low, mid - 1);
        } else {
            // Recursive case: the name comes after mid, so keep only the upper half.
            return search(sorted, name, mid + 1, high);
        }
    }
}
