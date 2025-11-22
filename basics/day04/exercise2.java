package basics.day04;
//定义一个方法divide(int a, int b)，当b=0时抛出自定义异常DivisionByZeroException。
//在main方法中调用此方法并捕获异常
class DivisionByZeroException extends Exception{
    public DivisionByZeroException(String message){
        super(message);
    }
}
public class exercise2 {
    public static int divide(int a,int b) throws DivisionByZeroException{
        if(b==0){
            throw new DivisionByZeroException("出错啦出错啦，零能当除数吗？");
        }
        return a/b;
    }
    public static void main(String[] args){
        try {
            System.out.println(divide(10,0));
        }
        catch (DivisionByZeroException e){
            System.out.println("捕获异常:"+e.getMessage());
        }
    }
}
