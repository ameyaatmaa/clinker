package clinker.projections;


import clinker.entity.Contact;
import clinker.entity.User;

import org.springframework.data.rest.core.config.Projection;


@Projection(name = "user-projection",types = { User.class})
public interface UserProjections {
//     String getId();
     String getName();
     String getEmail();

}
