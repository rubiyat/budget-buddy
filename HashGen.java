import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class HashGen {
    public static void main(String[] args) {
        BCryptPasswordEncoder encoder = new BCryptPasswordEncoder(10);
        System.out.println("Admin@1234  = " + encoder.encode("Admin@1234"));
        System.out.println("User@1234   = " + encoder.encode("User@1234"));
    }
}
