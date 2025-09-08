package JavaAssignment;

public class LinkedInChannel extends Channel {

    public LinkedInChannel(String channelId, String name, int rateLimits, String status) {
        super(channelId, name, rateLimits, status);
    }

    
    public boolean validate(Post post) {
        return post.getContent().length() <= 1300;
    }

   
    public boolean publish(Post post) {
        if (publishCount < rateLimits && validate(post)) {
            publishCount++;
            post.setStatus("PUBLISHED");
            return true;
        }
        post.setStatus("FAILED");  
        return false;
    }
}
