package uk.nhs.hee.tis.usermanagement.validation;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.Set;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import uk.nhs.hee.tis.usermanagement.DTOs.UserDTO;
import uk.nhs.hee.tis.usermanagement.exception.UpdateUserException;

class UpdateUserValidatorTest {

  private UpdateUserValidator updateUserValidator;

  @BeforeEach
  void setUp() {
    updateUserValidator = new UpdateUserValidator();
  }

  @Test
  void shouldNotThrowWhenUsernameMatchesPath() {
    UserDTO user = new UserDTO();
    user.setName("foo");

    assertDoesNotThrow(() -> updateUserValidator.validate(user, "foo"));
  }

  @Test
  void shouldThrowWhenUsernameDoesNotMatchPath() {
    UserDTO user = new UserDTO();
    user.setName("bar");

    UpdateUserException exception = assertThrows(UpdateUserException.class,
        () -> updateUserValidator.validate(user, "foo"));

    assertEquals("Username in request body must match username in path.",
        exception.getMessage());
  }

  @Test
  void shouldNotValidateRoleAssociationsInUpdateUserValidator() {
    UserDTO user = new UserDTO();
    user.setName("foo");
    user.setRoles(Set.of("HEE Trust Observer"));

    // Roles/associations are now validated by UserResource via RoleAssociationValidator.
    assertDoesNotThrow(() -> updateUserValidator.validate(user, "foo"));
  }
}

