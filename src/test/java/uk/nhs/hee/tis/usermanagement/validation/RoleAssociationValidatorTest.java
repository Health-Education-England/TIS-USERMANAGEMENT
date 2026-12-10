package uk.nhs.hee.tis.usermanagement.validation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.Set;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class RoleAssociationValidatorTest {

  private static final String TRUST_OBSERVER = "HEE Trust Observer";
  private static final String PROGRAMME_OBSERVER = "HEE Programme Observer";
  private static final String LEAD_EMPLOYER = "Lead Employer";
  private static final String TRUST_A = "Trust A";
  private static final String PROGRAMME_A = "Programme A";
  private static final String LOCAL_OFFICE_A = "Local Office A";

  private RoleAssociationValidator roleAssociationValidator;

  @BeforeEach
  void setUp() {
    roleAssociationValidator = new RoleAssociationValidator();
  }

  @Test
  void shouldReturnTrustErrorWhenTrustRoleHasNoTrustAssociation() {
    List<String> errors = roleAssociationValidator.getRoleAssociationErrors(Set.of(TRUST_OBSERVER),
        null, null, null);

    assertEquals(List.of(RoleAssociationValidator.TRUST_REQUIRED_MESSAGE), errors);
  }

  @Test
  void shouldReturnProgrammeErrorWhenProgrammeRoleHasNoProgrammeAssociation() {
    List<String> errors = roleAssociationValidator.getRoleAssociationErrors(
        Set.of(PROGRAMME_OBSERVER), null, null, null);

    assertEquals(List.of(RoleAssociationValidator.PROGRAMME_REQUIRED_MESSAGE), errors);
  }

  @Test
  void shouldReturnDbcErrorWhenDbcRoleHasNoLocalOfficeAssociation() {
    List<String> errors = roleAssociationValidator.getRoleAssociationErrors(
        Set.of(LEAD_EMPLOYER), null, null, null);

    assertEquals(List.of(RoleAssociationValidator.DBC_REQUIRED_MESSAGE), errors);
  }

  @Test
  void shouldReturnNoErrorsWhenRequiredAssociationsArePresent() {
    List<String> errors = roleAssociationValidator.getRoleAssociationErrors(
        Set.of(TRUST_OBSERVER, PROGRAMME_OBSERVER), Set.of(TRUST_A), Set.of(PROGRAMME_A),
        Set.of(LOCAL_OFFICE_A));

    assertTrue(errors.isEmpty());
  }
}