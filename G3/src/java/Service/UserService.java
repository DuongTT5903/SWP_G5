package Service;

import dal.UserDAO;
import java.sql.SQLException;
import model.User;

public class UserService {
    
    private final UserDAO userDao = new UserDAO();
    public void registerUser(User user) throws SQLException{
        userDao.registerUser(user);
    }
    public User loginUser(String user, String password) throws SQLException{
        return userDao.loginUser(user, password);
    }
    public boolean checkFullNameExists(String fullName) throws SQLException{
        return userDao.checkFullNameExists(fullName);
    }
    public boolean checkEmailExists(String email) throws SQLException{
        return userDao.checkEmailExists(email);
    }
    public String getRoleIDByEmail(String email) throws SQLException{
        return userDao.getRoleIDByEmail(email);
    }

}