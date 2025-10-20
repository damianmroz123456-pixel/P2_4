import java.util.Scanner;
  public class Main {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    System.out.print("Podaj a: ");
    double a = input.nextDouble();
    System.out.print("Podaj b: ");
    double b = input.nextDouble();
    System.out.print("Podaj c: ");
    double c = input.nextDouble();
    System.out.println("Tryby Kalkulatora:");
    System.out.println("1. a^2");
    System.out.println("2. a/b*c");
    System.out.println("3. Pole Prostokata");
    System.out.println("4. Pole trojkata ze wzoru herona");
    System.out.print("Wybierz Tryb: ");
    int tryb = input.nextInt();
    switch (tryb) {
      case 1:
        double wynik1 = a * a;
        System.out.println("wynik: " + wynik1);
        break;
      case 2:
        double wynik2 = a / b * c;
        System.out.println("Wynik: " + wynik2);
        break;
      case 3:
        double wynik3 = a * b;
        System.out.println("wynik: " + wynik3);
        break;
      case 4:
        double p = (a + b + c) / 2;
        double wynik4 = Math.sqrt(p * (p - a) * (p - b) * (p - c));
        System.out.println("wynik: " + wynik4);
        break;
    }
        input.close();
    }
  }