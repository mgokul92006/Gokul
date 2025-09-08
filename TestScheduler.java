package JavaAssignment;

public class TestScheduler {

	    public static void main(String[] args) {
	        System.out.println("=== Social Scheduler Application ===\n");

	        SchedulerService scheduler = new SchedulerService(10, 5);

	        TwitterChannel twitter = new TwitterChannel("TW001", "Twitter", 2, "Active");
	        LinkedInChannel linkedIn = new LinkedInChannel("LI001", "LinkedIn", 3, "Active");

	        scheduler.addChannel(twitter);
	        scheduler.addChannel(linkedIn);

	        System.out.println("Channels created and added to scheduler:");
	        System.out.println("- " + twitter.getName() + " (Rate Limit: " + twitter.getRateLimits() + "/hour)");
	        System.out.println("- " + linkedIn.getName() + " (Rate Limit: " + linkedIn.getRateLimits() + "/hour)\n");

	        User user1 = new User("U1", "Dinesh", "dine@gmail.com", "Content Creator");
	        User user2 = new User("U2", "Jana", "jana@gmail.com", "Social Media Manager");

	        System.out.println("Users created:");
	        System.out.println("- " + user1.getName() + " (" + user1.getRole() + ")");
	        System.out.println("- " + user2.getName() + " (" + user2.getRole() + ")\n");

	        scheduler.createPost("P1", "Hello Twitter! This is my first post.", "2023-10-01 10:00", twitter);
	        scheduler.createPost("P2", "Hello LinkedIn! This is a professional post.", "2023-10-01 11:00", linkedIn);
	        scheduler.createPost("P3", "Another Twitter post that might exceed the character limit if it's too long and verbose.", "2023-10-01 12:00", twitter);
	        scheduler.createPost("P4", "Short Twitter post.", "2023-10-01 13:00", twitter);
	        scheduler.createPost("P5", "Another LinkedIn post about professional networking.", "2023-10-01 14:00", linkedIn);

	        System.out.println("Posts created and scheduled:");
	        for (int i = 0; i < scheduler.getPostCount(); i++) {
	            Post post = scheduler.getPost(i);
	            System.out.println("- " + post.getPostId() + ": "
	                    + post.getContent().substring(0, Math.min(20, post.getContent().length()))
	                    + "... (" + post.getChannel().getName() + ", " + post.getScheduledTime() + ")");
	        }
	        System.out.println();

	        Post post1 = scheduler.getPost(0);
	        Post post2 = scheduler.getPost(1);
	        Post post3 = scheduler.getPost(2);
	        Post post4 = scheduler.getPost(3);
	        Post post5 = scheduler.getPost(4);

	        scheduler.schedule(post1);
	        scheduler.schedule(post2, "Daily");

	        System.out.println("Scheduling results:");
	        System.out.println("- Post P1 status: " + post1.getStatus());
	        System.out.println("- Post P2 status: " + post2.getStatus() + "\n");

	        System.out.println("Publishing posts:");
	        System.out.println("Attempting to publish P1 (Twitter): " + (scheduler.publish(post1) ? "Success" : "Failed"));
	        System.out.println("Attempting to publish P2 (LinkedIn): " + (scheduler.publish(post2) ? "Success" : "Failed"));
	        System.out.println("Attempting to publish P3 (Twitter - validation should fail): " + (scheduler.publish(post3) ? "Success" : "Failed"));
	        System.out.println("Attempting to publish P4 (Twitter - within rate limit): " + (scheduler.publish(post4) ? "Success" : "Failed"));
	        System.out.println("Attempting to publish P5 (LinkedIn): " + (scheduler.publish(post5) ? "Success" : "Failed"));
	        System.out.println();

	        scheduler.createPost("P6", "One more Twitter post.", "2023-10-01 15:00", twitter);
	        Post post6 = scheduler.getPost(5);
	        System.out.println("Attempting to publish P6 (Twitter - exceed rate limit): " + (scheduler.publish(post6) ? "Success" : "Failed") + "\n");

	        System.out.println("All Twitter posts:");
	        scheduler.listByChannel(twitter);
	        System.out.println();

	        System.out.println("All LinkedIn posts:");
	        scheduler.listByChannel(linkedIn);
	        System.out.println();

	        System.out.println("Published posts:");
	        scheduler.listByStatus("Published");
	        System.out.println();

	        System.out.println("Failed posts:");
	        scheduler.listByStatus("Failed");
	        System.out.println();

	        System.out.println("Publishing statistics:");
	        scheduler.showPublishSuccessRate();
	        System.out.println();

	        System.out.println("Channel-specific statistics:");
	        System.out.println("Twitter: " + twitter.getPublishCount() + "/" + twitter.getRateLimits() + " posts published this hour");
	        System.out.println("LinkedIn: " + linkedIn.getPublishCount() + "/" + linkedIn.getRateLimits() + " posts published this hour");
	        System.out.println();

	        System.out.println("=== Application Demo Complete ===");
	    }
	}


