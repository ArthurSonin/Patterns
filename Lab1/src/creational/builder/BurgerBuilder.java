package creational.builder;

public record BurgerBuilder(
    String name,
    Bun bun,
    Cutlet cutlet,
    Degree_of_roasting degreeOfRoasting,
    Cheese cheese,
    Sauces sauces
) {
   private BurgerBuilder(Builder builder) {
        this(builder.name, builder.bun,  builder.cutlet, builder.degreeOfRoasting, builder.cheese, builder.sauces);
    }

    public static class Builder {
        private String name;
        private Bun bun;
        private Cutlet cutlet;
        private Degree_of_roasting degreeOfRoasting;
        private Cheese cheese;
        private Sauces sauces;

        public Builder(String name) {
            if (name == null) {
                throw new IllegalArgumentException("Name cannot be null or blank");
            }
        } 

        public Builder setBun(Bun bun) {
            this.bun = bun;
            return this;
        }

        public Builder setCutlet(Cutlet cutlet) {
            this.cutlet = cutlet;
            return this;
        }

        public Builder setDegreeOfRoasting(Degree_of_roasting degreeOfRoasting) {
            this.degreeOfRoasting = degreeOfRoasting;
            return this;
        }

        public Builder setCheese(Cheese cheese) {
            this.cheese = cheese;
            return this;
        }

        public Builder setSauces(Sauces sauces) {
            this.sauces = sauces;
            return this;
        }

        public BurgerBuilder build() {
            return new BurgerBuilder(this);
        }
    }
    
}
