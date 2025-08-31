package clinker.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "user_contacts")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Contact {

    @Id
    private String id;

    @NotBlank(message = "Name cannot be blank")
    @Size(max = 100, message = "Name cannot exceed 100 characters")
    private String name;

    @Email(message = "Email should be valid")
    @Size(max = 150, message = "Email cannot exceed 150 characters")
    private String email;

    @Pattern(regexp = "\\d{10}", message = "Phone number must be 10 digits")
    private String phoneNumber;

    @Size(max = 250, message = "Address cannot exceed 250 characters")
    private String address;

    @NotBlank(message = "Picture cannot be blank")
    @Size(max = 300, message = "Picture URL cannot exceed 300 characters")
    @Pattern(regexp = "^(https?://.*\\.(?:png|jpg|jpeg|gif|bmp))$",
            message = "Picture must be a valid image URL ending with png, jpg, jpeg, gif, or bmp")
    private String picture;


    @Lob
    private String description;

    private boolean favorite = false;

    @Size(max = 200, message = "Website link cannot exceed 200 characters")
    private String websiteLink;

    @Size(max = 200, message = "LinkedIn link cannot exceed 200 characters")
    private String linkedInLink;

    private String cloudinaryImagePublicId;

    @ManyToOne(fetch = FetchType.EAGER)
    private User user;
}
