package ve.com.telefonica.testservice.dto;

import lombok.Data;
import java.util.List;

@Data
public class RelatedParty {
    private String role;
    private String cardNr;
    private String givenNames;
    private String familyNames;
    private String tradingName;
    private String type;
    private List<GeographicAddress> geographicAddress;
}
