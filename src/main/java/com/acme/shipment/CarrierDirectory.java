package com.acme.shipment;

import org.apache.commons.collections.BidiMap;
import org.apache.commons.collections.bidimap.DualHashBidiMap;
import org.springframework.stereotype.Component;

@Component
public class CarrierDirectory {
    private final BidiMap carriers = new DualHashBidiMap();

    public CarrierDirectory() {
        carriers.put("SG", "SingPost");
        carriers.put("MY", "PosLaju");
    }

    public String carrierFor(String country) {
        return (String) carriers.get(country);
    }

    public String countryFor(String carrier) {
        return (String) carriers.getKey(carrier);
    }
}
