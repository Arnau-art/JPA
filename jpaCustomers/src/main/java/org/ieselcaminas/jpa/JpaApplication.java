package org.ieselcaminas.jpa;


import org.ieselcaminas.jpa.entity.Customer;
import org.ieselcaminas.jpa.entity.Note;
import org.ieselcaminas.jpa.repository.CustomerRepository;
import org.ieselcaminas.jpa.repository.NoteRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;
import java.util.Optional;

@SpringBootApplication
public class JpaApplication implements CommandLineRunner {


	public static void main(String[] args) {
		SpringApplication.run(JpaApplication.class, args);
	}
	//En este método definimos nuestro propio código

    private final CustomerRepository customerRepository;

    private final NoteRepository noteRepository;
    public JpaApplication(CustomerRepository customerRepository, NoteRepository noteRepository){
        this.customerRepository = customerRepository;
        this.noteRepository = noteRepository;
    }




    @Override
    public void run(String... args) {
        Customer c = new Customer("Pepe", "García");
        //El repositorio es donde están todos los métodos que tratan con la base de datos.
        //En este caso está haciendo un INSERT ya que el objeto es nuevo
        this.customerRepository.save(c);

        //Pero también puedo modificar un registro
        c.setFirstName("Juan");
        this.customerRepository.save(c);

        //Vamos a seleccionar el Customer con id 1
        //Se escribe 1L porque es un dato escrito a mano de tipo long
        Optional<Customer> clienteOp = this.customerRepository.findById(1L);
        clienteOp.ifPresent(System.out::println);

        //Si queremos acceder al objeto Customer
        if (clienteOp.isPresent()){
            c = clienteOp.get();
            System.out.println(c);
        }

        //El método findAll devuelve todos los registros de la entidad asociada
        this.customerRepository.findAll().forEach(System.out::println);



        //Cuidado que si no existe el registro con ID 5, saltará una excepción
        this.customerRepository.findById(5L)
                .ifPresent(customerRepository::delete);

        // Vamos a hacer una búsqueda por FirstName que  nos devuelva un lista de clientes que tengan ese apellido
        List<Customer> clientes = this.customerRepository.findByFirstName("Pepe");

        clientes.forEach(System.out::println);
        // Que nos devuelve sólo uno
        c = this.customerRepository.findFirstCustomerByFirstName("Pepe");
        /**
         También se puede usar findOneCustomerByFirstName, pero si hay más de un usuario, saltará una excepción
         */



    }

    public void run2(String... args) {
        //Creamos una nota
        // 1º el cliente
        Customer c = customerRepository.findById(1L).get();
        // Y ahora la nota
        Note n = new Note("Primera nota", c);
        noteRepository.save(n);

        Customer c2 = customerRepository.findById(2L).get();
        n = new Note("Primera nota María", c2);
        noteRepository.save(n);

        customerRepository.findCustomersByFirstName("Pepe").forEach(System.out::println);
    }

}
