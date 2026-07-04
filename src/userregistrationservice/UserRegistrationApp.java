package userregistrationservice;

public class UserRegistrationApp {
    public static void main(String[] args){
        UserRepository repository = new InMemoryUserRepository();
        UserRegistrationService service = new UserRegistrationService(repository);

        RegisterUserRequest request = new RegisterUserRequest(
                "john",
                "john@example.com",
                "Password123"
        );

        User user = service.register(request);

        System.out.println("Registered user: " + user.getUsername());

        testRegister(service, new RegisterUserRequest("a", "john@example.com", "Password123"));
        testRegister(service, new RegisterUserRequest("john doe", "john@example.com", "Password123"));
        testRegister(service, new RegisterUserRequest("anna", "wrong-email", "Password123"));
        testRegister(service, new RegisterUserRequest("anna", "anna@example.com", "password"));
    }

    public static void testRegister(UserRegistrationService service, RegisterUserRequest request){
        try{
            User user = service.register(request);
            System.out.println("Registered user: " + user.getUsername());
        } catch(IllegalArgumentException exception) {
            System.out.println("Registration failed: " + exception.getMessage());
        }
    }
}
