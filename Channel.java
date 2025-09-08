package JavaAssignment; 

public abstract class Channel {
    protected String channelId;
    protected String name;
    protected int rateLimits;
    protected String status;
    protected int publishCount;

    public Channel(String channelId, String name, int rateLimits, String status) {
        this.channelId = channelId;
        this.name = name;
        this.rateLimits = rateLimits;
        this.status = status;
        this.publishCount = 0;
    }

    
    public String getChannelId() {
        return channelId;
    }
    public void setChannelId(String channelId) {
        this.channelId = channelId;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public int getRateLimits() {
        return rateLimits;
    }
    public void setRateLimits(int rateLimits) {
        this.rateLimits = rateLimits;
    }

    public String getStatus() {
        return status;
    }
    public void setStatus(String status) {
        this.status = status;
    }

    public int getPublishCount() {
        return publishCount;
    }
    public void resetPublishCount() {
        publishCount = 0;
    }


    public abstract boolean validate(Post post);
    public abstract boolean publish(Post post);

    
    public String toString() {
        return "Channel{id='" + channelId + "', name='" + name + "', rateLimits=" 
               + rateLimits + ", status='" + status + "', publishCount=" + publishCount + "}";
    }
}
