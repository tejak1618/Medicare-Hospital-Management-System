package com.medicare.hospital.entity;
import jakarta.persistence.*;
@Entity @Table(name="roles") public class Role {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) @Column(name="role_id") private Long roleId;
 @Enumerated(EnumType.STRING) @Column(name="role_name",unique=true,nullable=false) private RoleName roleName;
 public Long getRoleId(){return roleId;} public void setRoleId(Long id){roleId=id;} public RoleName getRoleName(){return roleName;} public void setRoleName(RoleName n){roleName=n;}
}
