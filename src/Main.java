public class Main {
    public static void main(String[] args) {
        PetriDish dish = new PetriDish("Dish A", 12);
        dish.add(new Microbe("Alaiar", "E.coli", 70, 1.0));
        dish.add(new Microbe("Tiny", "E.coli", 60, 0.5));
        dish.add(new Microbe("Yeasty", "Yeast", 75, 1.5));
        dish.add(new Microbe("Big", "Yeast", 30, 4.0));
        dish.add(new Microbe("Boris", "Bacillus"));

        Microbe invalid = new Microbe("", "E.coli", 500, -3);
        System.out.println("Invalid input -> " + invalid);
        dish.add(invalid);

        for (int i = 1; i <= 8; i++) {
            // food only in the first 4 ticks, so the big microbe starves
            if (i <= 4) {
                dish.feedAll(15);
            }
            int born = dish.tick();
            dish.printReport();
            int removed = dish.removeDead();
            System.out.println("Born: " + born + ", removed dead: " + removed);
        }

        System.out.println(dish);
        System.out.println("Strongest: " + dish.strongest());
        System.out.printf("Average energy: %.1f%n", dish.averageEnergy());
    }
}
