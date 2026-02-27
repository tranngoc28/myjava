package com.myteam.myapp.controllers.auth;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LoginForm {

    @NotBlank(message = "メールアドレスとパスワードを入力してください。")
    @Pattern(regexp = "^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$", message = "メールアドレスの形式が正しくありません。")
    private String email;

    @Size(min = 8, max = 20, message = "パスワードは8文字～20文字以内で入力してください。")
    @Pattern(regexp = "^[A-Za-z0-9!@#$%^&*()_+=\\-{}\\[\\]:;\"'<>,.?/]+$", message = "パスワードは半角英数字・記号のみ入力してください")
    private String password;
}
