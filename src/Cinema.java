class Cinema extends Ticket implements Printable, Cancelable {
    public Cinema(String name, double price) {
        super(name, price);
    }

    @Override
    public double refundAmount() {
        return price * 0.8;
    }

    @Override
    public void print() {
        System.out.printf("Кино: %s | Цена: %.2f | Возврат: %.2f%n",
                name, price, refundAmount());
    }
}
