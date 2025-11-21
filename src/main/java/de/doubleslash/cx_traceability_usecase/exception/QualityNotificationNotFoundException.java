package de.doubleslash.cx_traceability_usecase.exception;

/**
 * Exception thrown when a quality notification is not found (404).
 * <br/><br/>
 * <small>
 * Copyright (c) 2025, doubleSlash Net-Business GmbH, http://www.doubleSlash.de
 * <br/><br/>
 * </small>
 *
 * @author emanuel.schaeffer@doubleslash.de
 */
public class QualityNotificationNotFoundException extends RuntimeException {

   public QualityNotificationNotFoundException(final String message) {
      super(message);
   }

   public QualityNotificationNotFoundException(final String notificationId, final String reason) {
      super(String.format("Quality notification with ID '%s' not found: %s", notificationId, reason));
   }
}

