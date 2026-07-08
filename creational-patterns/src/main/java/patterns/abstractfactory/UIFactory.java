package patterns.abstractfactory;

/**
 * ABSTRACT FACTORY — "A whole matching furniture set."
 *
 * Problem:  You need a FAMILY of related objects that must work together (UI kit, DB drivers).
 * Trick:    One factory creates Button + Checkbox that belong to the same "theme."
 *
 * Memory hook: IKEA sells a matching sofa + table + lamp set. You don't mix IKEA sofa with
 *              random lamp — you pick one factory (IKEA or West Elm) and get a consistent set.
 */
public interface UIFactory {
    Button createButton();
    Checkbox createCheckbox();
}
