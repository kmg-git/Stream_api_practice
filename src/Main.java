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


        List<Student> students = new ArrayList<>(List.of(
                new Student("철수", 85),
                new Student("영희", 95),
                new Student("민수", 70)
        ));

        System.out.println("=== 정렬 — 람다 ===");
        students.sort((a, b) -> a.getScore() - b.getScore());
        students.forEach(s -> System.out.println(s.name + ": " + s.score));

        System.out.println("=== 정렬 — 메서드 참조 (Student::getScore) ===");
        students.sort(Comparator.comparing(Student::getScore));
        students.forEach(s -> System.out.println(s.name + ": " + s.score));

        System.out.println("=== 특정 객체의 인스턴스 메서드 참조 ===");
        Student chulsoo = students.get(0);
        Runnable r1 = () -> chulsoo.introduce();   // 람다
        Runnable r2 = chulsoo::introduce;           // 메서드 참조 (완전히 같은 뜻)
        r1.run();
        r2.run();

        System.out.println("=== 불특정 객체의 인스턴스 메서드 참조 ===");
        students.forEach(s -> s.introduce());       // 람다
        students.forEach(Student::introduce);        // 메서드 참조 (완전히 같은 뜻)

    }
}