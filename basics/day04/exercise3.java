package basics.day04;
//创建文件notes/day3_summary.txt，写入当天的学习笔记摘要（如“Day 3: 学习了集合框架和泛型”）。
//读取文件内容并输出到控制台。
import java.io.*;
public class exercise3 {
    public static void main(String[] args){
        String filePath="E:\\learn_java\\basics\\day04\\notes\\day3_summary.txt";
        String content="Day 3: 学习了集合框架和泛型";

        try(BufferedWriter writer = new BufferedWriter(new FileWriter(filePath)) ){
            writer.write(content);
            System.out.println("文件写入完成");
        }catch (IOException e){
            System.out.println("写入失败"+e.getMessage());
        }

        try(BufferedReader reader=new BufferedReader(new FileReader(filePath))){
            String line;
            System.out.println("文件内容：");
            while((line=reader.readLine())!=null){
                System.out.println(line);
            }
        } catch (IOException e){
            System.out.println("读取失败"+e.getMessage());
        }
    }
}
