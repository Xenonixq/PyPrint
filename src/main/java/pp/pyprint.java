package pp;

public class pyprint {
    public static void print(Object... items) {
        for (int i = 0; i < items.length; i++) {
            if (i > 0) {
                System.out.print(" ");
            }
            System.out.print(items[i]);
        }
        System.out.println();
    }
}
