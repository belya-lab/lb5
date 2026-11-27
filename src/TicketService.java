class TicketService {
    private final Printable[] printable;
    private final Cancelable[] cancelable;

    public TicketService(Printable[] printable, Cancelable[] cancelable) {
        this.printable = printable;
        this.cancelable = cancelable;
    }

    public double totalRefund(Cancelable[] tickets) {
        double sum = 0;
        for (Cancelable ticket : tickets) {
            sum += ticket.refundAmount();
        }
        return sum;
    }

    public double calculateTotal(Ticket[] tickets, Calculation calculation) {
        double sum = 0;
        for (Ticket ticket : tickets) {
            sum += calculation.calculate(ticket);
        }
        return sum;
    }

    public void printSelected(Ticket[] tickets, Selection selection) {
        for (Ticket ticket : tickets) {
            if (selection.test(ticket)) {
                System.out.printf("%s | Возврат: %.2f%n",
                        ticket.name, ticket.refundAmount());
            }
        }
    }

    public void printReport() {
        System.out.println("Отчёт по билетам:");
        for (Printable ticket : printable) {
            ticket.print();
            ticket.printSeparator();
        }
        System.out.printf("Общая сумма возврата: %.2f%n", totalRefund(cancelable));
    }
}
