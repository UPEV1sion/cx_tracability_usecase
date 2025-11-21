package de.doubleslash.cx_traceability_usecase.model;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class QualityNotificationUpdatePayload {
   @NotNull
   private String notificationId;

   @Pattern(regexp = "CREATED|SENT|RECEIVED|ACKNOWLEDGED|ACCEPTED|DECLINED|CLOSED")
   private String status;

   @Pattern(regexp = "MINOR|MAJOR|CRITICAL|LIFE-THREATENING")
   private String severity;

   @Size(max = 1000)
   private String information;
}
