public class Main {
    public static void main(String[] args) {
        /// Task 1
        for (byte i = 1; i < 11; i++) {
            System.out.print(i + " ");
        }
        System.out.println();

        /// Task 2
        for (byte i = 10; i > 0; i--) {
            System.out.print(i + " ");
        }
        System.out.println();

        /// Task 3
        for (byte i = 0; i < 17; i += 2) {
            System.out.print(i + " ");
        }
        System.out.println();

        /// Task 4
        for (byte i = 10; i > -11; i--) {
            System.out.print(i + " ");
        }
        System.out.println();

        /// Task 5
        for (short i = 1904; i < 2096; i += 4) {
            System.out.print(i + " ");
        }
        System.out.println();

        /// Task 6
        System.out.println("7 14 21 28 35 42 49 56 63 70 77 84 91 98");

        /// Task 7
        System.out.println("1 2 4 8 16 32 64 128 256 512");

        /// Task 8
        double bank = 0;
        for (byte i = 1; i <= 12; i++) {
            bank += 29000;
            System.out.println("Месяц " + i + ", сумма накоплений равна " + bank + " рублей");
        }
        System.out.println();

        ///  Task 9
        bank = 0;
        for (byte i = 1; i <= 12; i++) {
            bank *= 1.01;
            bank += 29000;
            System.out.println("Месяц " + i + ", сумма накоплений равна " + bank + " рублей");
        }
        System.out.println();

        /// Task 10
        String text = String.format("2*1=2%n2*2=4%n2*3=6%n2*4=8%n2*5=10%n2*6=12%n2*7=14%n2*8=16%n2*9=18%n2*10=20");
        System.out.println(text);
        text = null;
    }
}
