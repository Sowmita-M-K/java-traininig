public class leetcode2520 {
    public static void main(String[] args){
        int original = 121;
        int num = original;
        int count = 0;
        while(num>0){
            int digit = num%10;
            if(original%digit==0){
                count++;
            }
            num = num/10;    
        }
        System.out.println(count);
    }  
}
