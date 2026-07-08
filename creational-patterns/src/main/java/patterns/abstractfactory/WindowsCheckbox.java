package patterns.abstractfactory;

public class WindowsCheckbox implements Checkbox {
    @Override
    public void toggle() {
        System.out.println("Windows checkbox toggled ☑");
    }
}
