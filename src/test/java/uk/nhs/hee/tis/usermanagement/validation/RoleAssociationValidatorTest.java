package uk.nhs.hee.tis.usermanagement.validation;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;
import java.util.Set;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import uk.nhs.hee.tis.usermanagement.exception.UserCreationException;

class RoleAssociationValidatorTest {

  private static final String TRUST_OBSERVER = "HEE Trust Observer";
  private static final String PROGRAMME_OBSERVER = "HEE Programme Observer";
  private static final String TRUST_A = "Trust A";
  private static final String PROGRAMME_A = "Programme A";

  private RoleAssociationValidator roleAssociationValidator;

  @BeforeEach
  void setUp() {
    roleAssociationValidator = new RoleAssociationValidator();
  }

  @Test
  void shouldReturnTrustErrorWhenTrustRoleHasNoTrustAssociation() {
    List<String> errors = roleAssociationValidator.getRoleAssociationErrors(Set.of(TRUST_OBSERVER),
        null, null);

    assertEquals(List.of(RoleAssociationValidator.TRUST_REQUIRED_MESSAGE), errors);
  }

  @Test
  void shouldReturnProgrammeErrorWhenProgrammeRoleHasNoProgrammeAssociation() {
    List<String> errors = roleAssociationValidator.getRoleAssociationErrors(
        Set.of(PROGRAMME_OBSERVER), null, null);

    assertEquals(List.of(RoleAssociationValidator.PROGRAMME_REQUIRED_MESSAGE), errors);
  }

  @Test
  void shouldReturnNoErrorsWhenRequiredAssociationsArePresent() {
    List<String> errors = roleAssociationValidator.getRoleAssociationErrors(
        Set.of(TRUST_OBSERVER, PROGRAMME_OBSERVER), Set.of(TRUST_A), Set.of(PROGRAMME_A));

    assertEquals(List.of(), errors);
  }

  @Test
  void shouldThrowWhenValidateCalledWithMissingAssociations() {
    Set<String> roles = Set.of(TRUST_OBSERVER);

    UserCreationException exception = assertThrows(UserCreationException.class,
        () -> roleAssociationValidator.validate(roles, null, null));

    assertEquals(RoleAssociationValidator.TRUST_REQUIRED_MESSAGE, exception.getMessage());
  }

  @Test
  void shouldNotThrowWhenValidateCalledWithRequiredAssociations() {
    assertDoesNotThrow(
        () -> roleAssociationValidator.validate(Set.of(TRUST_OBSERVER, PROGRAMME_OBSERVER),
            Set.of(TRUST_A), Set.of(PROGRAMME_A)));
  }
}