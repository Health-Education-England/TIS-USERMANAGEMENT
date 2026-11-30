package uk.nhs.hee.tis.usermanagement.validation;

import java.util.List;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Component;
import uk.nhs.hee.tis.usermanagement.DTOs.UserDTO;
import uk.nhs.hee.tis.usermanagement.exception.UpdateUserException;

/**
 * Validates update-user request fields before updating a user.
 */
@Component
public class UpdateUserValidator {

  private final RoleAssociationValidator roleAssociationValidator;

  /**
   * Constructor for UpdateUserValidator.
   *
   * @param roleAssociationValidator RoleAssociationValidator to use for role association
   *                                 validation
   */
  public UpdateUserValidator(RoleAssociationValidator roleAssociationValidator) {
    this.roleAssociationValidator = roleAssociationValidator;
  }

  /**
   * Validate that the username in the request body matches the username in the path.
   *
   * @param user     The update-user request payload
   * @param username The username path variable
   */
  public void validateUsernameMatchesPath(UserDTO user, String username) {
    if (!StringUtils.equals(user.getName(), username)) {
      throw new UpdateUserException("Username in request body must match username in path.");
    }
  }

  /**
   * Validate role-specific trust/programme association requirements.
   *
   * @param user The update-user request payload
   */
  public void validateRoleAssociations(UserDTO user) {
    List<String> roleValidationErrors = roleAssociationValidator.getRoleAssociationErrors(
        user.getRoles(), user.getAssociatedTrusts(), user.getAssociatedProgrammes());

    if (!roleValidationErrors.isEmpty()) {
      throw new UpdateUserException(String.join("; ", roleValidationErrors));
    }
  }
}

