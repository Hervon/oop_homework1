public class PetriTests {
    private static int passed = 0, failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) { passed++; System.out.println("PASS  " + name); }
        else           { failed++; System.out.println("FAIL  " + name); }
    }

    public static void main(String[] args) {
        Microbe m = new Microbe("Bob", "E.coli", 90, 1.0);
        Microbe d = m.divide();
        check("normal: divide halves energy", m.getEnergy() == 45 && d.getEnergy() == 45);
        check("normal: daughter name and generation", d.getName().equals("Bob-g2") && d.getGeneration() == 2);
        PetriDish dish = new PetriDish("d", 5);
        dish.add(new Microbe("x", "E.coli", 90, 1.0));
        check("normal: tick adds one daughter", dish.tick() == 1 && dish.getCount() == 2);

        Microbe full = new Microbe("a", "b", 90, 1.0);
        full.eat(Integer.MAX_VALUE);
        check("boundary: energy is capped at 100", full.getEnergy() == 100);
        Microbe zero = new Microbe("a", "b", 0, 1.0);
        check("boundary: energy 0 is alive before live()", zero.isAlive());
        zero.live();
        check("boundary: dies at 0 energy", !zero.isAlive());
        check("boundary: 80 can divide, 79 cannot",
                new Microbe("a", "b", 80, 1.0).canDivide() && !new Microbe("a", "b", 79, 1.0).canDivide());

        Microbe bad = new Microbe("  ", null, 500, -3);
        check("invalid: constructor replaces bad values", bad.getName().equals("microbe")
                && bad.getSpecies().equals("unknown") && bad.getEnergy() == 50 && bad.getSize() == 1.0);
        check("invalid: NaN size is rejected", !bad.setSize(Double.NaN));
        check("invalid: eat(-5) changes nothing", !bad.eat(-5) && bad.getEnergy() == 50);
        check("invalid: capacity 0 becomes 10", new PetriDish("", 0).getCapacity() == 10);

        System.out.println("\npassed: " + passed + ", failed: " + failed);
    }
}
