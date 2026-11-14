import java.util.Optional;

public class Learning23_OptionalForNullSafety {

    public static void main(String[] args) {
        /// Optional<T> is a Java container that represents a value that may or may not be
        // present (used for null-safety). Unlike Dart's nullable types (String?), Java's
        // Optional explicitly wraps a value that might be absent.

        // NOTE: Use Optional primarily as a method/function return type when a result might
        // be absent

        /// Creating an Optional, three ways:

        // A. Optional.of
        // Used when we’re certain the value is NOT null. Passing null throws NullPointerException
        Optional<String> name = Optional.of("Nazmul");

        System.out.println(name); // Optional[Nazmul]

        // B. Optional.ofNullable()
        // Used when the value might be null
        // - If name has a value -> Optional contains it
        // - If name is null -> Optional becomes empty
        String name2 = null;

        Optional<String> result = Optional.ofNullable(name2);

        System.out.println(result);

        // C. Optional.empty():
        // Creates an Optional containing no value
        Optional<String> name3 = Optional.empty();

        System.out.println(name3);

        /// Checking whether a value exists
        // Two commonly used methods:
        // - isPresent() → returns true if a value exists.
        // - isEmpty() → returns true if no value exists.
        Optional<String> name4 = Optional.of("John");

        System.out.println(name4.isPresent()); // true
        System.out.println(name4.isEmpty());  // false

        // We can also use ifPresent(), it executes the lambda only if a value exists:
        name4.ifPresent(System.out::println);

        /// Getting values: orElse(), orElseGet(), orElseThrow()

        // A. orElse(), Provide a fallback
        // if a value exists, return it. Otherwise, return "Guest"
        Optional<String> name5 = Optional.empty();

        String result2 = name5.orElse("Guest");
        System.out.println(result2);

        // B. orElseGet(), Generate a fallback
        // The Supplier function interface executes only when the Optional is empty
        String result3 = name5.orElseGet(() -> "Guest");
        System.out.println(result3);

        // C. orElseThrow(), Throw an exception if empty
        // Useful when a value is mandatory
        String result4 = name5.orElseThrow(
                () -> new RuntimeException("Name not found")
        );

        System.out.println(result4);

        /// Functional Operations (map(), filter())

        // A. map(), Transform the contained value
        // if the Optional is empty, map() doesn't execute the transformation and returns
        // an empty Optional
        Optional<String> userName = Optional.of("Nazmul");

        Optional<String> upper = userName.map(String::toUpperCase);
        System.out.println(upper.orElse("Guest"));

        // B. filter(), Keep a value only if it satisfies a condition
        // If the condition is true → retains the value. But if false → returns an empty Optional.
        Optional<Integer> age = Optional.of(25);

        Optional<Integer> result5 = age.filter(a -> a >= 18);
        System.out.println(result5);

        /// Optional Chaining (Combining map())
        // Optional makes nested null checks cleaner. If user, address, or city is null, the chain
        // safely becomes empty. This is one of the most useful applications of Optional.
        User user = new User("Noakhali");
        Optional.ofNullable(user)
                .map(u -> u.address)
                .map(a -> a.city)
                .ifPresent(System.out::println);

        /// IMPORTANT CONCEPT:
        // Optional<String> is not the same as String. It is a wrapper object that explicitly
        // represents presence or absence. Best practices:
        // - Use Optional primarily as a method/function return type when a result might be absent.
        // - Don't use Optional everywhere. Avoid unnecessary wrapping.
        // - Avoid calling .get() without checking whether a value exists.
        // - Don't use Optional as a replacement for every nullable variable.
        // - Avoid using Optional as an object’s field/property or method parameter in typical Spring Boot applications.
    }

}
