package uk.nhs.hee.tis.usermanagement.validation;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Set;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import uk.nhs.hee.tis.usermanagement.DTOs.UserDTO;
import uk.nhs.hee.tis.usermanagement.exception.UpdateUserException;

@ExtendWith(MockitoExtension.class)
class UpdateUserValidatorTest {

  @Mock
  private RoleAssociationValidator roleAssociationValidator;

  private UpdateUserValidator updateUserValidator;

  @BeforeEach
  void setUp() {
    updateUserValidator = new UpdateUserValidator(roleAssociationValidator);
  }

  @Test
  void shouldNotThrowWhenUsernameMatchesPath() {
    UserDTO user = new UserDTO();
    user.setName("foo");

    when(roleAssociationValidator.getRoleAssociationErrors(any(), any(), any(), any()))
        .thenReturn(List.of());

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
  void shouldThrowWhenRoleAssociationValidationFails() {
    UserDTO user = new UserDTO();
    user.setName("foo");
    user.setRoles(Set.of("HEE Trust Observer"));

    when(roleAssociationValidator.getRoleAssociationErrors(any(), any(), any(), any()))
        .thenReturn(List.of(RoleAssociationValidator.TRUST_REQUIRED_MESSAGE));

    UpdateUserException exception = assertThrows(UpdateUserException.class,
        () -> updateUserValidator.validate(user, "foo"));

    assertEquals(RoleAssociationValidator.TRUST_REQUIRED_MESSAGE, exception.getMessage());
  }
}

