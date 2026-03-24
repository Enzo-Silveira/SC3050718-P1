import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Post {
    private String quote;
    private LocalDateTime timestamp;
    private int clap;
    private int boo;
    private UserAccount userAccount;

    public Post(UserAccount userAccount, String quote){
        this.userAccount = userAccount;
        this.quote = quote;
        this.timestamp = LocalDateTime.now();
    }

    public String getAsString(){
        DateTimeFormatter formatter= DateTimeFormatter.ofPattern("dd/MM/yy - hh:mm");
        return String.format("[%s] %s says \"%s\" | Claps: %d | Boos: %d",
                formatter.format(timestamp), userAccount.getUserName(), quote, clap, boo);
    }

    public void clap(){
        clap++;
    }

    public void boo(){
        boo++;
    }


    public String getQuote() {
        return quote;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public int getClap() {
        return clap;
    }

    public int getBoo() {
        return boo;
    }

    public String getUserName(){
        return userAccount.getUserName();
    }
}
