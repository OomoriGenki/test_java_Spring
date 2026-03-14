package jp.co.sss.cytech.form;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public class PurchaseForm {

    @NotBlank(message = "名前は必須です")
    private String userName;

    @NotBlank(message = "住所は必須です")
    private String address;

    // 任意入力
    private String apartment;

    @NotBlank(message = "カード番号は必須です")
    @Pattern(regexp = "^[0-9]{15}$", message = "カード番号は15桁の数字で入力してください")
    private String cardNumber;

    // ===== Getter / Setter =====

    public String getUserName() { return userName; }
    public void setUserName(String userName) { this.userName = userName; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getApartment() { return apartment; }
    public void setApartment(String apartment) { this.apartment = apartment; }

    public String getCardNumber() { return cardNumber; }
    public void setCardNumber(String cardNumber) { this.cardNumber = cardNumber; }
}