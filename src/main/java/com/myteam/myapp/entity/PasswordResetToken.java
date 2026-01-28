package com.myteam.myapp.entity;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
@Entity
@Table(name = "password_reset_tokens")
@Getter @Setter
public class PasswordResetToken {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "user_id", nullable = false)
    private Long userId; 

    @Column(name = "token", nullable = false)
    private String token;

    @Column(name = "expiredAt", nullable = false)
    private LocalDateTime expiredAt; 
    
    @Column(name = "used_flg", nullable = false)
    private Boolean usedFlg = false;

    
    protected PasswordResetToken() {}

    public PasswordResetToken(Long user_id, String token, LocalDateTime expired_at) {
        this.userId = user_id;
        this.token = token;
        this.expiredAt = expired_at;
        this.usedFlg = false;
      
    }
    
    
}
