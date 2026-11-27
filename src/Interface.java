@FunctionalInterface
interface Calculation {
    double calculate(Ticket ticket);
}

interface Cancelable {
    double refundAmount();
}

interface Printable {
    void print();

    default void printSeparator() {
        System.out.println("--------------------------------");
    }
}
@FunctionalInterface
interface Selection {
    boolean test(Ticket ticket);
}