package ua.edu.ucu.apps.orders.order;

import java.io.PrintStream;

/** An observer of our own: writes a log line for every status change. Order does not know about it. */
public class LoggingOrderObserver implements OrderObserver {
    private final PrintStream out;

    public LoggingOrderObserver() {
        this(System.out);
    }

    public LoggingOrderObserver(PrintStream out) {
        this.out = out;
    }

    @Override
    public void update(Order order, OrderStatus status) {
        out.println("[order-log] Order #" + order.getId() + " -> " + status);
    }
}
