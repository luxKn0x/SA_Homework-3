import java.util.HashMap;
import java.util.Map;

class TreeType {
    private final String name;
    private final String color;

    public TreeType(String name, String color) {
        this.name = name;
        this.color = color;
    }

    public void draw(int x, int y) {
        System.out.println("Drawing " + name + " tree (" + color + ") at " + x + ", " + y);
    }
}

class TreeFactory {
    private static final Map<String, TreeType> cache = new HashMap<>();

    public static TreeType getTreeType(String name, String color) {
        String key = name + "-" + color;
        cache.putIfAbsent(key, new TreeType(name, color));
        return cache.get(key);
    }
}

public class FlyweightDemo {
    public static void main(String[] args) {
        TreeType oak1 = TreeFactory.getTreeType("Oak", "Green");
        TreeType oak2 = TreeFactory.getTreeType("Oak", "Green");

        oak1.draw(10, 20);
        oak2.draw(30, 40);

        System.out.println("Same instance: " + (oak1 == oak2));
    }
}
