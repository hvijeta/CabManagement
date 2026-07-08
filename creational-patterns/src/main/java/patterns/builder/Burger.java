package patterns.builder;

/**
 * BUILDER — "Build a burger step by step."
 *
 * Problem:  Object has many optional fields; telescoping constructors are ugly.
 * Trick:    Fluent chain: builder.bun().patty().cheese().build()
 *
 * Memory hook: Subway sandwich — you pick bread, meat, veggies one at a time, then "build."
 */
public class Burger {
    private final String bun;
    private final String patty;
    private final boolean cheese;
    private final boolean lettuce;
    private final boolean tomato;

    private Burger(Builder builder) {
        this.bun = builder.bun;
        this.patty = builder.patty;
        this.cheese = builder.cheese;
        this.lettuce = builder.lettuce;
        this.tomato = builder.tomato;
    }

    public static Builder builder() {
        return new Builder();
    }

    @Override
    public String toString() {
        return "Burger{bun='" + bun + "', patty='" + patty + "', cheese=" + cheese
                + ", lettuce=" + lettuce + ", tomato=" + tomato + "}";
    }

    public static class Builder {
        private String bun = "sesame";
        private String patty = "beef";
        private boolean cheese;
        private boolean lettuce;
        private boolean tomato;

        public Builder bun(String bun) {
            this.bun = bun;
            return this; // ← return this for chaining
        }

        public Builder patty(String patty) {
            this.patty = patty;
            return this;
        }

        public Builder cheese(boolean cheese) {
            this.cheese = cheese;
            return this;
        }

        public Builder lettuce(boolean lettuce) {
            this.lettuce = lettuce;
            return this;
        }

        public Builder tomato(boolean tomato) {
            this.tomato = tomato;
            return this;
        }

        public Burger build() {
            return new Burger(this);
        }
    }
}
