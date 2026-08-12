import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;

//TIP 코드를 <b>실행</b>하려면 <shortcut actionId="Run"/>을(를) 누르거나
// 에디터 여백에 있는 <icon src="AllIcons.Actions.Execute"/> 아이콘을 클릭하세요.
public class Main {
    public static void main(String[] args) {
        Function<Integer, Integer> doubleIt = x -> x * 2;
        System.out.println("doubleIt.apply(5) = " + doubleIt.apply(5));

        Function<Integer, Integer> square = x -> x * x;
        System.out.println("square.apply(4) = " + square.apply(4));

        Consumer<String> printer = name -> System.out.println("안녕, " + name);
        printer.accept("철수");

        Supplier<String> greeting = () -> "환영합니다";
        System.out.println(greeting.get());

        // 메서드 참조로 같은 걸 표현하면
        Consumer<String> printerRef = System.out::println;
        printerRef.accept("메서드 참조로 출력");

    }
}