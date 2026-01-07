package com.example.demo.entity;
import java.util.Collection;
import java.util.List;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.example.demo.Enum.Role;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.PrePersist;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity(name = "user_details")
public class User implements UserDetails {

    private static final long serialVersionUID = 1L;

	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userId;

    @Column(unique = true, nullable = false, length = 30)
    private String userName;

    @Column(nullable = false)
    private String password;

  
    @Enumerated(EnumType.STRING)
    @Column(length = 10)
    private Role role;

    @Column(length = 20)
    private String firstName;

    @Column(length = 20)
    private String lastName;

    @Column(length = 1)
    private String isEnable;

    @PrePersist
    void setIsEnable() {
        if (this.isEnable == null) {
            this.isEnable = "F";
        }
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of(new SimpleGrantedAuthority(role.name()));
    }

    @Override
    public String getUsername() { return userName; }
    
    @Override
    public String getPassword() { return password; }
    
    @Override
    public boolean isEnabled() { return "F".equals(this.isEnable); }
    
    @Override public boolean isAccountNonExpired() { return true; }
    
    @Override public boolean isAccountNonLocked() { return true; }
    
    @Override public boolean isCredentialsNonExpired() { return true; }

	

}
