package ve.com.telefonica.testservice.dto;

import lombok.Data;
import java.util.List;

@Data
public class SubscriberResponse {
    private String subscriberId;
    private BillingAccount billingAccount;
    private String status;
    private RelatedParty relatedParty;
    private List<ProductCharacteristic> productCharacteristic;
    private String paymentType;
}
