public class Principal {
    public static void main(String[] args){
        final UserAccount userAccount1 = new UserAccount("userAccount1.mail","userAccount1");
        final UserAccount userAccount2 = new UserAccount("userAccount2.mail","userAccount2");
        final UserAccount userAccount3 = new UserAccount("userAccount3.mail","userAccount3");

        userAccount1.acceptFollower(userAccount2);
        userAccount1.publish("bigodes são legais");

        System.out.println(userAccount1.followersAsString());
        System.out.println(userAccount1.myPostsAsString());
        System.out.println(userAccount1.timeLineAsString());

        userAccount2.clapPost(0);
        userAccount2.booPost(0);
        System.out.println(userAccount1.myPostsAsString());
        System.out.println(userAccount2.timeLineAsString());
        System.out.println(userAccount3.timeLineAsString());
        userAccount1.blockFollower(userAccount2);
        userAccount1.acceptFollower(userAccount3);
        userAccount1.publish("nnnnnnn");
        System.out.println(userAccount2.timeLineAsString());
        System.out.println(userAccount3.timeLineAsString());

    }
}
