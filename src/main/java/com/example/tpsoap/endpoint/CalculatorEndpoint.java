package com.example.tpsoap.endpoint;

import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;
import javax.xml.parsers.DocumentBuilderFactory;

@Endpoint
public class CalculatorEndpoint {

    private static final String NS = "http://example.com/calculator";

    @PayloadRoot(namespace = NS, localPart = "AddRequest")
    @ResponsePayload
    public Element add(@RequestPayload Element req) throws Exception {
        float a = getFloat(req, "a"), b = getFloat(req, "b");
        System.out.println("Add: " + a + " + " + b + " = " + (a + b));
        return buildResponse(a + b);
    }

    @PayloadRoot(namespace = NS, localPart = "SubtractRequest")
    @ResponsePayload
    public Element subtract(@RequestPayload Element req) throws Exception {
        float a = getFloat(req, "a"), b = getFloat(req, "b");
        System.out.println("Subtract: " + a + " - " + b + " = " + (a - b));
        return buildResponse(a - b);
    }

    @PayloadRoot(namespace = NS, localPart = "MultiplyRequest")
    @ResponsePayload
    public Element multiply(@RequestPayload Element req) throws Exception {
        float a = getFloat(req, "a"), b = getFloat(req, "b");
        System.out.println("Multiply: " + a + " * " + b + " = " + (a * b));
        return buildResponse(a * b);
    }

    @PayloadRoot(namespace = NS, localPart = "DivideRequest")
    @ResponsePayload
    public Element divide(@RequestPayload Element req) throws Exception {
        float a = getFloat(req, "a"), b = getFloat(req, "b");
        if (b == 0) throw new RuntimeException("Division par zéro impossible");
        System.out.println("Divide: " + a + " / " + b + " = " + (a / b));
        return buildResponse(a / b);
    }

    @PayloadRoot(namespace = NS, localPart = "ModuloRequest")
    @ResponsePayload
    public Element modulo(@RequestPayload Element req) throws Exception {
        float a = getFloat(req, "a"), b = getFloat(req, "b");
        if (b == 0) throw new RuntimeException("Modulo par zéro impossible");
        System.out.println("Modulo: " + a + " % " + b + " = " + (a % b));
        return buildResponse(a % b);
    }

    @PayloadRoot(namespace = NS, localPart = "PowerRequest")
    @ResponsePayload
    public Element power(@RequestPayload Element req) throws Exception {
        float a = getFloat(req, "a"), b = getFloat(req, "b");
        if (b < 0) throw new RuntimeException("Exposant négatif non supporté");
        float result = (float) Math.pow(a, b);
        System.out.println("Power: " + a + " ^ " + b + " = " + result);
        return buildResponse(result);
    }

    private float getFloat(Element el, String tag) {
        NodeList nodes = el.getElementsByTagNameNS(NS, tag);
        if (nodes.getLength() == 0) {
            nodes = el.getElementsByTagName(tag);
        }
        return Float.parseFloat(nodes.item(0).getTextContent().trim());
    }

    private Element buildResponse(float result) throws Exception {
        Document doc = DocumentBuilderFactory.newInstance()
                .newDocumentBuilder().newDocument();
        Element resp = doc.createElementNS(NS, "CalculatorResponse");
        Element res  = doc.createElementNS(NS, "result");
        res.setTextContent(String.valueOf(result));
        resp.appendChild(res);
        return resp;
    }
}