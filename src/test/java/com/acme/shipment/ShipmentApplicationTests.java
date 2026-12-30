package com.acme.shipment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class ShipmentApplicationTests {
    @Autowired ShipmentXmlService xml;
    @Autowired ShipmentRepository repository;
    @Autowired ManifestParser manifests;
    @Autowired CarrierDirectory carriers;
    @Autowired TrackingTokenService tokens;

    @Test
    void xmlRoundTrip() {
        Shipment copy = xml.fromXml(xml.toXml(new Shipment("Singapore", 4)));
        assertEquals("Singapore", copy.getDestination());
        assertEquals(4, copy.getWeightKg());
    }

    @Test
    void savesAndReadsShipment() {
        long id = repository.save(new Shipment("Penang", 7));
        assertEquals("Penang", repository.findById(id).getDestination());
    }

    @Test
    void parsesManifest() {
        assertEquals(List.of("box", "crate"),
                manifests.itemNames("<manifest><item name=\"box\"/><item name=\"crate\"/></manifest>"));
    }

    @Test
    void looksUpCarriersBothWays() {
        assertEquals("SingPost", carriers.carrierFor("SG"));
        assertEquals("MY", carriers.countryFor("PosLaju"));
    }

    @Test
    void verifiesTrackingToken() {
        assertEquals(42L, tokens.verify(tokens.issue(42L)));
    }
}
