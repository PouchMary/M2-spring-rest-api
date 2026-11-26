package kh.edu.istad.b02m2restapi.init;

import jakarta.annotation.PostConstruct;
import kh.edu.istad.b02m2restapi.Repository.UserRepository;
import kh.edu.istad.b02m2restapi.model.User;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;
@Component
@Slf4j
@RequiredArgsConstructor
public class UserInitialization {

    private final UserRepository userRepository;


    @PostConstruct
    void init() {
        log.info("Initialization user data");
        // 1. Create entity object
        User user1 = new User();
        user1.setName("administrator");
        user1.setUsername("mary");
        user1.setPassword("12345");
        user1.setIsActive(true);

        User user2 = new User();
        user2.setName("administrator");
        user2.setUsername("mary");
        user2.setPassword("12345");
        user2.setIsActive(true);

        User user3 = new User();
        user3.setName("administrator");
        user3.setUsername("mary");
        user3.setPassword("12345");
        user3.setIsActive(true);

        if(userRepository.count() == 0){
            userRepository.save(user1);
            userRepository.save(user2);
            userRepository.save(user3);

        }


    }
}
