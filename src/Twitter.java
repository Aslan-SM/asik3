import java.util.*;

class Twitter {
    private static class Tweet {
        int id;
        int time;
        Tweet next;

        Tweet(int id, int time, Tweet next) {
            this.id = id;
            this.time = time;
            this.next = next;
        }
    }

    private static class User {
        Set<Integer> followees = new HashSet<>();
        Tweet head;
    }

    private Map<Integer, User> users;
    private int time;

    public Twitter() {
        users = new HashMap<>();
        time = 0;
    }

    private User getUser(int userId) {
        users.putIfAbsent(userId, new User());
        return users.get(userId);
    }

    public void postTweet(int userId, int tweetId) {
        User user = getUser(userId);
        user.head = new Tweet(tweetId, time++, user.head);
    }

    public List<Integer> getNewsFeed(int userId) {
        User user = getUser(userId);
        PriorityQueue<Tweet> pq = new PriorityQueue<>((a, b) -> b.time - a.time);

        pq.offer(user.head);

        for (int followeeId : user.followees) {
            pq.offer(getUser(followeeId).head);
        }

        List<Integer> feed = new ArrayList<>();

        while (!pq.isEmpty() && feed.size() < 10) {
            Tweet curr = pq.poll();
            if (curr == null) continue;

            feed.add(curr.id);
            if (curr.next != null) {
                pq.offer(curr.next);
            }
        }

        return feed;
    }

    public void follow(int followerId, int followeeId) {
        if (followerId == followeeId) return;
        User follower = getUser(followerId);
        getUser(followeeId);
        follower.followees.add(followeeId);
    }

    public void unfollow(int followerId, int followeeId) {
        if (!users.containsKey(followerId)) return;
        users.get(followerId).followees.remove(followeeId);
    }
}