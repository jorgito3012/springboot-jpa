package com.jorge.curso.springboot.jpa.springboot_jpa;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;
// import java.util.Optional;
import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.transaction.annotation.Transactional;

import com.jorge.curso.springboot.jpa.springboot_jpa.dto.PersonDto;
import com.jorge.curso.springboot.jpa.springboot_jpa.entities.Person;
import com.jorge.curso.springboot.jpa.springboot_jpa.repositories.PersonRespository;

@SpringBootApplication
public class SpringbootJpaApplication implements CommandLineRunner {

	@Autowired
	private PersonRespository respository;

	public static void main(String[] args) {
		SpringApplication.run(SpringbootJpaApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		update();

	}

	@Transactional(readOnly = true)
	public void whereIn() {

		System.out.println("======================== consulta where In ========================");
		List<Person> persons = respository.getPersonByIds(Arrays.asList(1L, 2L, 5L, 7L));
		persons.forEach( p -> System.out.println(p));

	}

	@Transactional(readOnly = true)
	public void subQueries() {

		System.out.println("======================== consulta por el nombre mas corto y su largo ========================");
		List<Object[]> registers = respository.getShorterName();
		registers.forEach( reg -> {
			String name = (String) reg[0];
			Integer length = (Integer) reg[1];
			System.out.println("nombre = " + name + ", lenght = " + length);
		});

		System.out.println("======================== consulta para obtener el ultimo registro de persona ========================");
		Optional<Person> optionalPerson = respository.getLastRegistration();
		optionalPerson.ifPresent(person -> System.out.println(person));
	}

	@Transactional(readOnly = true)
	public void queriesFunctionAggregation() {

		System.out.println("======================== consulta con el total de registros de la tabla persona ========================");
		Long count = respository.gatTtaolPerson();
		System.out.println(count);

		System.out.println("======================== consulta con el id mas pequeño ========================");
		Long min = respository.getMinId();
		System.out.println(min);

		System.out.println("======================== consulta con el id mas grande ========================");
		Long max = respository.getMaxId();
		System.out.println(max);

		System.out.println("======================== consulta con la longitud del nombre ========================");
		List<Object[]> regs  = respository.getPersonNameLenght();
		regs.forEach(reg -> {
			String name = (String) reg[0];
			Integer length = (Integer) reg[1];
			System.out.println("nombre = " + name + ", lenght = " + length);

		});

		System.out.println("======================== consulta con el nombre mas corto ========================");
		Integer minLengthName = respository.getMinLengthName();
		System.out.println(minLengthName);

		System.out.println("======================== consulta con el nombre mas largo ========================");
		Integer maxLengthName = respository.getMaxLengthName();
		System.out.println(maxLengthName);

		System.out.println("======================== consulta resumen de funciones de agregacion min, max, sum, avg, count ========================");
		Object[] resumeReg = (Object[]) respository.getResumeAggregationFunction();
		System.out.println("min = " + resumeReg[0] + ", max = " + resumeReg[1] + ", sum = " + resumeReg[2] + ", avg = " + resumeReg[3] + ", count = " + resumeReg[4]);
	}

	@Transactional(readOnly = true)
	public void personalizaQueriesBetween() {
		// Scanner sc = new Scanner(System.in);
		System.out.println("======================== consulta por rango con between id ========================");
		// System.out.println("Dime el numero 1: ");
		// Long n1 = sc.nextLong();
		// System.out.println("Dime el numero 2: ");
		// Long n2 = sc.nextLong();
		List<Person> persons = respository.findByIdBetweenOrderByNameAsc (2L, 5L);
		persons.forEach(p -> System.out.println(p));
		// sc.nextLine();
		System.out.println("======================== consulta por rango con between name ========================");
		// System.out.println("Dime la letra 1: ");
		// String l1 = sc.nextLine();
		// System.out.println("Dime la letra 2: ");
		// String l2 = sc.nextLine();
		persons = respository.findByNameBetweenOrderByNameDescLastnameDesc("J", "Q");
		persons.forEach(p -> System.out.println(p));

		// sc.close();
		System.out.println("======================== consulta todo y ordena por el nombre ========================");

		persons = respository.findAllByOrderByNameAscLastnameDesc();
		persons.forEach(p -> System.out.println(p));

	}

	@Transactional(readOnly = true)
	public void personalizedQueries2() {

		System.out.println("======================== consulta por objeto persona y lenguaje ========================");
		List<Object[]> personsRegs = respository.findAllMixPerson();

		personsRegs.forEach(reg -> {
			System.out.println("programmingLanguage: " + reg[1] + " person: " + reg[0]);
		});

		System.out.println("======================== Consulta que puebla y devuelve objeto entity de nua instancia personalizada ========================");
		List<Person> persons = respository.findAllObjectClassPersonPersonalized();
		persons.forEach(p -> System.out.println(p));

		System.out.println("======================== Consulta que puebla y devuelve objeto dto de una clase personalizada ========================");
		List<PersonDto> personDtos = respository.findAllPersonDto();
		personDtos.forEach(p -> System.out.println(p));

	}

	@Transactional(readOnly = true)
	public void personalizedQueriesConcatUpperAndLower() {

		System.out.println("======================== consulta nombre y apellido de persona ========================");
		List<String> names = respository.findAllFullNameConcat();
		names.forEach(n -> System.out.println(n));
		System.out.println("======================== consulta nombre y apellido de persona en mayusculas ========================");
		List<String> names1 = respository.findAllFullNameConcatUpper();
		names1.forEach(n -> System.out.println(n));
		System.out.println("======================== consulta nombre y apellido de persona en minusculas ========================");
		List<String> names2 = respository.findAllFullNameConcatLower();
		names2.forEach(n -> System.out.println(n));
		System.out.println("======================== consulta todos los datos de persona en mayusculas y minusculas ========================");
		List<Object[]> regs = respository.findAllPersonDataListCase();
		regs.forEach(reg -> System.out.println("id: " + reg[0] + ", name: " + reg[1] + ", lastname: " + reg[2] + ", programmingLanguage: " + reg[3]));
	}

	@Transactional(readOnly = true)
	public void personalizedQueriesDistinct() {
		System.out.println("======================== consulta con los nombres de las personas ========================");
		List<String> names = respository.findAllNames();
		names.forEach(n -> System.out.println(n));

		System.out.println("======================== consulta con nombres unicos de personas ========================");
		names = respository.findAllNamesDistinct();
		names.forEach(n -> System.out.println(n));

		System.out.println("======================== sonsulta de los lp unicos ========================");
		List<String> lp = respository.findAllPLDistinct();
		lp.forEach(System.out::println);
		
		System.out.println("======================== consulta de cuantos lp hay distintos ========================");
		long totalLp = respository.findAllPLDistinctCount();
		System.out.println(totalLp);
	}

	@Transactional(readOnly = true)
	public void personalizedQueries() {
		Scanner sc = new Scanner(System.in);
		System.out.println("======================== consulta solo el nombre por el id ========================");
		System.out.println("Ingrese el id: ");
		Long idLeido = sc.nextLong();
		sc.close();

		System.out.println("======================== mostrando solo el nombre ========================");
		String name = respository.getNameById(idLeido);
		System.out.println(name);

		System.out.println("======================== mostrando solo el id ========================");
		Long id = respository.getIdById(idLeido);
		System.out.println(id);

		System.out.println("======================== mostrando solo el nombre completo ========================");
		String fullName = respository.getFullNameById(idLeido);
		System.out.println(fullName);

		System.out.println("======================== consulta por campo personalizado por el id ========================");
		Object[] presonReg = (Object[]) respository.obtenerPersonDataFullById(idLeido);
		System.out.println("id: " + presonReg[0] + ", name: " + presonReg[1] + ", lastname: " + presonReg[2] + ", programmingLanguage: " + presonReg[3]);

		System.out.println("======================== consulta por campos personalizados lista ========================");
		List<Object[]> regs = respository.obtenerPersonDataList();
		regs.forEach(reg -> System.out.println("id: " + reg[0] + ", name: " + reg[1] + ", lastname: " + reg[2] + ", programmingLanguage: " + reg[3]));

	}

	@Transactional
	public void delete() {

		respository.findAll().forEach(p -> System.out.println(p));

		Scanner sc = new Scanner(System.in);
		System.out.println("ingrese el id a eliminar");
		Long id = sc.nextLong();

		respository.deleteById(id);
		respository.findAll().forEach(p -> System.out.println(p));
		sc.close();
	}

	@Transactional
	public void delete2() {

		respository.findAll().forEach(p -> System.out.println(p));

		Scanner sc = new Scanner(System.in);
		System.out.println("ingrese el id a eliminar");
		Long id = sc.nextLong();

		Optional<Person> optionalPerson = respository.findById(id);
		optionalPerson.ifPresentOrElse(respository::delete, () -> System.out.println("El usuario no existe"));

		respository.findAll().forEach(p -> System.out.println(p));
		sc.close();
	}

	@Transactional
	public void update() {

		Scanner sc = new Scanner(System.in);
		System.out.println("Ingrese el Id de la persona:");
		Long id = sc.nextLong();

		Optional<Person> optionalPerson = respository.findById(id);

		// optionalPerson.ifPresent(person -> {
		// System.out.println("Ingrese el lenguaje de programacion:");
		// String programmingLanguaje = sc.next();
		// person.setProgrammingLanguage(programmingLanguaje);
		// Person personDb = respository.save(person);
		// System.out.println(personDb);
		// });

		if (optionalPerson.isPresent()) {
			Person personDb = optionalPerson.orElseThrow();

			System.out.println(personDb);
			System.out.println("Ingrese el lenguaje de programacion:");
			String programmingLanguaje = sc.next();
			personDb.setProgrammingLanguage(programmingLanguaje);
			Person personUpdated = respository.save(personDb);
			System.out.println(personUpdated);
		} else {
			System.out.println("El usuario no existe");
		}
		sc.close();
	}

	@Transactional
	public void create() {

		Scanner sc = new Scanner(System.in);
		System.out.println("Ingrese el nombre");
		String name = sc.next();
		System.out.println("Ingrese el apellido");
		String lastname = sc.next();
		System.out.println("Ingrese el lenguaje de programacion");
		String programmingLanguage = sc.next();
		sc.close();

		Person person = new Person(null, name, lastname, programmingLanguage);

		Person personNew = respository.save(person);
		System.out.println(personNew);

		respository.findById(personNew.getId()).ifPresent(p -> System.out.println(p));
	}

	@Transactional(readOnly = true)
	public void findOne() {
		// Person person = null;
		// Optional<Person> optionalPerson = respository.findById(8L);
		// if (optionalPerson.isPresent()) {
		// person = optionalPerson.get();
		// }
		// System.out.println(person);

		respository.findByNameContaining("se").ifPresent(person -> System.out.println(person));
	}

	@Transactional(readOnly = true)
	public void list() {
		// List<Person> persons = (List<Person>) respository.findAll();
		// List<Person> persons = (List<Person>)
		// respository.buscarByProgrammingLanguage("Java", "Andres");
		List<Person> persons = (List<Person>) respository.findByProgrammingLanguageAndName("Java", "Andres");
		persons.stream().forEach(person -> System.out.println(person));

		List<Object[]> personsValues = respository.obtenerPersonData();
		personsValues.stream().forEach(person -> System.out.println(person[0] + " es experto en " + person[1]));
	}

}
