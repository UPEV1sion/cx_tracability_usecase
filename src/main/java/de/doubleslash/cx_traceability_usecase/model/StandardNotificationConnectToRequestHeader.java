package de.doubleslash.cx_traceability_usecase.model;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class StandardNotificationConnectToRequestHeader {
   @NotNull
   @Pattern(regexp = """
         (^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$)|
         (^urn:uuid:[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$)
         """)
   private String messageId;

   @NotNull
   @Pattern(regexp = "Traceability-QualityNotification-(?:Investigation|Alert):2.0.0",
         message = "context must be a valid value")
   private String context;

   @NotNull
   @Pattern(regexp = """
         -?([1-9][0-9]{3,}|0[0-9]{3})
         -(0[1-9]|1[0-2])
         -(0[1-9]|[12][0-9]|3[01])
         T(([01][0-9]|2[0-3])
         :[0-5][0-9]:[0-5][0-9]
         (\\.[0-9]+)
         ?|(24:00:00(\\.0+)?))
         (Z|([+\\-])((0[0-9]|1[0-3])
         :[0-5][0-9]|14:00))?
         """)
   private String sentDateTime;

   @NotNull
   @Pattern(regexp = "^BPNL[0-9]{8}[a-zA-Z0-9]{4}$")
   private String senderBpn;

   @NotNull
   @Pattern(regexp = "^BPNL[0-9]{8}[a-zA-Z0-9]{4}$")
   private String receiverBpn;

   @Pattern(regexp = """
         -?([1-9][0-9]{3,}|0[0-9]{3})
         -(0[1-9]|1[0-2])
         -(0[1-9]|[12][0-9]|3[01])
         T(([01][0-9]|2[0-3])
         :[0-5][0-9]:[0-5][0-9]
         (\\.[0-9]+)
         ?|(24:00:00(\\.0+)?))
         (Z|([+\\-])((0[0-9]|1[0-3])
         :[0-5][0-9]|14:00))?
         """)
   private String expectedResponseBy;

   @Pattern(regexp = """
         (^[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$)
         |(^urn:uuid:[0-9a-fA-F]{8}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{4}-[0-9a-fA-F]{12}$)
         """)
   private String relatedMessageId;

   @NotNull
   @Pattern(regexp = """
         ^(0|[1-9][0-9]*)
         .(0|[1-9][0-9]*)
         .(0|[1-9][0-9]*)
         (-(0|[1-9A-Za-z-][0-9A-Za-z-]*)
         (.[0-9A-Za-z-]+)*)
         ?([0-9A-Za-z-]+(.[0-9A-Za-z-]+)*)?$
         """)
   private String version;
}