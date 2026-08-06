package devseniorproyectofinal.appjuegos.mapper;

import devseniorproyectofinal.appjuegos.model.DTOs.request.UserDetailsRequestDTO;
import devseniorproyectofinal.appjuegos.model.DTOs.request.UserRequestDTO;
import devseniorproyectofinal.appjuegos.model.DTOs.response.UserDetailsResponseDTO;
import devseniorproyectofinal.appjuegos.model.DTOs.response.UserResponseDTO;
import devseniorproyectofinal.appjuegos.model.entity.TypeUser;
import devseniorproyectofinal.appjuegos.model.entity.User;
import devseniorproyectofinal.appjuegos.model.entity.UserDetails;
import devseniorproyectofinal.appjuegos.model.enums.TypeUserEnum;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-07-26T18:10:29-0500",
    comments = "version: 1.6.3, compiler: Eclipse JDT (IDE) 3.46.100.v20260624-0231, environment: Java 21.0.11 (Eclipse Adoptium)"
)
@Component
public class UserMapperImpl implements UserMapper {

    @Override
    public User toEntity(UserRequestDTO dto) {
        if ( dto == null ) {
            return null;
        }

        User.UserBuilder user = User.builder();

        user.typeUser( userRequestDTOToTypeUser( dto ) );
        user.userDetails( userDetailsRequestDTOToUserDetails( dto.userDetailsRequestDTO() ) );
        user.password( dto.password() );
        user.username( dto.username() );

        return user.build();
    }

    @Override
    public UserResponseDTO toResponseDTO(User user) {
        if ( user == null ) {
            return null;
        }

        String typeUser = null;
        String username = null;

        TypeUserEnum typeUser1 = userTypeUserTypeUser( user );
        if ( typeUser1 != null ) {
            typeUser = typeUser1.name();
        }
        username = user.getUsername();

        UserResponseDTO userResponseDTO = new UserResponseDTO( username, typeUser );

        return userResponseDTO;
    }

    @Override
    public UserDetailsResponseDTO toResponseDetailsDTO(User user) {
        if ( user == null ) {
            return null;
        }

        String name = null;
        String lastName = null;
        String email = null;
        String address = null;
        String phone = null;
        String city = null;

        name = userUserDetailsName( user );
        lastName = userUserDetailsLastName( user );
        email = userUserDetailsEmail( user );
        address = userUserDetailsAddress( user );
        phone = userUserDetailsPhone( user );
        city = userUserDetailsCity( user );

        UserDetailsResponseDTO userDetailsResponseDTO = new UserDetailsResponseDTO( name, lastName, email, address, phone, city );

        return userDetailsResponseDTO;
    }

    protected TypeUser userRequestDTOToTypeUser(UserRequestDTO userRequestDTO) {
        if ( userRequestDTO == null ) {
            return null;
        }

        TypeUser.TypeUserBuilder typeUser = TypeUser.builder();

        typeUser.idTypeUser( userRequestDTO.idTypeUser() );

        return typeUser.build();
    }

    protected UserDetails userDetailsRequestDTOToUserDetails(UserDetailsRequestDTO userDetailsRequestDTO) {
        if ( userDetailsRequestDTO == null ) {
            return null;
        }

        UserDetails.UserDetailsBuilder userDetails = UserDetails.builder();

        userDetails.address( userDetailsRequestDTO.address() );
        userDetails.city( userDetailsRequestDTO.city() );
        userDetails.email( userDetailsRequestDTO.email() );
        userDetails.lastName( userDetailsRequestDTO.lastName() );
        userDetails.name( userDetailsRequestDTO.name() );
        userDetails.phone( userDetailsRequestDTO.phone() );

        return userDetails.build();
    }

    private TypeUserEnum userTypeUserTypeUser(User user) {
        TypeUser typeUser = user.getTypeUser();
        if ( typeUser == null ) {
            return null;
        }
        return typeUser.getTypeUser();
    }

    private String userUserDetailsName(User user) {
        UserDetails userDetails = user.getUserDetails();
        if ( userDetails == null ) {
            return null;
        }
        return userDetails.getName();
    }

    private String userUserDetailsLastName(User user) {
        UserDetails userDetails = user.getUserDetails();
        if ( userDetails == null ) {
            return null;
        }
        return userDetails.getLastName();
    }

    private String userUserDetailsEmail(User user) {
        UserDetails userDetails = user.getUserDetails();
        if ( userDetails == null ) {
            return null;
        }
        return userDetails.getEmail();
    }

    private String userUserDetailsAddress(User user) {
        UserDetails userDetails = user.getUserDetails();
        if ( userDetails == null ) {
            return null;
        }
        return userDetails.getAddress();
    }

    private String userUserDetailsPhone(User user) {
        UserDetails userDetails = user.getUserDetails();
        if ( userDetails == null ) {
            return null;
        }
        return userDetails.getPhone();
    }

    private String userUserDetailsCity(User user) {
        UserDetails userDetails = user.getUserDetails();
        if ( userDetails == null ) {
            return null;
        }
        return userDetails.getCity();
    }
}
