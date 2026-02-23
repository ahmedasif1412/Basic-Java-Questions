public class CountDigits {
    public static void main(String[] args) {
        //46734633
        int num = 46734633;
        int NumOfDigit = 0;
        while(num > 0) {
            num = num / 10;
            NumOfDigit++;
        }
        System.out.println(NumOfDigit);
    }
}