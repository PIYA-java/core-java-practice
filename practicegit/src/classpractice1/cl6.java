package classpractice1;

import java.util.Optional;

public class cl6 {

	public static void main(String[] args) {
        Optional<Integer> op = Optional.of(25);

        // 1. orElse()
        System.out.println("orElse(): " + op.orElse(0));

        // 2. orElseGet()
        System.out.println("orElseGet(): " + op.orElseGet(() -> 100));

        // 3. or()
        System.out.println("or(): " +
                Optional.<Integer>empty().or(() -> Optional.of(50)));

        // 4. ifPresent()
        op.ifPresent(i -> System.out.println("ifPresent(): " + i));

        // 5. ifPresentOrElse()
        op.ifPresentOrElse(
                i -> System.out.println("ifPresentOrElse(): " + i),
                () -> System.out.println("No value present")
        );

        // 6. filter()
        System.out.println("filter(): " + op.filter(i -> i > 20));

        // 7. flatMap()
        System.out.println("flatMap(): " +
                op.flatMap(i -> Optional.of(i * 2)));

        // 8. isEmpty()
        System.out.println("isEmpty(): " + op.isEmpty());

        // 9. isPresent()
        System.out.println("isPresent(): " + op.isPresent());
    }
}

	
