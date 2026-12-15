package com.medicare.hospital.entity;
import jakarta.persistence.*; import java.time.*; import java.util.*;
@Entity @Table(name="users") public class User {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) @Column(name="user_id") private Long userId;
 @Column(nullable=false,unique=true) private String username;
 @Column(nullable=false,unique=true) private String email;
 @Column(name="password_hash",nullable=false) private String passwordHash;
 @Column(nullable=false) private boolean active=true;
 @Column(name="created_at") private LocalDateTime createdAt;
 @ManyToMany(fetch=FetchType.EAGER) @JoinTable(name="user_roles",joinColumns=@JoinColumn(name="user_id"),inverseJoinColumns=@JoinColumn(name="role_id")) private Set<Role> roles=new HashSet<>();
 @PrePersist void created(){createdAt=LocalDateTime.now();}
 public Long getUserId(){return userId;} public void setUserId(Long v){userId=v;} public String getUsername(){return username;} public void setUsername(String v){username=v;} public String getEmail(){return email;} public void setEmail(String v){email=v;} public String getPasswordHash(){return passwordHash;} public void setPasswordHash(String v){passwordHash=v;} public boolean isActive(){return active;} public void setActive(boolean v){active=v;} public LocalDateTime getCreatedAt(){return createdAt;} public void setCreatedAt(LocalDateTime v){createdAt=v;} public Set<Role> getRoles(){return roles;} public void setRoles(Set<Role> v){roles=v;}
}
