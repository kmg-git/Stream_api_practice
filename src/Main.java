import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;

//TIP 코드를 <b>실행</b>하려면 <shortcut actionId="Run"/>을(를) 누르거나
// 에디터 여백에 있는 <icon src="AllIcons.Actions.Execute"/> 아이콘을 클릭하세요.
public class Main {
    public static void main(String[] args) {

        List<String> names = List.of("김철수", "영희", "민수", "영희", "지원");

        names.stream()
                .filter(name -> name.matches("^[가-힣]{2}"))  // 조건에 맞는 것만 통과
                .map(String::toUpperCase)              // 각 요소를 변환
                .distinct()                             // 중복 제거
                .sorted(Comparator.naturalOrder())                                // 정렬
                .forEach(System.out::println);



        int totalLength = names.stream()
                .mapToInt(String::length)
                .reduce(0, (sum, len) -> sum + len);

        System.out.println(totalLength);

    }
}