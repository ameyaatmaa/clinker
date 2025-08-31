package clinker.repositories;

import clinker.entity.User;
import clinker.projections.UserProjections;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.stereotype.Repository;

@Repository
@RepositoryRestResource(excerptProjection = UserProjections.class)
public interface UserRepository extends JpaRepository<User, String> {


}
