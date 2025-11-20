package basics.day02;
//定义Animal类和Dog类，要求：
//Animal有方法makeSound()（输出“Animal sound”）。
//Dog继承Animal并重写makeSound()（输出“Woof!”）。
//在Main类中用Animal引用调用Dog对象的方法。
class Animal{
    void makeSound(){
        System.out.println("Animal sound");
    }
}
class Dog extends Animal{
    @Override
    void makeSound(){
        System.out.println("Woof!");
    }
}
public class exercise3 {
    public static void main(String[] args){
        Animal dog1=new Dog();
        dog1.makeSound();
    }
}
