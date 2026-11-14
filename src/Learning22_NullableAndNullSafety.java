import java.util.Arrays;
import java.util.Objects;
import java.util.Optional;

public class Learning22_NullableAndNullSafety {

    public static  void main (String [] args){
        /// In Java, null represents the absence of an object reference
        // Unlike Dart, Java does not have built-in null safety.
        // Reference types: Strings, Arrays, Classes, Interfaces, Enum etc. are nullable
        // by default unlike Dart where by default variables are non-nullable
        String name = null;
        int[] array = null;

        System.out.println(name); // null
        System.out.println(Arrays.toString(array)); // null

        /// But primitive types: int, float, double, boolean can't be null so Java provides
        // wrapper classes for primitive types
        // int      ->  Integer
        // double   ->  Double
        // float    ->  Float
        // boolean  ->  Boolean
        // long     ->  Long
        // These are needed:
        // - To represent nullable numbers (Integer age = null)
        // - To work with Java collections (List<Integer> instead of List<int>)
        // - To use object-based APIs and generic types
        Integer age = null;
        Double grade = null;
        Boolean isAdult = null;

        System.out.println(age);  // null
        System.out.println(grade);
        System.out.println(isAdult);

        /// Java automatically converts between them through Autoboxing and Unboxing
        // Autoboxing: int -> Integer, Integer age = 25;
        // Unboxing: Integer -> int, int myAge = age;


        /// Default values, we know Java initialize class field variables automatically
        // primitive types defaults to their values like:
        // - int -> 0
        // - boolean -> false
        // and reference types defaults to null
        // - String -> null
        // - Integer -> null

        /// =============================================================================

        /// Null Checks in Java
        // Null check is used to detect and prevent NullPointerException (NPE). A NullPointerException
        // occurs when we try to access a member (method or field) of a Reference Type that’s
        // null. name is null here and Java cannot call .length() on something doesn’t exist.
        // Therefore, it throws an NPE at runtime
        System.out.println(name.length()); // ❌ NullPointerException

        /// Basic Null Checks
        // Java uses ordinary if statements/guard clauses to check for null.
        if (name != null) {
            System.out.println(name);
        } else {
            System.out.println();
        }

        // Guard clauses are also a common way to prevent null-related errors. Instead of
        // nesting multiple if-else blocks, check for null and early and return
        printName(name);

        // null checks with multiple conditions, Java's && uses short-circuit evaluation.
        // If username == null is true, Java never evaluates username.isEmpty(). This prevents an NPE.
        String username = "Nazmul";

        if (username != null && !username.isEmpty()) {
            System.out.println(username);
        }

        /// =============================================================================

        /// Null-safe Access & Conditional Logic in Java
        // Java doesn't have a direct equivalent of Dart's (?.). Instead, we use if conditional checks,
        // guard clauses, and sometimes Optional. Consider accessing a user's address and then their city.
        // And any of these objects can be null. Then safe access:
        String city = null;

        User user = new User("Dhaka");

        if (user != null && user.address != null) {
            city = user.address.city;
        }

        System.out.println(city);


        // Java's && short-circuit evaluation ensures that the next conditions are checked only when previous
        // conditions are true. Java has both:
        // - &&	-> which behaves like Short-circuit AND
        // - &	-> which evaluates both conditions

        /// Using Optional (Functional Approach):
        // Java provides Optional<T> to represent a value that may or may not be present. It offers a cleaner
        // approach for chaining operations that might produce null (SEE BELOW)
        // - ofNullable() accepts a nullable object.
        // - map() accesses the next value if present.
        // - If any step produces null, the Optional becomes empty.
        // - ifPresent() executes only when a value exists
        Optional.ofNullable(user)
                .map(u -> u.address)
                .map(a -> a.city)
                .ifPresent(System.out::println);

        /// =============================================================================

        /// Null-coalescing Alternatives in Java
        // In Dart, we use ?? to provide fallback value when something is null. Java doesn’t have this it
        // provides alternatives:

        // ternary operator condition ? ... : ...
        System.out.println(name != null ? name : "Guest");

        // Objects.requireNonNullElse():
        // Java provides a built-in utility method for this too:
        // - If name isn't null → returns name
        // - If name is null → returns "Guest".
        // - If both are null → throws NullPointerException.
        String result = Objects.requireNonNullElse(name, "Guest");
        System.out.println(result);

        // Optional.orElse() (RECOMMENDED)
        Optional<String> name2 = Optional.empty();
        String result2 = name2.orElse("Guest");

        System.out.println(result2);

        /// Null-aware Assignment (??=)
        // Java doesn’t have Dart’s (??=) instead it uses conditional statements or use Objects.requireNonNullElse(…)
        String city2 = null;

        if (city2 == null) {
            city2 = "Dhaka";
        }

        System.out.println(city2);


    }

    // Guard Clause example
    public static void printName(String name) {

        if (name == null) {
            System.out.println("Name is missing");
            return;
        }

        System.out.println(name.toUpperCase());
    }

}

class Address {
    String city;

    Address(String city) {
        this.city = city;
    }
}

class User {
    Address address;

    User(String city) {
        this.address = new Address(city);
    }
}

