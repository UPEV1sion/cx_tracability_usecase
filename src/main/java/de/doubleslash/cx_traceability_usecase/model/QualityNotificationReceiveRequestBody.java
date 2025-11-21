package de.doubleslash.cx_traceability_usecase.model;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class QualityNotificationReceiveRequestBody {
   @NotNull
   @Valid
   private StandardNotificationConnectToRequestHeader header;

   @NotNull
   @Valid
   private QualityNotificationReceivePayload content;
}