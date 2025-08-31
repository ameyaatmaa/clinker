package clinker.events;

import clinker.entity.Contact;
import clinker.entity.User;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.rest.core.annotation.HandleBeforeCreate;
import org.springframework.data.rest.core.annotation.HandleBeforeSave;
import org.springframework.data.rest.core.annotation.RepositoryEventHandler;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
@RepositoryEventHandler(Contact.class)
public class ContactEventHandler {

    private Logger log = LoggerFactory.getLogger(ContactEventHandler.class);

    @HandleBeforeCreate
    public void handleBeforeCreate(Contact contact) {
        // Generate UUID if id is null or empty
        if (contact.getId() == null || contact.getId().isEmpty()) {
            contact.setId(UUID.randomUUID().toString());
        }

        // Ensure the contact has a user assigned
        User user = contact.getUser();
        if (user == null) {
            throw new IllegalStateException("Cannot create contact without assigning a user!");
        }

        log.info("Going to create contact: '{}' for user: {}", contact.getName(), user.getEmail());
    }

    @HandleBeforeSave
    public void handleBeforeSave(Contact contact) {
        // Prevent saving a contact without a user
        if (contact.getUser() == null) {
            throw new IllegalStateException("Cannot save contact without assigning a user!");
        }

        log.info("Updating contact: '{}' (ID: {}) for user: {}",
                contact.getName(), contact.getId(), contact.getUser().getEmail());
    }
}
