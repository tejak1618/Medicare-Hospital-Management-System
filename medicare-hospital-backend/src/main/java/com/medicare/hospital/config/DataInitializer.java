package com.medicare.hospital.config;
import com.medicare.hospital.entity.*; import com.medicare.hospital.repository.RoleRepository; import org.springframework.boot.CommandLineRunner; import org.springframework.context.annotation.Bean; import org.springframework.context.annotation.Configuration;
@Configuration public class DataInitializer {@Bean CommandLineRunner roles(RoleRepository repo){return args->{for(RoleName n:RoleName.values())if(repo.findByRoleName(n).isEmpty()){Role r=new Role();r.setRoleName(n);repo.save(r);}};}}
