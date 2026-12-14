package com.education.ztu;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import java.io.File;

/**
 * Завдання 5: читання, зміна та збереження XML-файлу за допомогою DOM-парсера.
 */
public class XmlDomDemo {

    public static void main(String[] args) throws Exception {
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        factory.setIgnoringElementContentWhitespace(true);
        DocumentBuilder builder = factory.newDocumentBuilder();
        Document document = builder.parse(new File("files/teams.xml"));
        Element root = document.getDocumentElement();

        System.out.println("Читання files/teams.xml:");
        System.out.println(root.getTagName() + ": " + root.getAttribute("name") + ", " + root.getAttribute("year"));
        NodeList teams = root.getElementsByTagName("team");
        for (int i = 0; i < teams.getLength(); i++) {
            Element team = (Element) teams.item(i);
            System.out.println("  Команда " + team.getAttribute("name") + " (ліга " + team.getAttribute("league") + ")");
            NodeList participants = team.getElementsByTagName("participant");
            for (int j = 0; j < participants.getLength(); j++) {
                Element p = (Element) participants.item(j);
                System.out.println("    - " + p.getTextContent() + ", " + p.getAttribute("age") + " р.");
            }
        }

        // Зміни: новий учасник, новий атрибут і зміна значення
        Element students = (Element) teams.item(1);
        Element newStudent = document.createElement("participant");
        newStudent.setAttribute("age", "19");
        newStudent.setTextContent("Taras");
        students.appendChild(newStudent);
        students.setAttribute("captain", "Mykola");
        root.setAttribute("year", "2027");

        removeWhitespace(root);
        Transformer transformer = TransformerFactory.newInstance().newTransformer();
        transformer.setOutputProperty(OutputKeys.INDENT, "yes");
        transformer.setOutputProperty(OutputKeys.ENCODING, "UTF-8");
        transformer.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "4");
        File output = new File("files/teams_updated.xml");
        transformer.transform(new DOMSource(document), new StreamResult(output));
        System.out.println("\nДодано учасника Taras і атрибут captain, рік змінено на 2027.");
        System.out.println("Збережено у " + output.getPath());
    }

    /** Прибирає порожні текстові вузли, щоб Transformer коректно розставив відступи. */
    private static void removeWhitespace(org.w3c.dom.Node node) {
        NodeList children = node.getChildNodes();
        for (int i = children.getLength() - 1; i >= 0; i--) {
            org.w3c.dom.Node child = children.item(i);
            if (child.getNodeType() == org.w3c.dom.Node.TEXT_NODE && child.getTextContent().isBlank()) {
                node.removeChild(child);
            } else {
                removeWhitespace(child);
            }
        }
    }
}
