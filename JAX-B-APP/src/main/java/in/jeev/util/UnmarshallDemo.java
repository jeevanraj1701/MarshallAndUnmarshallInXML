package in.jeev.util;

import java.io.File;

import in.jeev.binding.Person;
import jakarta.xml.bind.JAXB;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Unmarshaller;

public class UnmarshallDemo {
	
	public static void main(String[] args) throws JAXBException {
		JAXBContext con = JAXBContext.newInstance(Person.class);
		Unmarshaller unmar = con.createUnmarshaller();
		Person p = (Person) unmar.unmarshal(new File("Person.xml"));
		System.out.println(p);
	}
}
