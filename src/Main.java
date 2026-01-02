import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Rectangle retangulo;
        retangulo = new Rectangle();

        System.out.println("Enter rectangle width and height: ");
        retangulo.width = sc.nextDouble();
        retangulo.height = sc.nextDouble();
        System.out.printf("AREA: %.2f%n", retangulo.area());
        System.out.printf("PERIMETER: %.2f%n", retangulo.perimeter());
        System.out.printf("DIAGONAL: %.2f%n", retangulo.diagonal());

    }
}