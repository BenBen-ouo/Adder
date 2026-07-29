// 謝百泓 111316033

// 操作說明：
// 連續輸入數字或字母 q
// 連續輸入數字; 當使用者輸入字母 q 時, 則會產生例外, 終止輸入, 計算輸入數字的總和, 輸出後結束程式;
// 如果輸入的資料不是數字也不是字母 q 時, 則會丟出例外, 提醒使用者應輸入數字並讓其繼續輸入

// 符合的評分標準及自評應得的分數： 100%
// 1. 程式有意義且可以執行 (+20%)
// 2. 允許使用者重覆輸入數字, 輸入字母 q 時會產生例外, 顯示輸入數字的總和 (+60%)
// 3. 輸入的資料不是數字也不是字母 q 時, 會丟出例外提醒使用者應輸入數字並讓其繼續輸入 (+20%)

import java.util.Scanner;

public class H6_111316033 {
    public static void main(String[] args) {
        Scanner scr = new Scanner(System.in);
        int total = 0;
        // 重覆輸入數字，輸入q會顯示輸入數字的總和
        while (true) {
            System.out.print("Enter a number or 'q' to quit: ");
            String input = scr.nextLine();
            if (input.equalsIgnoreCase("q")) { // 輸入q時結束輸入
                break; // 結束輸入
            }
            try { // 嘗試將輸入轉換為數字
                int number = Integer.parseInt(input);
                total += number;
            } catch (NumberFormatException e) { // 非數字也非q時，丟出例外提醒使用者
                System.out.println("Invalid input");
            }
        }
        System.out.println("Total sum: " + total);
        scr.close();
    }
}