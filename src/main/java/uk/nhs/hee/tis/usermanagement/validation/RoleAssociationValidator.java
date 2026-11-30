package uk.nhs.hee.tis.usermanagement.validation;

import static uk.nhs.hee.tis.usermanagement.constants.UserRoleConstants.ROLES_REQUIRING_PROGRAMME;
import static uk.nhs.hee.tis.usermanagement.constants.UserRoleConstants.ROLES_REQUIRING_TRUST;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.stereotype.Component;
import uk.nhs.hee.tis.usermanagement.exception.UserCreationException;

/**
 * Validates role-specific trust/programme association requirements.
 */
@Component
public class RoleAssociationValidator {

  public static final String TRUST_REQUIRED_MESSAGE =
      "At least one Trust must be selected for the role";
  public static final String PROGRAMME_REQUIRED_MESSAGE =
      "At least one programme must be selected for the role";

  /**
   * Validate role association requirements and return any validation messages.
   *
   * @param roles                The user roles being validated
   * @param associatedTrusts     Associated trusts supplied in the request
   * @param associatedProgrammes Associated programmes supplied in the request
   * @return validation messages describing any missing required associations
   */
  public List<String> getRoleAssociationErrors(
      Set<String> roles,
      Set<String> associatedTrusts,
      Set<String> associatedProgrammes) {

    List<String> errors = new ArrayList<>();

    if (CollectionUtils.containsAny(roles, ROLES_REQUIRING_TRUST)
        && CollectionUtils.isEmpty(associatedTrusts)) {
      errors.add(TRUST_REQUIRED_MESSAGE);
    }

    if (CollectionUtils.containsAny(roles, ROLES_REQUIRING_PROGRAMME)
        && CollectionUtils.isEmpty(associatedProgrammes)) {
      errors.add(PROGRAMME_REQUIRED_MESSAGE);
    }

    return errors;
  }

  /**
   * Validate role association requirements.
   *
   * @param roles                The user roles being validated
   * @param associatedTrusts     Associated trusts supplied in the request
   * @param associatedProgrammes Associated programmes supplied in the request
   */
  public void validate(
      Set<String> roles,
      Set<String> associatedTrusts,
      Set<String> associatedProgrammes) {

    List<String> errors = getRoleAssociationErrors(roles, associatedTrusts, associatedProgrammes);
    if (!errors.isEmpty()) {
      throw new UserCreationException(String.join("; ", errors));
    }
  }

}

