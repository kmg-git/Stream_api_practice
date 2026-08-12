import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collectors;

//TIP 코드를 <b>실행</b>하려면 <shortcut actionId="Run"/>을(를) 누르거나
// 에디터 여백에 있는 <icon src="AllIcons.Actions.Execute"/> 아이콘을 클릭하세요.
public class Main {
    public static void main(String[] args) {

        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20);

        List<Integer> list = numbers.stream().
                filter(n -> n%2 == 0).
                map(n -> (int) Math.pow(n,2)).
                filter(n -> n>=50).
                sorted(Comparator.reverseOrder()).
                skip(1).
                limit(3).
                collect(Collectors.toList());

        double re = numbers.stream().
                filter(n -> n%2 == 0).
                mapToInt(n ->(int) Math.pow(n,2)).
                filter(n -> n>=50).
                summaryStatistics().getCount();
                //???;

        System.out.println(re);


    }
}