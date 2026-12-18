public class vowel {

    public static void main(String args[]){
        StringBuilder vo = new StringBuilder("abcd");
        
        for(int i =0; i<vo.length();i++){
             char ch = vo.charAt(i);
           if(ch=='a'||ch =='e'||ch =='i'||ch=='o'||ch=='u'||ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U') {
                vo.deleteCharAt(i);
                i--;
            }
        }
        System.out.println("its remove  vowel "+ vo);
    }
}
    

