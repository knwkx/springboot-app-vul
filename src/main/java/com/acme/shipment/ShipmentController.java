package com.acme.shipment;

import java.util.List;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class ShipmentController {
    private final ShipmentXmlService xml;
    private final ShipmentRepository repository;
    private final ManifestParser manifests;
    private final CarrierDirectory carriers;
    private final TrackingTokenService tokens;

    public ShipmentController(ShipmentXmlService xml, ShipmentRepository repository, ManifestParser manifests,
                              CarrierDirectory carriers, TrackingTokenService tokens) {
        this.xml = xml;
        this.repository = repository;
        this.manifests = manifests;
        this.carriers = carriers;
        this.tokens = tokens;
    }

    @PostMapping("/shipments")
    public Map<String, Object> create(@RequestBody String body) {
        long id = repository.save(xml.fromXml(body));
        return Map.of("id", id, "trackingToken", tokens.issue(id));
    }

    @GetMapping("/tracking/{token}")
    public Shipment track(@PathVariable("token") String token) {
        return repository.findById(tokens.verify(token));
    }

    @PostMapping("/manifests")
    public List<String> manifest(@RequestBody String body) {
        return manifests.itemNames(body);
    }

    @GetMapping("/carriers/{country}")
    public Map<String, String> carrier(@PathVariable("country") String country) {
        return Map.of("carrier", String.valueOf(carriers.carrierFor(country)));
    }
}
