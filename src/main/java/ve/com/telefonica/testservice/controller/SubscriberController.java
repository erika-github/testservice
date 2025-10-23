package ve.com.telefonica.testservice.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ve.com.telefonica.testservice.dto.SubscriberRequest;
import ve.com.telefonica.testservice.dto.SubscriberResponse;
import ve.com.telefonica.testservice.services.SubscriberService;

@RestController
@RequestMapping("/subscriber")
@RequiredArgsConstructor
public class SubscriberController {

    private final SubscriberService subscriberService;

    @PostMapping("/filiationData")
    public ResponseEntity<SubscriberResponse> consultSubscriber(@RequestBody SubscriberRequest request) {
        SubscriberResponse response = subscriberService.getSubscriberData(request.getMsisdn());

        // Devuelve el objeto + HTTP 200 OK
        return ResponseEntity.ok(response);
    }
}