// import static org.junit.jupiter.api.Assertions.assertEquals; import org.junit.jupiter.api.Test;
import java.util.Scanner;
public class Main {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);

            System.out.println("Wybierz działanie:");
            System.out.println("1 – a do kwadratu");
            System.out.println("2 – (a / b) * c");
            System.out.println("3 – pole prostokąta (a * b)");
            System.out.println("4 – pole trójkąta (wzór Herona)");
            System.out.print("Twój wybór: ");
            int wybor = scanner.nextInt();

            System.out.print("Podaj a: ");
            double a = scanner.nextDouble();
            System.out.print("Podaj b: ");
            double b = scanner.nextDouble();
            System.out.print("Podaj c: ");
            double c = scanner.nextDouble();

            double wynik = 0;
            boolean poprawne = true;

            switch (wybor) {
                case 1:
                    wynik = a * a;
                    break;
                case 2:
                    if (b == 0) {
                        System.out.println("Błąd: nie można dzielić przez 0!");
                        poprawne = false;
                    } else {
                        wynik = (a / b) * c;
                    }
                    break;
                case 3:
                    wynik = a * b;
                    break;
                case 4:
                    double p = (a + b + c) / 2; 
                    double heron = p * (p - a) * (p - b) * (p - c);

                    if (heron <= 0) {
                        System.out.println("Błąd: z podanych boków nie da się utworzyć trójkąta!");
                        poprawne = false;
                    } else {
                        wynik = Math.sqrt(heron);
                    }
                    break;
                default:
                    System.out.println("Niepoprawny wybór!");
                    poprawne = false;
            }

            if (poprawne) {
                System.out.println("Wynik: " + wynik);
            }

            scanner.close();
        }
    }
