import javax.swing.*;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter ");
        int x = sc.nextInt();
        // System.out.println(mySqrt(x));
        //  System.out.println(climbStairs(x));
        // int [] nums1 = {1, 2, 3, 0, 0, 0};
        //  int [] nums2 = {4 ,5, 6};

        // int  n = 3 ,  m =  3;

        // merge(nums1 , m , nums2 , n);
        // System.out.println(isPalindrome(x));

        //System.out.println(isHappy(x));
        //System.out.println(isPowerOfTwo(x));
        //  System.out.println(addDigits(x));
       // System.out.println(isUgly(x));
        int [] nums = {3,0,1};
        System.out.println(missingNumber(nums));

    }

    static public int mySqrt(int x) {
        int mid = (x / 2) + 1;
        for (int i = 0; i <= mid; i++) {
            long sqrt = (long) i * i;
            if (sqrt == x) {
                return i;
            } else if (sqrt > x) {
                return i - 1;


            }

        }
        return -1;

    }




    static public int climbStairs(int n) {
        if (n <= 1) return 1;
        int a = 1;
        int b = 1;
        for (int i = 2; i <= n; i++) {
            int nextNumber = a + b;
            a = b;
            b = nextNumber;

        }
        return b;
    }

    static public void merge(int[] nums1, int m, int[] nums2, int n) {
        int p1 = m - 1; /// qaysi indexdan boshlab qo`yish uchun
        int p2 = n - 1;/// qaysi  indexdan  boshlab  olish uchun
        int index = m + n - 1;/// birinchi  masssivdan  teskarisiga  qo`yish uchun  yani [5, 4 , 3]

        while (p2 >= 0) {
            if (p1 >= 0 && nums1[p1] > nums2[p2]) {
                nums1[index--] = nums1[p1--];

            } else {
                nums1[index--] = nums2[p2--];
            }
        }
    }

    static public boolean isPalindrome(int x) {
        if (x < 0) return false;

        int temp = x;
        int sum = 0;
        while (temp != 0) {
            sum = sum * 10 + temp % 10;
            temp /= 10;

        }
        return sum == x;
    }

    static public String longestCommonPrefix(String[] str) {

        ///    String [] test = {"salim" , "ali" , "vali"}
        if (str == null || str.length == 0) return "";
        StringBuilder temp = new StringBuilder();
        for (int i = 0; i < str[0].length(); i++) {
            char ch = str[0].charAt(i);
            for (int j = 1; j < str.length; j++) {
                if (i >= str[j].length() || ch != str[j].charAt(i)) {
                    return temp.toString();

                }

            }
            temp.append(ch);
        }
        return temp.toString();
    }

    static public boolean isHappy(int n) {
        ///  100
        ///  1^2 + 0^2 + 0^2 =  1
        HashSet<Integer> set = new HashSet<>();
        while (n != 1 && !set.contains(n)) {// contains  set da  berilgan  element bor  yoki  yo`qligni beradi [true , fals]
            set.add(n);
            n = checkNumber(n);
        }
        return n == 1;


    }

    static int checkNumber(int n) {
        int sum = 0;
        while (n != 0) {
            int number = 0;
            number = n % 10;
            sum += number * number;
            n /= 10;

        }
        return sum;
    }

    static public boolean isPowerOfTwo(int n) {
        if (n == 1) return true;
        if (n <= 0) return false;

        while (n % 2 == 0) {
            n /= 2;
            if (n == 1) return true;
        }
        return false;

    }

    static public int addDigits(int num) {
     /*   while (num  >= 10){
            num =digits(num);
        }
        return num;*/


        HashSet<Integer> set = new HashSet<>();
        while (num >= 10 && !set.contains(num)) {
            set.add(num);
            num = digits(num);
        }
        return num;


    }

    static int digits(int num) {
        int sum = 0;
        while (num != 0) {
            int temp = 0;
            temp = num % 10;
            sum += temp;
            num /= 10;
        }
        return sum;
    }

    static public boolean isUgly(int n) {

        if (n <= 0) return false;
        int [] digits = { 2, 3, 5};
        for (int element : digits) {
            while (n  %  element == 0) {
                n /= element;

            }
        }
        return   n == 1;


       /* while (n % 2 == 0) n /= 2;
        while (n % 3 == 0) n /= 3;
        while (n % 5 == 0) n /= 5;
        return n == 1;*/

    }
    static  public int missingNumber(int[] nums) {
    int n = nums.length;
    int wait = n * (n +1)/2;
    int sum = 0  ;
    for(int i : nums){
        sum += i;
    }
    return  wait - sum  ;
    }



}


