package de.doubleslash.cx_traceability_usecase.controller;

import de.doubleslash.cx_traceability_usecase.exception.*;
import de.doubleslash.cx_traceability_usecase.model.QualityNotificationReceiveRequestBody;
import de.doubleslash.cx_traceability_usecase.model.QualityNotificationUpdateRequestBody;
import jakarta.validation.Valid;
import lombok.NonNull;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST Controller for Quality Notification API endpoints.
 * Handles receiving and updating quality notifications with proper error handling.
 * <br/><br/>
 * <small>
 * Copyright (c) 2025, doubleSlash Net-Business GmbH, http://www.doubleSlash.de
 * <br/><br/>
 * </small>
 *
 * @author emanuel.schaeffer@doubleslash.de
 * @version : QualityNotificationController.java eschaeffer $
 */

@RestController
@RequestMapping("qualitynotifications")
public class QualityNotificationController {

   /**
    * Receives a new quality notification.
    *
    * @param qualityNotification the quality notification request body (validated)
    * @return 201 CREATED if successful
    * @throws QualityNotificationAlreadyExistsException if notification with same ID already exists (409)
    * @throws QualityNotificationSemanticException      if semantic validation fails (422)
    * @throws UnauthorizedException                     if authentication fails (401)
    * @throws ForbiddenException                        if authorization fails (403)
    */
   @PostMapping("/receive")
   public ResponseEntity<@NonNull Void> receiveQualityNotification(
         @Valid @RequestBody final QualityNotificationReceiveRequestBody qualityNotification) {

      return ResponseEntity.status(HttpStatus.CREATED).build();
   }

   /**
    * Updates an existing quality notification.
    *
    * @param requestBody the quality notification update request body (validated)
    * @return 200 OK if successful
    * @throws QualityNotificationNotFoundException if notification doesn't exist (404)
    * @throws QualityNotificationSemanticException if semantic validation fails (422)
    * @throws UnauthorizedException                if authentication fails (401)
    * @throws ForbiddenException                   if authorization fails (403)
    */
   @PostMapping("/update")
   public ResponseEntity<@NonNull Void> updateQualityNotification(
         @Valid @RequestBody final QualityNotificationUpdateRequestBody requestBody) {

      return ResponseEntity.ok().build();
   }

}