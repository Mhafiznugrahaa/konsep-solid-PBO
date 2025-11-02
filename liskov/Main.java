package liskov;

public class Main{
    public static void main(String[] args) {
        WhatsApp wa = new WhatsApp();
        Instagram ig = new Instagram();

        wa.chat();
        ig.chat();
        wa.sendPhotos();
        ig.sendPhotos();
        wa.callGroupVideo();
        ig.publishPost();
    }
}