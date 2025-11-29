import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Moi ban nhap chieu rong: ");
        float width = sc.nextFloat();
        System.out.print("Moi ban nhap chieu cao: ");
        float height = sc.nextFloat();
        float area = width * height;
        float perimeter = 2 * (width + height);
        System.out.println("area = " + area);
        System.out.println("perimeter = " + perimeter);
    }
}