package controller;

import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import model.Program;
import model.Channel;
import org.w3c.dom.NodeList;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.util.*;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;


public class Parser {

    public List<Channel> parseChannels(String xmlData) throws Exception {
        List<Channel> list = new ArrayList<>();
        Document doc = stringToDocument(xmlData);
        NodeList nodes = doc.getElementsByTagName("channel");

        for (int i = 0; i < nodes.getLength(); i++) {
            Element el = (Element) nodes.item(i);
            int id = Integer.parseInt(el.getAttribute("id"));
            String name = el.getAttribute("name");
            String image = getElementText(el, "image");

            list.add(new Channel(id, name, image));
        }
        return list;
    }


    public List<Program> parseSchedule(String xmlData) throws Exception {
        List<Program> list = new ArrayList<>();
        Document doc = stringToDocument(xmlData);
        NodeList nodes = doc.getElementsByTagName("scheduledepisode");

        for (int i = 0; i < nodes.getLength(); i++) {
            Element el = (Element) nodes.item(i);
            String title  = getElementText(el, "title");
            String description = getElementText(el, "description");
            LocalDateTime start = parseSrTime(getElementText(el, "starttimeutc"));
            LocalDateTime end = parseSrTime(getElementText(el, "endtimeutc"));
            String img = getElementText(el, "imageurl");

            list.add(new Program(title, description, start, end, img));
        }

        return list;


    }


    public LocalDateTime parseSrTime(String utcStr) {
        if(utcStr == null || utcStr.isEmpty()){
            return LocalDateTime.now();
        }
        ZonedDateTime zonedDateTime = ZonedDateTime.parse(utcStr);
        return zonedDateTime.withZoneSameInstant(ZoneId.systemDefault()).toLocalDateTime();
    }

    private String getElementText(Element parent, String tagName){
        NodeList nl = parent.getElementsByTagName(tagName);
        if(nl.getLength() > 0){
            return nl.item(0).getTextContent();
        }
        return "";
    }

    private Document stringToDocument(String xmlData) throws Exception {
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        factory.setNamespaceAware(true);
        DocumentBuilder builder = factory.newDocumentBuilder();
        return (Document) builder.parse(new ByteArrayInputStream(xmlData.getBytes("UTF-8")));

    }

}
