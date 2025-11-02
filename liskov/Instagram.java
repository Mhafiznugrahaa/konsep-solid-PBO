package liskov;

public class Instagram implements PostMediaManager{
    @Override
    public void chat() {
        System.out.println("chat ig");
    }
    @Override
    public void sendPhotos(){
        System.out.println("sendPhotos ig");
    }

    @Override
    public void publishPost() {
        System.out.println("publishPost ig");
    }

}