package userregistrationservice;

public class User {
    private final long id;
    private final String username;
    private final String email;
    private final String password;
    private final boolean active;

    public User(long id, String username, String email, String password, boolean active) {
        this.id = id;
        this.username = username;
        this.email = email;
        this.password = password;
        this.active = active;
    }

    public long getId(){
        return id;
    }
    public String getUsername(){
        return username;
    }

    public String getEmail(){
        return email;
    }

    public String getPassword(){
        return password;
    }

    public boolean isActive(){
        return active;
    }
}
