import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            if (!sc.hasNextLine()) break;
            String line = sc.nextLine();
            if (line.equals("-1")) break;
            if (line.isEmpty()) continue;

            String[] parts = line.split(" ");
            int[] arr = new int[parts.length];
            for (int i = 0; i < parts.length; i++) {
                arr[i] = Integer.parseInt(parts[i]);
            }

            Map<Integer, Integer> map = new LinkedHashMap<>();
            for (int num : arr) {
                map.put(num, map.getOrDefault(num, 0) + 1);
            }

            boolean flag = false;
            for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
                if (entry.getValue() == 2) {
                    System.out.print(entry.getKey() + " ");
                }
            }
            System.out.println();
        }
    }
}
