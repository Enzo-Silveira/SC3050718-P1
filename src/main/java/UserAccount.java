public class UserAccount {
    private String email;
    private String userName;

    private UserAccount[] followers;
    private Post[] myPosts;
    private Post[] timeline;

    private int numOfFollowers;
    private int numOfMyPosts;
    private int numOfTimeLinePosts;

    public UserAccount(String email, String userName) {
        this.email = email;
        this.userName = userName;
        this.followers = new UserAccount[100];
        this.myPosts = new Post[100];
        this.timeline = new Post[100];
    }

    public void publish(String quote){
        final Post post = new Post(this, quote);

        myPosts[numOfMyPosts++] = post;

        for(int i = 0; i<numOfFollowers;i++){
            followers[i].updateTimeLine(post);
        }
    }

    public void updateTimeLine(Post post){
        timeline[numOfTimeLinePosts%10] = post;
        numOfTimeLinePosts++;
    }

    public boolean delete(int postIndex) {
        if(postIndex < 0 || postIndex >= numOfMyPosts) return false;

        myPosts[postIndex] = myPosts[numOfMyPosts - 1];
        myPosts[numOfMyPosts - 1] = null;
        numOfMyPosts--;
        return true;
    }

    public void clapPost(int postIndex){
        if(isInvalidTimeLineIndex(postIndex)) return;
        timeline[postIndex].clap();
    }

    private boolean isInvalidTimeLineIndex(int postIndex) {
        return postIndex < 0 || postIndex >= Math.min(numOfTimeLinePosts, 10);
    }

    public void booPost(int postIndex){
        if(isInvalidTimeLineIndex(postIndex)) return;
        timeline[postIndex].boo();
    }

    public void acceptFollower(UserAccount follower){
        followers[numOfFollowers++] = follower;
    }

    public void blockFollower(UserAccount follower){
        if (follower==null)return;
        for(int i = 0; i < numOfFollowers; i++){
            UserAccount userAccount = followers[i];
            if (userAccount.getUserName().equals(follower.getUserName())){
                followers[i] = followers[numOfFollowers - 1];
                followers[numOfFollowers - 1] = null;
                numOfFollowers--;
            }
        }
    }

    public String timeLineAsString(){
        final StringBuilder builder = new StringBuilder("TimeLine: ");
        for(int i = 0; i < Math.min(numOfTimeLinePosts, 10); i++){
            Post post = timeline[i];
            builder.append(post.getAsString()).append("\n");
        }
        return builder.toString();
    }

    public String myPostsAsString(){
        final StringBuilder builder = new StringBuilder("MyPosts: ");
        for(int i = 0; i < Math.min(numOfMyPosts, 10); i++){
            Post post = myPosts[i];
            builder.append(post.getAsString()).append("\n");
        }
        return builder.toString();
    }

    public String followersAsString(){
        final StringBuilder builder = new StringBuilder("Followers: ");
        for(int i = 0; i < Math.min(numOfFollowers, 10); i++){
            UserAccount userAccount = followers[i];
            builder.append(userAccount.getUserName()).append("\n");
        }
        return builder.toString();
    }

    public String getUserName() {
        return userName;
    }

    public String getEmail(){
        return email;
    }
}
