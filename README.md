# CA2 - Employee Hierarchy System

A Java console application for managing employee rosters, sorting staff listings, performing binary searches, and visualising corporate reporting lines via a Binary Tree.

Developed for the **Algorithms, Architecture and Design Patterns** module by **Ruggery Alves Marques**.

---

## Problem Overview

**Emerald Row** is a fictional Irish department store operating branches in Dublin, Cork, Galway, and Limerick. The system manages a roster of 40 employees across 10 departments and 6 managerial levels, loaded from an unorganised text file (`Applicants_Form.txt`).

The application provides an interactive menu to sort employees alphabetically, search for specific personnel, add new validated staff records, and display the organizational hierarchy as a binary tree.

---

## Algorithms &amp; Data Structures

| Task | Choice | Time Complexity | Space Complexity | Justification |
| :--- | :--- | :--- | :--- | :--- |
| **Sorting** | Recursive Merge Sort | \\(O(n \log n)\\) | \\(O(n)\\) | Guaranteed \\(O(n \log n)\\) performance in all cases and maintains list stability. |
| **Searching** | Recursive Binary Search | \\(O(\log n)\\) | \\(O(\log n)\\) stack | Fast search (~6 comparisons for 40 records) on a sorted indexed array. |
| **Hierarchy** | Binary Tree (Level-Order) | \\(O(n)\\) | \\(O(n)\\) queue | Queue-based level-order insertion populates top-to-bottom, keeping highest-ranking staff at the root. |

### System Complexity &amp; Metrics
* **Level-Order Traversal**: \\(O(n)\\) time, \\(O(n)\\) space.
* **Tree Structure**: Height of 6 levels (5 edges) across all 40 employee nodes.

---

## Architecture &amp; Design Patterns (MVC)

The project strictly adheres to the **Model-View-Controller (MVC)** design pattern to ensure clear separation of concerns:

* **View (`ConsoleView`)**: Responsible for console display, menu output, and user input collection. Utilises the `MenuOption` enum.
* **Controller (`AppController`)**: Receives menu choices, delegates execution to service objects, and passes results back to the view.
* **Model &amp; Services (`Employee`, `EmployeeTree`, `MergeSorter`, `BinarySearcher`, `FileLoader`, `InputValidator`)**: Encapsulates core business data, algorithms, file reading, and validation logic.
* **Enumerations (`MenuOption`, `ManagerType`, `Department`)**: Constrains user selections to valid system states.

---

## Validation &amp; Rule Enforcement

* **Name Validation**: Validates full names (letters, apostrophes, and hyphens only) and rejects duplicate entries.
* **Enumerated Domains**: Enforces existing choices for manager levels and departments.
* **Sorting Pre-requisite**: Ensures data is sorted prior to performing binary searches.

---

## 📁 Repository Structure

CA2-EmployeeHierarchy/
├── src/
│   └── main/
│       └── java/               # MVC source packages
├── Applicants_Form.txt         # Initial employee data source
├── CA 2 - Algorithms...ppt     # Poster presentation document
├── pom.xml                     # Maven project configuration
└── README.md                   # Project documentation


## Future Improvements

* Implement file persistence to save newly added records back to disk.
* Implement a Graphical User Interface (GUI).
* Optimise tree node insertion to constant time using an open-node tracking queue.

---

## 📚 References

* Cormen, T. H., Leiserson, C. E., Rivest, R. L. and Stein, C. (2009) *Introduction to Algorithms*. 3rd edn. MIT Press.
* Goodrich, M. T., Tamassia, R. and Goldwasser, M. H. (2014) *Data Structures and Algorithms in Java*. 6th edn. Wiley.
