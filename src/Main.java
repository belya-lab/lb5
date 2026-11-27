public class Main {
    public static void main(String[] args) {
        Cinema cinema = new Cinema("Аватар", 500);
        Concert concert = new Concert("Рок-концерт", 3000);
        Train train = new Train("Москва — Казань", 4000);

        Ticket[] tickets = {cinema, concert, train};
        Printable[] printable = {cinema, concert, train};
        Cancelable[] cancelable = {cinema, concert, train};
        TicketService service = new TicketService(printable, cancelable);

        Calculation anonymous = new Calculation() {
            @Override
            public double calculate(Ticket ticket) {
                return ticket.refundAmount();
            }
        };
        Calculation lambda = ticket -> ticket.refundAmount();

        double sum1 = service.calculateTotal(tickets, anonymous);
        double sum2 = service.calculateTotal(tickets, lambda);
        System.out.printf("Анонимный класс: %.2f%n", sum1);
        System.out.printf("Лямбда: %.2f%n", sum2);
        System.out.println("Суммы совпадают: " + (Double.compare(sum1, sum2) == 0));

        double threshold1 = 1000;
        double threshold2 = 2000;
        Selection selection1 = ticket -> ticket.refundAmount() > threshold1;
        Selection selection2 = ticket -> ticket.refundAmount() > threshold2;

        System.out.println("\nВозврат больше " + threshold1 + ":");
        service.printSelected(tickets, selection1);
        System.out.println("\nВозврат больше " + threshold2 + ":");
        service.printSelected(tickets, selection2);

        System.out.println();
        Runnable report = service::printReport;
        report.run();
    }
}
