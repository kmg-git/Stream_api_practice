public class Student {
    String name;
    int score;

    public Student(String name, int score) {
        this.name = name;
        this.score = score;
    }

    public int getScore() {
        return score;
    }

    public void introduce() {
        System.out.println("안녕하세요, " + name + "입니다. 점수는 " + score + "점입니다.");
    }
}