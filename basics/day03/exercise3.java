package basics.day03;
//创建一个HashMap<String, List<Student>>，键为班级名称，值为对应的学生列表。要求：
//添加两个班级（如"A班"和"B班"），每个班级3名学生。
//根据输入的班级名，输出该班学生平均成绩。

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;

public class exercise3 {
   public static void main(String[] args){
       Scanner read=new Scanner(System.in);
       HashMap<String, List<Student>> classes=new HashMap<>();

       List<Student> classA=new ArrayList<>();
       classA.add(new Student("alex",99,20));
       classA.add(new Student("alan",88,21));
       classA.add(new Student("mike",78,22));
       classes.put("1班",classA);

       List<Student> classB =new ArrayList<>();
       classB.add(new Student("ami",90,20));
       classB.add(new Student("kimi",81,21));
       classB.add(new Student("holo",76,22));
       classes.put("2班", classB);

       System.out.println("请输入要查询的班级");
       String className=read.nextLine();
       //根据用户的输入，在classes集合里面找到符合要求的学生列表
       List<Student> students=classes.get(className);
       if(students!=null) {
           int sum = 0;
           for (Student student : students) {
               sum = sum + student.getScore();
           }
           double average_score = (double) sum / students.size();
           System.out.printf("%s的平均成绩是：%.2f%n", className, average_score);
       }
       else System.out.println("请输入正确的班级名");
   }
}
