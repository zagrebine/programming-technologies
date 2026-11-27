package proxy.model;

import java.util.UUID;

public record User(UserRole role, UUID id, String name){
    public String getName(){
        return name;
    }
    public UserRole getRole(){
        return role;
    }
}
