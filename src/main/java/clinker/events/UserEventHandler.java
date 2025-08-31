package clinker.events;


import clinker.entity.User;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.rest.core.annotation.HandleBeforeCreate;
import org.springframework.data.rest.core.annotation.HandleBeforeSave;
import org.springframework.data.rest.core.annotation.RepositoryEventHandler;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
@RepositoryEventHandler(User.class)
public class UserEventHandler {

    private Logger log = LoggerFactory.getLogger(UserEventHandler.class);

//    @HandleBeforeSave
//    public void handelBeforeSave(User user) {
//
//        user.setId(UUID.randomUUID().toString());
//    }


    @HandleBeforeCreate
    public void handleBeforeCreate(User user) {
        // Generate UUID as string
        if (user.getId() == null || user.getId().isEmpty()) {
            user.setId(UUID.randomUUID().toString());
        }

        log.info("going to create user: {}", user.getEmail());
    }

}
