import java.util.*;
import java.time.LocalDate;
<<<<<<< HEAD
import java.time.LocalDateTime;
 
=======
import java.util.Scanner;

>>>>>>> d5eab01 (♻️ refactor(ID): 移除未使用的 java.math 导入)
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
     
    public void output(LocalDate now) {
        String s[] = {"鼠","牛", "虎", "兔", "龙", "蛇","马", "羊", "猴", "鸡", "狗", "猪"};
        String d[] = {"子", "丑", "寅", "卯", "辰", "巳","午", "未", "申", "酉", "戌", "亥"};
        String y[] = {"甲", "乙", "丙", "丁", "戊","己", "庚", "辛", "壬", "癸"};
        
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
        
        System.out.printf("年龄%d岁，属相%s，农历%s%s年，%c半年出生\n", age, s[(bYear - 1900) % 12], y[(bYear + 6) % 10], d[(bYear - 1900) % 12], bMonth <= 6 ? '上' : '下');

    }
}
 
public class Main {
 
    /**
     * @param args
     */
     
     
public static void main(String[] args) {
        // TODO Auto-generated method stub
        Scanner sc = new Scanner(System.in);
         
        LocalDate now = LocalDate.parse(sc.nextLine());

        while (true) {
            String line = sc.nextLine();
            if (line.charAt(0) == '0') break;
            CardID id = new CardID();
            id.setCardNum(line);
             
            if (!id.lengthVerify()) 
                System.out.println("身份证号码长度有误。");
            else if (!id.charVerify()) 
                System.out.println("身份证号码字符有误。");
            else {
                id.output(now);
            }
        }
    }
}
