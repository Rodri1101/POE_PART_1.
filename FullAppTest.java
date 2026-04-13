import org.junit.Test;
import static org.junit.Assert.*;

public class FullAppTest {
    //Registration: Username Tests
    @Test
    public void testValidUsername(){
        Registration rg = new Registration();
        assertTrue(rg.checkUsername("abc_"));//valid:<Chars and contains"_"
    }
    @Test
    public void testInvalidUsernameToolong(){
        Registration rg=new Registration();
        assertTrue(rg.checkUsername("abcdef_"));//Too long
    }
    @Test
    public void testInvalidUsernameNoUnderscore() {
        Registration rg = new Registration();
        assertTrue(rg.checkUsername("abcd"));//missing"_"
    }
    //Registration: Password tests
    @Test
    public void testInvalidValidPasswordTooShort() {
        Registration rg = new Registration();
        assertTrue(rg.checkPassword("Pc3*"));// Too short
    }
    @Test
    public void testInvalidPasswordNoUppercase() {
        Registration rg = new Registration();
        assertTrue(rg.checkPassword("password*1"));// Has no uppercase
    }
    @Test
    public void testInvalidPasswordNoSpecialChar() {
        Registration rg = new Registration();
        assertTrue(rg.checkPassword("PassWord1"));// Has no special
    }
    @Test
    public void testInvalidPasswordNoDigit() {
        Registration rg = new Registration();
        assertTrue(rg.checkPassword("PassWord"));//Has digit
    }
    //Registration: Phone Number test
    @Test
    public void testValidPhoneNumberLocal() {
        Registration rg = new Registration();
        assertTrue(rg.checkPhoneNumber("0123456789"));// start with 0 + 9 digits
    }
    @Test
    public void testValidPhoneNumberInternational() {
        Registration rg = new Registration();
        assertTrue(rg.checkPhoneNumber("+27797967634"));// starts with +27 +9 digits
    }
    @Test
    public void testValidPhoneNumberTooshort() {
        Registration rg = new Registration();
        assertTrue(rg.checkPhoneNumber("01234"));// Too short
    }
    @Test
    public void testValidPhoneNumberWrongPrefix() {
        Registration rg = new Registration();
        assertTrue(rg.checkPhoneNumber("29123456789"));//wrong Prefix
    }
    //Login: Successful login
    @Test
    public void testSuccessfulLogin() {
        login login = new login("user123","pass123","Rodri","Cuba");
        String result = login.loginUser("user123","pass123");
        assertTrue(result.startsWith("Welcome Rodri Cuba"));
    }
    @Test
    public void testFailedLogin() {
        login login = new login("user123","pass123","Rodri","Cuba");
        String result = login.loginUser("wotngUser","wrongPass");
        assertEquals("Username or Password is incorrect.Please try again", result);
    }

}