package de.doubleslash.cx_traceability_usecase.model;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class QualityNotificationReceiveRequestBody {
   @NotNull
   private StandardNotificationConnectToRequestHeader header;
   
   @NotNull
   private QualityNotificationReceivePayload content;
}