package JavaAssignment;

public class Post {
    private String postId;
    private String content;
    private String scheduledTime;
    private Channel channel;
    private String status;

   
    public Post(String postId, String content, String scheduledTime, Channel channel, String status) {
        this.postId = postId;
        this.content = content;
        this.scheduledTime = scheduledTime;
        this.channel = channel;
        this.status = status;
    }


    public String getPostId() {
        return postId;
    }
    public void setPostId(String postId) {
        this.postId = postId;
    }

    public String getContent() {
        return content;
    }
    public void setContent(String content) {
        this.content = content;
    }

    public String getScheduledTime() {
        return scheduledTime;
    }
    public void setScheduledTime(String scheduledTime) {
        this.scheduledTime = scheduledTime;
    }

    public Channel getChannel() {
        return channel;
    }
    public void setChannel(Channel channel) {
        this.channel = channel;
    }

    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }

    
    public String toString() {
        return "Post{id='" + postId + "', content='" + content + "', scheduledTime='" 
               + scheduledTime + "', channel=" + (channel != null ? channel.getName() : "None") 
               + ", status='" + status + "'}";
    }
}
