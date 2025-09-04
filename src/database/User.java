package database;

public class User {
    private String username;
    private String password;
    private String step;
    private String progress;


    public User() {
    }

    public User(String username, String password, String step, String progress) {
        this.username = username;
        this.password = password;
        this.step = step;
        this.progress = progress;
    }

    /**
     * 获取
     * @return username
     */
    public String getUsername() {
        return username;
    }

    /**
     * 设置
     * @param username
     */
    public void setUsername(String username) {
        this.username = username;
    }

    /**
     * 获取
     * @return password
     */
    public String getPassword() {
        return password;
    }

    /**
     * 设置
     * @param password
     */
    public void setPassword(String password) {
        this.password = password;
    }

    /**
     * 获取
     * @return step
     */
    public String getStep() {
        return step;
    }

    /**
     * 设置
     * @param step
     */
    public void setStep(String step) {
        this.step = step;
    }

    /**
     * 获取
     * @return progress
     */
    public String getProgress() {
        return progress;
    }

    /**
     * 设置
     * @param progress
     */
    public void setProgress(String progress) {
        this.progress = progress;
    }

    public String toString() {
        return "User{username = " + username + ", password = " + password + ", step = " + step + ", progress = " + progress + "}";
    }
}
