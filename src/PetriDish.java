public class PetriDish {
    private final String label;
    private final Microbe[] slots;
    private int count;
    private int tickNumber;

    public PetriDish(String label, int capacity) {
        if (label == null || label.isBlank()) {
            label = "dish";
        }
        if (!(capacity >= 1 && capacity <= 100)) {
            capacity = 10;
        }
        this.label = label;
        slots = new Microbe[capacity];
        count = 0;
        tickNumber = 0;
    }

    public String getLabel() { return label; }
    public int getCount() { return count; }
    public int getTickNumber() { return tickNumber; }
    public int getCapacity() { return slots.length; }

    public boolean add(Microbe m) {
        if (m == null || count == slots.length) {
            return false;
        }
        slots[count] = m;
        count++;
        return true;
    }

    public Microbe get(int index) {
        if (index >= 0 && index < count) {
            return slots[index];
        }
        return null;
    }

    public void feedAll(int portion) {
        for (int i = 0; i < count; i++) {
            slots[i].eat(portion);
        }
    }

    public int tick() {
        tickNumber++;
        int before = count;
        for (int i = 0; i < before; i++) {
            slots[i].live();
        }
        int added = 0;
        for (int i = 0; i < before; i++) {
            Microbe daughter = slots[i].divide();
            if (add(daughter)) {
                added++;
            }
        }
        return added;
    }

    public int countAlive() {
        int alive = 0;
        for (int i = 0; i < count; i++) {
            if (slots[i].isAlive()) {
                alive++;
            }
        }
        return alive;
    }

    public Microbe strongest() {
        Microbe best = null;
        for (int i = 0; i < count; i++) {
            if (slots[i].isAlive()) {
                if (best == null || slots[i].getEnergy() > best.getEnergy()) {
                    best = slots[i];
                }
            }
        }
        return best;
    }

    public double averageEnergy() {
        int alive = countAlive();
        if (alive == 0) {
            return 0.0;
        }
        double sum = 0;
        for (int i = 0; i < count; i++) {
            if (slots[i].isAlive()) {
                sum = sum + slots[i].getEnergy();
            }
        }
        return sum / alive;
    }

    public int removeDead() {
        int kept = 0;
        for (int i = 0; i < count; i++) {
            if (slots[i].isAlive()) {
                slots[kept] = slots[i];
                kept++;
            }
        }
        for (int i = kept; i < count; i++) {
            slots[i] = null;
        }
        int removed = count - kept;
        count = kept;
        return removed;
    }

    public void printReport() {
        System.out.println("--- " + label + " | tick " + tickNumber + " | " + countAlive() + " alive / "
                + count + " in dish (capacity " + slots.length + ") ---");
        for (int i = 0; i < count; i++) {
            System.out.println("  " + slots[i]);
        }
    }

    public String toString() {
        return String.format("%s: %d/%d microbes, %d alive, avg energy %.1f",
                label, count, slots.length, countAlive(), averageEnergy());
    }
}
