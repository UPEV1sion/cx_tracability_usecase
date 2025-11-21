package de.doubleslash.cx_traceability_usecase.exception;

/**
 * Exception thrown when a quality notification is syntactically correct but semantically invalid (422 Unprocessable Entity).
 * Examples: affected item is not known, status cannot be changed, etc.
 * <br/><br/>
 * <small>
 * Copyright (c) 2025, doubleSlash Net-Business GmbH, http://www.doubleSlash.de
 * <br/><br/>
 * </small>
 *
 * @author emanuel.schaeffer@doubleslash.de
 */
public class QualityNotificationSemanticException extends RuntimeException {

   public QualityNotificationSemanticException(final String message) {
      super(message);
   }

   public QualityNotificationSemanticException(final String field, final String reason) {
      super(String.format("Semantic validation failed for '%s': %s", field, reason));
   }
}

