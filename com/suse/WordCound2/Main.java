//package com.suse.WordCound2;

import java.util.*;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            String lineA = sc.nextLine();
            if (lineA.charAt(0) == '0') break;

            String lineB = sc.nextLine();

            String node[][] = {lineA.split(" "), lineB.split(" ")};
            char leading[] = {'a', 'b'};
            int idx[] = {0, 0};

            LinkedList<String> merge = new LinkedList<>();

            for (int p = 0; idx[0] < node[0].length || idx[1] < node[1].length; idx[p]++, p ^= 1) {
                if (idx[p] >= node[p].length) p ^= 1;
                if (node[p][idx[p]].charAt(0) != leading[p]) merge.add(node[p][idx[p]]);
            }

            int cnt = 0;
            for (var x : merge) System.out.print((cnt++) + "-" + x + ',');
            System.out.println();

            cnt = 0;

            var it = merge.iterator();

            while (it.hasNext()) {
                it.next();
                if (cnt != 0 && cnt % 3 == 0) it.remove();
                cnt++;
            } 

            cnt = 0;
            for (var x : merge) System.out.print((cnt++) + "-" + x + ",");
            System.out.println();

            Map<String, Integer> map = new LinkedHashMap<>();

            for (var x : merge) {
                if (x.length() == 2) {
                    map.put(x, map.getOrDefault(x, 0) + 1);
                    System.out.printf("%s-%d,", x, map.get(x));
                }
            }
            System.out.println();

            for (var kv : map.entrySet()) {
                System.out.printf("%s=%d,", kv.getKey(), kv.getValue());
            }
            System.out.println();

        }
    }
}
