package ClassAssignments.Assignments_03;

public class LoginValidation {
    static String usernames = "user1";
    static String password = "pass@123";
    static void authenticate(String user,String pass){
        if(usernames.equals(user) && password.equals(pass)){
            System.out.println("Login successfully...!");
        }
        else throw new RuntimeException("Invalid Login");
    }

    public static void main(String[] args) {
        try{
            authenticate("user1","pass@123");
        }catch (RuntimeException e){
            System.out.println(e.getMessage());
        }finally {
            System.out.println("Login Attempt Completed");
        }
    }
}
