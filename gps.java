interface gps{
    void navigate();
}
interface MusicPlayer{
    void playMusic();
}
class car implements  gps,MusicPlayer{
    //implements gps method
    public void navigate(){
        System.out.println("Gps navigation started");
    }
    //implementing musicplayer method
    public void playMusic(){
        System.out.println("music started");
    }
}
public class Main{
    public static void main(String args[]){
        car obj=new car();
        obj.navigate();
        obj.playMusic();
    }
}
