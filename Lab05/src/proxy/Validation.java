package proxy;

import proxy.model.User;
import proxy.model.UserRole;

public class Validation {
    public static boolean canAcsess(User user, String fileName){
        if(user.getRole().equals(UserRole.ADMIN)){
            return true;
        }
        return false;
    }
}
