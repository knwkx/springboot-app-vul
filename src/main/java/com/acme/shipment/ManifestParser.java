package com.acme.shipment;

import java.io.StringReader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.dom4j.Document;
import org.dom4j.DocumentException;
import org.dom4j.Element;
import org.dom4j.io.SAXReader;
import org.springframework.stereotype.Component;

@Component
public class ManifestParser {

    public List<String> itemNames(String xml) {
        try {
            Document document = new SAXReader().read(new StringReader(xml));
            List<String> names = new ArrayList<>();
            Iterator<?> items = document.getRootElement().elementIterator("item");
            while (items.hasNext()) {
                names.add(((Element) items.next()).attributeValue("name"));
            }
            return names;
        } catch (DocumentException e) {
            throw new IllegalArgumentException("Invalid manifest", e);
        }
    }
}
