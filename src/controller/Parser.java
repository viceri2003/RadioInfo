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



    }


    public LocalDateTime parseSrTime(String utcStr) {


    }

    private String getElementText(Element parent, String tagName){
        NodeList nl = parent.getElementsByTagName(tagName);
    }

    private Document stringToDocument(String xmlData) throws Exception {
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        factory.setNamespaceAware(true);
        DocumentBuilder builder = factory.newDocumentBuilder();
        return (Document) builder.parse(new ByteArrayInputStream(xmlData.getBytes("UTF-8")));

    }




}
