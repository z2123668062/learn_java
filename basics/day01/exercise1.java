package basics.day01;
//四则运算和类型转换
public class exercise1 {
    public static void main(String[] args){
        int num1=25;
        int num2=4;
        System.out.println("Sum:" + (num1+num2));
        System.out.println("Difference:"+(num1-num2));
        System.out.println("Product:"+(num1*num2));
        System.out.println("Quotient(float):"+((double)num1/num2));
        System.out.println("Is divisible?"+(num1%num2 ==0));
    }
}