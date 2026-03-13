import java.util.Scanner;

public class WhileLoop {
    void main(){
        Scanner scanner = new Scanner(System.in);
        int age = -1;

        while (age <0 || age >150) {
            IO.print("กรุณากรอกอายุ (0-150 ปี)");
            age= scanner.nextInt();
            }
        IO.println("ลงทะเบียนสำเร็จ");
        IO.print("อายุของคุณคือ " +age+ "ปี");
        scanner.close();
    }
}
