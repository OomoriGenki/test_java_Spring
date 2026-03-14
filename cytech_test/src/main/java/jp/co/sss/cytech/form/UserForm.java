package jp.co.sss.cytech.form;

public class UserForm {

    private String userName;
    private String userNameKana;
    private String email;
    private String passwords;

    // getter / setter
    public String getUserName() {
        return userName;
    }
    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getUserNameKana() {
        return userNameKana;
    }
    public void setUserNameKana(String userNameKana) {
        this.userNameKana = userNameKana;
    }

    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }

    public String getPasswords() {
        return passwords;
    }
    public void setPasswords(String passwords) {
        this.passwords = passwords;
    }
}