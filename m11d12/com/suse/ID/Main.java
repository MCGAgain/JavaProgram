import java.util.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
 
class CardID {
    private String cardNum;
     
    public void setCardNum(String s) {
        cardNum = s;
    }
     
    public boolean lengthVerify() {
        return cardNum.length() == 18;
    }
 
    public boolean charVerify() {
 
        for (int i = 0; i <= 16; i++) {
            char c = cardNum.charAt(i);
             
            if (c < '0' || c > '9') return false; 
        }
         
        char lastNum = cardNum.charAt(17);
         
        if (!((lastNum >= '0' && lastNum <= '9')
                || lastNum == 'X' || lastNum == 'x')) return false;
         
        return true;
    }
     
    public void output() {
        LocalDate now = LocalDate.of(2028, 5, 15);
         
        int bYear = Integer.parseInt(cardNum.substring(6, 10));
        int bMonth = Integer.parseInt(cardNum.substring(10, 12));
        int bDay = Integer.parseInt(cardNum.substring(12, 14));
        int rank = Integer.parseInt(cardNum.substring(14, 17));
        char sex = (rank & 1) == 1 ? '男' : '女';
         
        int year = now.getYear();
        int month = now.getMonthValue();
        int day = now.getDayOfMonth();
         
        int age = year - bYear;
        if (month < bMonth) age--;
        if (bMonth == month && day < bDay) age--;
         
        System.out.printf("年龄：%d岁，你是当地%d年%d月%d日第%d个登记的%c性。\n",age, bYear, bMonth, bDay, (rank + 1) / 2, sex);
    }
     
}
 
public class Main {
 
    /**
     * @param args
     */
     
     
public static void main(String[] args) {
        // TODO Auto-generated method stub
        Scanner sc = new Scanner(System.in);
         
        while (true) {
            String line = sc.nextLine();
            if (line.charAt(0) == '0') break;
            CardID id = new CardID();
            id.setCardNum(line);
             
            if (!id.lengthVerify()) 
                System.out.println("身份证号码长度有误。");
            else if (!id.charVerify()) 
                System.out.println("身份证号码有非法字符。");
            else {
                id.output();
         
            }
        }
    }
}
