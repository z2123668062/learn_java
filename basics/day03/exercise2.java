package basics.day03;

import java.util.TreeSet;

//定义一个Student类（包含name、score属性），使用TreeSet<Student>按成绩从高到低排序。要求：
//实现Comparable<Student>接口。
//添加3个学生对象并输出排序结果。
class Student implements Comparable<Student>{
    private String name;
    private int score;
    private int age;

    public Student(String name,int score,int age){
        this.name=name;
        this.score=score;
        if(age>=0) this.age=age;
    }

    @Override
    public int compareTo(Student other){
        return Integer.compare(other.score, this.score);
    }

    @Override
    public String toString(){
        return name+"("+score+")";
    }
    public int getScore(){
        return score;
    }
}
public class exercise2 {
    public static void main(String[] args){
        TreeSet<Student> students=new TreeSet<>();
        students.add(new Student("alex",99,20));
        students.add(new Student("mike",80,21));
        students.add(new Student("alan",88,30));
        for (Student student :students){
            System.out.println(student);
        }
    }
}
//TreeSet的排序依赖：元素必须实现Comparable接口，否则无法排序（抛异常）；
//compareTo方法是排序规则的核心：返回值的正负零决定元素的前后位置；
//降序排序的技巧：交换this和other的属性位置（如other.score vs this.score）；
//Integer.compare(a,b)的优势：比直接写a - b更安全（避免整数溢出，比如a=Integer.MAX_VALUE、b=-1时，a-b会溢出，而compare不会）。
//补充：如果成绩相同怎么办？
//当前代码中，若两个学生成绩相同，compareTo返回 0，TreeSet会认为这两个对象 “相等”，只会保留一个（去重）。如果想让成绩相同的学生都保留，且按姓名排序，可以修改compareTo