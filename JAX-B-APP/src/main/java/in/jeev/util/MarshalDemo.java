package in.jeev.util;

import java.io.File;

import in.jeev.binding.Address;
import in.jeev.binding.Person;
import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Marshaller;

public class MarshalDemo {

		public static void main(String[] args) throws JAXBException {
			Address add = new Address();
			add.setCity("Hyd");
			add.setState("Telangana");
			add.setCountry("India");
			Person p = new Person();
			p.setName("Jeev");
			p.setEmail("jeev@gmail.com");
			p.setGender("Male");
			p.setId(101);
			p.setAddress(add);
			JAXBContext con = JAXBContext.newInstance(Person.class);
			Marshaller mar = con.createMarshaller();
			mar.marshal(p, new File("person.xml"));
			System.out.println("done");
		}
}
