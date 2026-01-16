import java.util.Arrays;
import java.util.Comparator;
import java.util.Objects;

/**
 * Клас NonPlayerCharacter (NPC) представляє неігрового персонажа.
 * Містить 5 полів згідно з варіантом C11=9.
 */
class NPC {
    private String name;
    private String role;
    private int level;
    private double health;
    private boolean isHostile;

    public NPC(String name, String role, int level, double health, boolean isHostile) {
        this.name = name;
        this.role = role;
        this.level = level;
        this.health = health;
        this.isHostile = isHostile;
    }

    // Геттери для сортування
    public String getName() { return name; }
    public int getLevel() { return level; }

    /**
     * Перевизначення equals для пошуку ідентичного об'єкта.
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        NPC npc = (NPC) o;
        return level == npc.level &&
                Double.compare(npc.health, health) == 0 &&
                isHostile == npc.isHostile &&
                Objects.equals(name, npc.name) &&
                Objects.equals(role, npc.role);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, role, level, health, isHostile);
    }

    @Override
    public String toString() {
        return String.format("NPC{name='%s', role='%s', level=%d, health=%.1f, hostile=%b}",
                name, role, level, health, isHostile);
    }
}

/**
 * Виконавчий клас для Лабораторної роботи №3.
 */
public class main {
    public static void main(String[] args) {
        // 1. Створення масиву об'єктів [cite: 39]
        NPC[] npcs = {
            new NPC("Guard", "Warrior", 15, 100.0, false),
            new NPC("Merchant", "Trader", 5, 50.0, false),
            new NPC("Orc", "Enemy", 12, 80.0, true),
            new NPC("Alchemist", "Trader", 10, 60.0, false),
            new NPC("Dark Knight", "Boss", 50, 500.0, true)
        };

        System.out.println("Початковий масив:");
        printArray(npcs);

        // 2. Сортування: за ім'ям (зростання), потім за рівнем (спадання) 
        Arrays.sort(npcs, Comparator.comparing(NPC::getName)
                .thenComparing(Comparator.comparingInt(NPC::getLevel).reversed()));

        System.out.println("\nВідсортований масив (Ім'я за зростанням, Рівень за спаданням):");
        printArray(npcs);

        // 3. Пошук ідентичного об'єкта 
        NPC target = new NPC("Orc", "Enemy", 12, 80.0, true);
        boolean found = false;
        for (NPC npc : npcs) {
            if (npc.equals(target)) {
                System.out.println("\nЗнайдено ідентичний об'єкт: " + npc);
                found = true;
                break;
            }
        }
        if (!found) System.out.println("\nОб'єкт не знайдено.");
    }

    private static void printArray(NPC[] array) {
        for (NPC item : array) {
            System.out.println(item);
        }
    }
}