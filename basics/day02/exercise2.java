package basics.day02;
//修改Student类，要求：
//age属性为private，通过setAge(int age)设置，确保年龄≥0。
//getAge()返回年龄。
class Student{
    private final String name;
    private int age;
    public void setAge(int age){
        if(age>=0){
            this.age=age;
        }
        else System.out.println("年龄输入不合法");
    }
    public int getAge(){
        return this.age;
    }
    public Student(String name){
        this.name=name;
    }

    @Override
    public String toString() {
        return name;
    }
}
public class exercise2 {
    public static void main(String[] args){
        Student alex=new Student("alex");
        int age_alex=20;
        alex.setAge(age_alex);
        System.out.println(alex+"年龄是："+alex.getAge());
    }
}
