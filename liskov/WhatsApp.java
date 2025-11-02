package liskov;

public class WhatsApp implements VideoGroupManager{
    @Override
    public void chat() {
        System.out.println("chat wa");
    }

    @Override
    public void sendPhotos() {
        System.out.println("sendPhotos wa");
    }
    
        @Override //anotasi penanda
    public void callGroupVideo() {
        System.out.println("callGrupVideos wa");
    }
}