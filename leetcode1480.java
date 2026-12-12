public class leetcode1480 {
    public static void main(String[] args) {
        int[] n = {1,2,3,4};
        int sum =0;
        int[] store = new int[4];
        for(int i =0;i<n.length;i++){
            sum = sum+n[i];
            store[i] = sum;
        }
        for(int i =0;i<n.length;i++){
            System.out.println(store[i]);

        }

        
    }}
    

