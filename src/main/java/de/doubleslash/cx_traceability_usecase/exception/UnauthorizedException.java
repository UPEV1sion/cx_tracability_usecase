package de.doubleslash.cx_traceability_usecase.exception;

/**
 * Exception thrown when authentication is required but missing or invalid (401 Unauthorized).
 * <br/><br/>
 * <small>
 * Copyright (c) 2025, doubleSlash Net-Business GmbH, http://www.doubleSlash.de
 * <br/><br/>
 * </small>
 *
 * @author emanuel.schaeffer@doubleslash.de
 */
public class UnauthorizedException extends RuntimeException {

   public UnauthorizedException(final String message) {
      super(message);
   }

   public UnauthorizedException() {
      super("Not authorized");
   }
}

