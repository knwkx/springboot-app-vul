package com.acme.shipment;

import com.thoughtworks.xstream.XStream;
import org.springframework.stereotype.Service;

@Service
public class ShipmentXmlService {
    private final XStream xstream = new XStream();

    public ShipmentXmlService() {
        xstream.alias("shipment", Shipment.class);
    }

    public String toXml(Shipment shipment) {
        return xstream.toXML(shipment);
    }

    public Shipment fromXml(String xml) {
        return (Shipment) xstream.fromXML(xml);
    }
}
