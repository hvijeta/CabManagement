package patterns.abstractfactory;

public class MacCheckbox implements Checkbox {
    @Override
    public void toggle() {
        System.out.println("Mac checkbox toggled ✓");
    }
}
