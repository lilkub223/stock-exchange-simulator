package prices;
import java.util.TreeMap;



public class UserManager {
    private final TreeMap<String,User> userMap =new TreeMap<>();
    private static UserManager instance;

    private UserManager(){

    }
    public static UserManager getInstance(){
        if(instance==null){
            instance=new UserManager();
        }
        return instance;
    }
    public void init(String[] usersIn) throws DataValidationException, InvalidArgumentException {
        if(usersIn==null){
            throw new DataValidationException("Array cannot be null");
        }

        for(String s:usersIn){
            User userObj=new User(s);
            userMap.put(s,userObj);

        }

    }
    public void updateTradable(String userId, TradableDTO o) throws DataValidationException {
        if(userId==null){
            throw new DataValidationException("User ID cannot be null");
        }
        if(o==null){
            throw new DataValidationException("TradableDTO cannot be null");
        }
        if(!userMap.containsKey(userId)){
            throw new DataValidationException("User does not exist");
        }
       User user=userMap.get(userId);
        user.updateTradable(o);
    }
    public User getUser(String userId) throws DataValidationException {
        if(!userMap.containsKey(userId)){
            throw new DataValidationException("User does not exist");
        }
        return userMap.get(userId);
    }
    @Override
    public String toString() {
        StringBuilder strb = new StringBuilder();

        for (User u : userMap.values()) {
            strb.append(u.toString()).append("\n");
        }

        return strb.toString();
    }
}
