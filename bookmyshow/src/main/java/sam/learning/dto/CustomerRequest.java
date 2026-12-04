package sam.learning.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class CustomerRequest {

    private String fullName;
    private String city;
    private String phoneNumber;
    private String email;
    private String userName;
    private String password;


}
