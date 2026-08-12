import java.util.*;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.stream.Collectors;

//TIP 코드를 <b>실행</b>하려면 <shortcut actionId="Run"/>을(를) 누르거나
// 에디터 여백에 있는 <icon src="AllIcons.Actions.Execute"/> 아이콘을 클릭하세요.
public class Main {
    public static void main(String[] args) {

        List<Order> orders = List.of(
                new Order("철수", "소설", 15000, 2),
                new Order("영희", "자기계발", 32000, 1),
                new Order("민수", "소설", 12000, 3),
                new Order("철수", "역사", 21000, 1),
                new Order("지원", "자기계발", 28000, 2),
                new Order("영희", "소설", 15000, 1)
        );

        Map<String, Integer> nameMap = orders.stream()
                .collect(Collectors.groupingBy(
                        order -> order.getCustomerName(),Collectors.summingInt(order -> order.getQuantity() * order.getPrice())
                        )
                );


        List<Map.Entry<String,Integer>> list = new ArrayList<>(nameMap.entrySet());

        list.sort(Map.Entry.<String, Integer>comparingByValue().reversed());

        System.out.println(list);

        //List<Map> sort = categoryMap.


        //System.out.println(categoryMap);






    }
}