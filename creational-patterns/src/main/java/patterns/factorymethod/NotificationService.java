package patterns.factorymethod;

/**
 * FACTORY METHOD — "Subclasses pick the product."
 *
 * Problem:  Base code shouldn't care WHICH concrete type gets created.
 * Trick:    Parent defines createX(); each child returns a different product.
 *
 * Memory hook: A pizza shop base class says "makePizza()" — NY shop makes thin crust,
 *              Chicago shop makes deep dish. Same workflow, different product.
 */
public abstract class NotificationService {

    // Template: the workflow stays the same
    public void notifyUser(String message) {
        Notification notification = createNotification(); // ← child decides
        notification.send(message);
    }

    // Factory method — each subclass fills this in
    protected abstract Notification createNotification();
}
