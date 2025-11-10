public class TestPolymorphism {
    public static void main(String[] args) {
        Printer canon = new Cannon();
        Printer epson = new Epson();
        Printer brother = new Brother();

        canon.print();
        epson.print();
        brother.print();
    }
}
