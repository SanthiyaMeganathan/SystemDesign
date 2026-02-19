public class Main{
    public static void main(String[] args) {
        
        VideoConsumingService service = new VideoConsumingService();

        try {

            int time = service.seekTime("user1", "video1");
            System.out.println("SeekTime: " + time);
            
        } catch (Exception e) {

             System.out.println("App ran, but data not implemented yet.");

        }
        
    }
}