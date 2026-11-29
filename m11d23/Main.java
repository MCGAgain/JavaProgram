import java.util.*;

class Book implements Comparable<Book> {
    private String name;
    private int price;
    private int stock;
    public Book(String n, int p) {
        this.name = n;
        this.price = p;
        this.stock = 1;
    }
    public int getStock() {
        return stock;
    }
    public void setStock(int s) {
        this.stock = s;
    }
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Book bk = (Book) obj;
        return this.price == bk.price && this.name.equals(bk.name);
    }
    public String toString() {
        return name + "-" + price + "-" + stock + ",";
    }
    public int compareTo(Book o) {
        if (!this.name.equals(o.name)) {
            return this.name.compareTo(o.name);
        } else {
            return o.price - this.price;
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Book> list = new ArrayList<>();
        while (true) {
            String n = sc.next();
            if (n.equals("-1")) break;
            int p = sc.nextInt();
            Book bk = new Book(n, p);
            boolean flag = false;
            for (int i = 0; i < list.size(); i++) {
                if (list.get(i).equals(bk)) {
                    flag = true;
                    list.get(i).setStock(list.get(i).getStock() + 1);
                    break;
                }
            }
            if (!flag) {
                list.add(bk);
            }
        }
        for (Book out : list) {
            System.out.print(out.toString());
        }
        System.out.println();
        int a = sc.nextInt();
        int b = sc.nextInt();
        for (int i = 0; i < b; i++) {
            list.remove(a);
        }
        int c = sc.nextInt();
        list.add(c, new Book(sc.next(), sc.nextInt()));
        for (Book out : list) {
            System.out.print(out.toString());
        }
        System.out.println();
        Collections.sort(list);
        for (Book out : list) {
            System.out.print(out.toString());
        }
        System.out.println();
    }
}
