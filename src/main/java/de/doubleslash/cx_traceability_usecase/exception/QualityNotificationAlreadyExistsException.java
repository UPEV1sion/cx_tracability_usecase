package de.doubleslash.cx_traceability_usecase.exception;

import java.util.UUID;

/**
 * Exception thrown when a quality notification with the same ID already exists (409 Conflict).
 * <br/><br/>
 * <small>
 * Copyright (c) 2025, doubleSlash Net-Business GmbH, http://www.doubleSlash.de
 * <br/><br/>
 * </small>
 *
 * @author emanuel.schaeffer@doubleslash.de
 */
public class QualityNotificationAlreadyExistsException extends RuntimeException {

   public QualityNotificationAlreadyExistsException(final String message) {
      super(message);
   }

   public QualityNotificationAlreadyExistsException(final UUID notificationId) {
      super(String.format("Quality notification with ID '%s' already exists", notificationId));
   }
}

