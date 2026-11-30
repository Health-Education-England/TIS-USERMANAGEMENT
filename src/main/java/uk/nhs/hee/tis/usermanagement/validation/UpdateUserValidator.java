package uk.nhs.hee.tis.usermanagement.validation;

import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Component;
import uk.nhs.hee.tis.usermanagement.DTOs.UserDTO;
import uk.nhs.hee.tis.usermanagement.exception.UpdateUserException;

/**
 * Validates update-user request fields before updating a user.
 */
@Component
public class UpdateUserValidator {

  /**
   * Run all update-user validations.
   *
   * @param user     The update-user request payload
   * @param username The username path variable
   */
  public void validate(UserDTO user, String username) {
    validateUsernameMatchesPath(user, username);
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
}