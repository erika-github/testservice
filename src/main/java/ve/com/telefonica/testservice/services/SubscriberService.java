package ve.com.telefonica.testservice.services;

import org.springframework.stereotype.Service;
import ve.com.telefonica.testservice.dto.*;

import java.util.Arrays;
import java.util.List;

@Service
public class SubscriberService {

    public SubscriberResponse getSubscriberData(String msisdn) {
        // Construimos la respuesta ficticia
        SubscriberResponse response = new SubscriberResponse();
        response.setSubscriberId("523523");

        BillingAccount billingAccount = new BillingAccount();
        billingAccount.setId("376767");
        response.setBillingAccount(billingAccount);

        response.setStatus("Active");

        GeographicAddress address = new GeographicAddress();
        address.setStreetName("Avenida Francisco de Miranda");
        address.setBuildingName("El Parque");
        address.setSuburb("Los Palos Grandes");
        address.setLocality("CHACAO");
        address.setParish("CHACAO");
        address.setCity("CARACAS");
        address.setStateOrProvince("BOLIVARIANO DE MIRANDA");
        address.setAddressDetail("some text");

        RelatedParty party = new RelatedParty();
        party.setRole("usingCustomer");
        party.setCardNr("23444444");
        party.setGivenNames("Severus");
        party.setFamilyNames("Snape");
        party.setTradingName("some text");
        party.setType("Cliente Natural");
        party.setGeographicAddress(List.of(address));
        response.setRelatedParty(party);

        ProductCharacteristic imei = new ProductCharacteristic();
        imei.setName("IMEI");
        imei.setValue("some text");

        ProductCharacteristic iccid = new ProductCharacteristic();
        iccid.setName("ICCID");
        iccid.setValue("some text");

        response.setProductCharacteristic(Arrays.asList(imei, iccid));
        response.setPaymentType("PREPAGO");

        return response;
    }
}