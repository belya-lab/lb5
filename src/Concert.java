class Concert extends Ticket implements Printable, Cancelable {
    public Concert(String name, double price) {
        super(name, price);
    }

    @Override
    public double refundAmount() {
        return price * 0.5;
    }

    @Override
    public void print() {
        System.out.printf("Концерт: %s | Цена: %.2f | Возврат: %.2f%n",
                name, price, refundAmount());
    }
}
