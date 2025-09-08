package JavaAssignment;

public class TwitterChannel extends Channel {

    public TwitterChannel(String channelId, String name, int rateLimits, String status) {
        super(channelId, name, rateLimits, status);
    }


    public boolean validate(Post post) {
        return post.getContent().length() <= 280;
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
