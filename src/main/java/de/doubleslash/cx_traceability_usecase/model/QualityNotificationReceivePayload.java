package de.doubleslash.cx_traceability_usecase.model;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.util.List;

@Data
public class QualityNotificationReceivePayload {
   @NotNull
   private String notificationId;

   @NotNull
   @Pattern(regexp = "CREATED|SENT|RECEIVED|ACKNOWLEDGED|ACCEPTED|DECLINED|CLOSED")
   private String status;

   @NotNull
   @Pattern(regexp = "MINOR|MAJOR|CRITICAL|LIFE-THREATENING")
   private String severity;

   @Size(max = 1000)
   private String information;

   @NotEmpty
   private List<String> listOfAffectedItems;
}