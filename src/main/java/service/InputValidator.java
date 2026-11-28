/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

import java.util.Optional;
import java.util.regex.Pattern;
import model.Department;
import model.ManagerType;

/**
 *
 * @author Ruggery
 */

/* All the rules for what the user is allowed to type. It never prints: it only
answers "is this valid?" and the controller decides what to show.*/
public class InputValidator {

    private static final int MAX_NAME_LENGTH = 50;

    // At least two words (first and last name). Letters, apostrophes, hyphens and dots only.
    private static final Pattern NAME_PATTERN
            = Pattern.compile("^\\p{L}[\\p{L}'\\-.]*(?: \\p{L}[\\p{L}'\\-.]*)+$");

    // Cleans the raw text: curly apostrophes become straight ones, spaces are trimmed and collapsed.
    public static String normalizeName(String rawName) {
        if (rawName == null) {
            return "";
        }
        return rawName
                .replace('\u2019', '\'')
                .replace('\u2018', '\'')
                .trim()
                .replaceAll("\\s+", " ");
    }

    // Returns an error message, or an empty Optional when the name is valid.
    public static Optional<String> validateName(String name) {
        if (name.isEmpty()) {
            return Optional.of("The name can't be empty.");
        }
        if (name.length() > MAX_NAME_LENGTH) {
            return Optional.of("The name must be at most " + MAX_NAME_LENGTH + " characters.");
        }
        if (!NAME_PATTERN.matcher(name).matches()) {
            return Optional.of("Enter first and last name using letters, spaces, apostrophes, hyphens or dots (for example Aoife Murphy).");
        }
        return Optional.empty();
    }

    // Accepts the number shown in the list (1-based) or the label typed by the user.
    public static Optional<ManagerType> parseManagerType(String input) {
        String text = input.trim();
        ManagerType[] types = ManagerType.values();
        if (text.matches("\\d+")) {
            int index = Integer.parseInt(text) - 1;
            if (index >= 0 && index < types.length) {
                return Optional.of(types[index]);
            }
            return Optional.empty();
        }
        return ManagerType.fromLabel(text);
    }

    public static Optional<Department> parseDepartment(String input) {
        String text = input.trim();
        Department[] departments = Department.values();
        if (text.matches("\\d+")) {
            int index = Integer.parseInt(text) - 1;
            if (index >= 0 && index < departments.length) {
                return Optional.of(departments[index]);
            }
            return Optional.empty();
        }
        return Department.fromLabel(text);
    }
}
