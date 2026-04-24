package com.example.tpsoap.endpoint;

import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.soap.server.endpoint.annotation.SoapAction;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import javax.xml.parsers.DocumentBuilderFactory;

@Endpoint
public class TemperatureEndpoint {

    private static final String NS = "http://example.com/temperature";

    // Celsius → Fahrenheit : F = C × 9/5 + 32
    @SoapAction("CelsiusToFahrenheit")
    @ResponsePayload
    public Element celsiusToFahrenheit(@RequestPayload Element req) throws Exception {
        float celsius = getFloat(req, "celsius");
        float fahrenheit = celsius * 9f / 5f + 32;
        System.out.println("🌡️ " + celsius + "°C = " + fahrenheit + "°F");
        return buildResponse("CelsiusToFahrenheitResponse", "fahrenheit", fahrenheit);
    }

    // Fahrenheit → Celsius : C = (F - 32) × 5/9
    @SoapAction("FahrenheitToCelsius")
    @ResponsePayload
    public Element fahrenheitToCelsius(@RequestPayload Element req) throws Exception {
        float fahrenheit = getFloat(req, "fahrenheit");
        float celsius = (fahrenheit - 32) * 5f / 9f;
        System.out.println("🌡️ " + fahrenheit + "°F = " + celsius + "°C");
        return buildResponse("FahrenheitToCelsiusResponse", "celsius", celsius);
    }

    // Celsius → Kelvin : K = C + 273.15
    @SoapAction("CelsiusToKelvin")
    @ResponsePayload
    public Element celsiusToKelvin(@RequestPayload Element req) throws Exception {
        float celsius = getFloat(req, "celsius");
        if (celsius < -273.15f) {
            throw new RuntimeException("Température en dessous du zéro absolu !");
        }
        float kelvin = celsius + 273.15f;
        System.out.println("🌡️ " + celsius + "°C = " + kelvin + "K");
        return buildResponse("CelsiusToKelvinResponse", "kelvin", kelvin);
    }

    // Helpers
    private float getFloat(Element el, String tag) {
        return Float.parseFloat(
                el.getElementsByTagNameNS(NS, tag).item(0).getTextContent()
        );
    }

    private Element buildResponse(String responseName, String fieldName, float value)
            throws Exception {
        Document doc = DocumentBuilderFactory.newInstance()
                .newDocumentBuilder().newDocument();
        Element resp  = doc.createElementNS(NS, responseName);
        Element field = doc.createElementNS(NS, fieldName);
        field.setTextContent(String.valueOf(value));
        resp.appendChild(field);
        return resp;
    }
}