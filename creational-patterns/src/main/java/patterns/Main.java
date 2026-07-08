package patterns;

import patterns.abstractfactory.*;
import patterns.builder.Burger;
import patterns.factorymethod.EmailService;
import patterns.factorymethod.SmsService;
import patterns.prototype.Document;
import patterns.singleton.AppConfig;

/**
 * Run all 5 creational pattern demos in order.
 *
 * Compile:  find src/main/java -name "*.java" | xargs javac -d out
 * Run:      java -cp out patterns.Main
 */
public class Main {

    public static void main(String[] args) {
        System.out.println("=== CREATIONAL DESIGN PATTERNS — LIVE DEMOS ===\n");

        demoSingleton();
        demoFactoryMethod();
        demoAbstractFactory();
        demoBuilder();
        demoPrototype();

        System.out.println("\n=== DONE — review the output above while reading the cheat sheet ===");
    }

    private static void demoSingleton() {
        System.out.println("1. SINGLETON — one shared config");
        AppConfig a = AppConfig.getInstance();
        AppConfig b = AppConfig.getInstance();
        a.setTheme("dark");
        System.out.println("   a == b ? " + (a == b));           // true — same object
        System.out.println("   b theme  = " + b.getTheme());     // "dark" — shared state
        System.out.println();
    }

    private static void demoFactoryMethod() {
        System.out.println("2. FACTORY METHOD — subclass picks the product");
        new EmailService().notifyUser("Your order shipped!");
        new SmsService().notifyUser("Your order shipped!");
        System.out.println();
    }

    private static void demoAbstractFactory() {
        System.out.println("3. ABSTRACT FACTORY — matching product families");
        renderForm(new WindowsFactory());
        renderForm(new MacFactory());
        System.out.println();
    }

    private static void renderForm(UIFactory factory) {
        Button button = factory.createButton();
        Checkbox checkbox = factory.createCheckbox();
        button.click();
        checkbox.toggle();
    }

    private static void demoBuilder() {
        System.out.println("4. BUILDER — step-by-step construction");
        Burger simple = Burger.builder().build();
        Burger deluxe = Burger.builder()
                .bun("brioche")
                .patty("double beef")
                .cheese(true)
                .lettuce(true)
                .tomato(true)
                .build();
        System.out.println("   " + simple);
        System.out.println("   " + deluxe);
        System.out.println();
    }

    private static void demoPrototype() {
        System.out.println("5. PROTOTYPE — clone instead of rebuild");
        Document template = new Document("Invoice", "Amount: $100", "Admin");
        Document copy = template.clone();
        copy.setTitle("Invoice #42");
        copy.setContent("Amount: $250");
        System.out.println("   template = " + template);  // unchanged
        System.out.println("   copy     = " + copy);      // modified clone
        System.out.println();
    }
}
