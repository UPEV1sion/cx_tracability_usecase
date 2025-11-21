package de.doubleslash.cx_traceability_usecase.exception;

/**
 * Exception thrown when the user is authenticated but not authorized to perform the action (403 Forbidden).
 * <br/><br/>
 * <small>
 * Copyright (c) 2025, doubleSlash Net-Business GmbH, http://www.doubleSlash.de
 * <br/><br/>
 * </small>
 *
 * @author emanuel.schaeffer@doubleslash.de
 */
public class ForbiddenException extends RuntimeException {

   public ForbiddenException(final String message) {
      super(message);
   }

   public ForbiddenException() {
      super("Forbidden");
   }
}

