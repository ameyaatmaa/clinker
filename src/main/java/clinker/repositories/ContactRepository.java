package clinker.repositories;

import clinker.entity.Contact;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.data.rest.core.annotation.RestResource;
import org.springframework.data.repository.query.Param;

@RepositoryRestResource(path = "contacts", collectionResourceRel = "contacts")
public interface ContactRepository extends JpaRepository<Contact, String> {

    // Search by name (case-insensitive, pageable)
    @RestResource(path = "by-name")
    Page<Contact> findByNameContainingIgnoreCase(@Param("name") String name, Pageable pageable);

    // Search by email (exact match, pageable)
    @RestResource(path = "by-email", rel = "by-email")
    Page<Contact> findByEmail(@Param("email") String email, Pageable pageable);

    // Search by phone number (case-insensitive, pageable)
    @RestResource(path = "by-phone", rel = "by-phone")
    Page<Contact> findByPhoneNumberIgnoreCase(@Param("phone") String phone, Pageable pageable);
}
