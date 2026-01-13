/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Service;
import com.oracle.wls.shaded.org.apache.bcel.generic.AALOAD;
import dal.UserDAO;
import model.User;
/**
 *
 * @author LAPTOP
 */
public class ProfileService {
   public User getUserByID(int id){
       UserDAO u = new UserDAO();
       return u.getUserByID(id);
   }
   public void UpdateUser(User u){
       UserDAO s = new UserDAO();              
       s.updateUser(u);
   }
   public void UpdatePassword(User u){
       UserDAO s = new UserDAO();              
       s.updatePassword(u);
   }
   public User CheckEmail(String e){
       UserDAO s = new UserDAO();              
       return s.getUserByEmail(e);
   }
}
