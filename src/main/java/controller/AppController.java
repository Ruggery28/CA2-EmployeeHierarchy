/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import model.Department;
import model.Employee;
import model.EmployeeTree;
import model.ManagerType;
import service.BinarySearcher;
import service.EmployeeFactory;
import service.FileLoader;
import service.InputValidator;
import service.MergeSorter;
import view.ConsoleView;
import view.MenuOption;
import static view.MenuOption.ADD_RECORDS;
import static view.MenuOption.CREATE_TREE;
import static view.MenuOption.EXIT;
import static view.MenuOption.SEARCH;
import static view.MenuOption.SORT;

/**
 *
 * @author Ruggery
 */
/* The CONTROLLER: receives the user's choice from the view, asks the
model/services to do the work, and hands the result back to the view. It
contains no algorithm and no System.out of its own. */
public class AppController {

    private static final String DEFAULT_FILE_NAME = "Applicants_Form.txt";
    private static final int SORT_DISPLAY_LIMIT = 20;
    private static final int MIN_TREE_RECORDS = 20;

    private final ConsoleView view;
    private final String defaultFileName;
    private List<Employee> employees = new ArrayList<>();
    private boolean sorted = false;
    private final List<Employee> newRecords = new ArrayList<>();

    public AppController(ConsoleView view, String defaultFileName) {
        this.view = view;
        this.defaultFileName = defaultFileName;
    }

    public void run() {
        loadEmployees();

        boolean running = true;
        while (running) {
            MenuOption option = view.askMenuOption();
            view.showMessage(option.getLabel() + " selected");

            switch (option) {
                case SORT ->
                    handleSort();
                case SEARCH ->
                    handleSearch();
                case ADD_RECORDS ->
                    handleAddRecords();
                case CREATE_TREE ->
                    handleCreateTree();
                case EXIT ->
                    running = false;
            }
        }
        view.showMessage("Goodbye!");
    }

    // ---------- load ----------
    private void loadEmployees() {
        while (employees.isEmpty()) {
            String fileName = view.askFileName(defaultFileName);
            try {
                employees = FileLoader.loadEmployees(fileName);
                if (employees.isEmpty()) {
                    view.showError("The file was read but it has no valid employee rows.");
                } else {
                    view.showMessage("File read successfully (" + employees.size() + " employees loaded)");
                }
            } catch (IOException e) {
                view.showError("Could not read '" + fileName
                        + "'. Check the name and that the file is in the project folder.");
            }
        }
    }

    // ---------- sort ----------
    private void handleSort() {
        employees = MergeSorter.mergeSort(employees);
        sorted = true;
        view.showNames("First " + SORT_DISPLAY_LIMIT + " names in alphabetical order:",
                employees, SORT_DISPLAY_LIMIT);
    }

    // Binary search only works on a sorted list, so sort first if the user skipped SORT.
    private void ensureSorted() {
        if (!sorted) {
            view.showMessage("The list was not sorted yet, so it is being sorted first (binary search needs a sorted list).");
            employees = MergeSorter.mergeSort(employees);
            sorted = true;
        }
    }

    // ---------- search ----------
    private void handleSearch() {
        ensureSorted();
        String name = InputValidator.normalizeName(view.askSearchName());
        if (name.isEmpty()) {
            view.showError("Please type a name to search for.");
            return;
        }

        Optional<Employee> result = BinarySearcher.findByName(employees, name);
        if (result.isPresent()) {
            view.showSearchResult(result.get());
        } else {
            view.showMessage("No employee named '" + name + "' was found.");
        }
    }

    // ---------- add records ----------
    private void handleAddRecords() {
        ensureSorted();

        boolean addAnother = true;
        while (addAnother) {
            String name = askValidName();
            ManagerType managerType = askValidManagerType();
            Department department = askValidDepartment();

            Employee created = EmployeeFactory.createNew(employees, name, managerType, department);
            employees.add(created);
            employees = MergeSorter.mergeSort(employees);   // keep the list sorted for the next search
            newRecords.add(created);

            view.showMessage("Record added. The list now has " + employees.size() + " employees.");
            view.showEmployeeDetails("New records added so far:", newRecords);
            addAnother = view.askYesNo("Add another record?");
        }
    }

    private String askValidName() {
        while (true) {
            String name = InputValidator.normalizeName(view.askNewName());

            Optional<String> problem = InputValidator.validateName(name);
            if (problem.isPresent()) {
                view.showError(problem.get());
                continue;
            }
            if (BinarySearcher.findByName(employees, name).isPresent()) {
                view.showError("An employee named '" + name + "' already exists.");
                continue;
            }
            return name;
        }
    }

    private ManagerType askValidManagerType() {
        while (true) {
            Optional<ManagerType> type = InputValidator.parseManagerType(view.askManagerTypeChoice());
            if (type.isPresent()) {
                return type.get();
            }
            view.showError("That manager type doesn't exist. Choose one from the list.");
        }
    }

    private Department askValidDepartment() {
        while (true) {
            Optional<Department> department = InputValidator.parseDepartment(view.askDepartmentChoice());
            if (department.isPresent()) {
                return department.get();
            }
            view.showError("That department doesn't exist. Choose one from the list.");
        }
    }

    // ---------- binary tree ----------
    private void handleCreateTree() {
        if (employees.size() < MIN_TREE_RECORDS) {
            view.showError("The tree needs at least " + MIN_TREE_RECORDS + " employees, but only "
                    + employees.size() + " are loaded.");
            return;
        }

        // Highest rank first, so the Store Director becomes the root of the hierarchy.
        List<Employee> byRank = MergeSorter.mergeSort(employees, Employee.BY_RANK_THEN_NAME);

        EmployeeTree tree = new EmployeeTree();
        for (Employee employee : byRank) {
            tree.insert(employee);
        }
        view.showTree(tree.levels(), tree.height(), tree.countNodes());
    }
}
