package userregistrationservice;

public class UserRegistrationService {
    private final UserRepository userRepository;
    private long nextId = 1;

    public UserRegistrationService(UserRepository userRepository){
        this.userRepository = userRepository;
    }

    public User register(RegisterUserRequest request){
        if(request == null){
            throw new IllegalArgumentException("Request is required!");
        }

        if(!validateUsername(request.getUsername())){
            throw new IllegalArgumentException("Invalid username");
        }

        if(!validateEmail(request.getEmail())){
            throw new IllegalArgumentException("Invalid email");
        }

        if(!validatePassword(request.getPassword())){
            throw new IllegalArgumentException("Invalid password");
        }

        User newUser = new User(nextId++, request.getUsername(),
                request.getEmail(), request.getPassword(), true);
        userRepository.save(newUser);

        return newUser;
    }

    private boolean validateUsername(String username){
        return  username != null
                && !username.isBlank()
                && username.length() >= 3
                && username.length() <= 15
                && !username.contains(" ")
                && Character.isLetter(username.charAt(0))
                && !userRepository.existsByUsername(username);
    }

    private boolean validateEmail(String email){
        return email != null
                && !email.isBlank()
                && email.contains("@")
                && email.contains(".")
                && !userRepository.existsByEmail(email);
    }

    private boolean validatePassword(String password){
        return password != null
                && password.length() >= 8
                && !password.contains(" ")
                && password.chars().anyMatch(Character::isUpperCase)
                && password.chars().anyMatch(Character::isDigit)
                && password.chars().anyMatch(Character::isLowerCase);
    }
}
