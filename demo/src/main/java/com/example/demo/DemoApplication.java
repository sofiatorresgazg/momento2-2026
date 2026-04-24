package com.example.demo;

import com.example.demo.data.dto.ProductoDTO;
import com.example.demo.data.dto.UsuarioDTO;
import com.example.demo.repository.service.UsuarioService;
import com.example.demo.service.ProductoService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}

	@Bean
	CommandLineRunner run(ProductoService productoService, UsuarioService usuarioService) {
		return args -> {
			ProductoDTO p = new ProductoDTO("Camisa", 50000);
			UsuarioDTO u = new UsuarioDTO("Sofia", "sofia@email.com");

			productoService.guardar(p);
			usuarioService.guardar(u);

			productoService.listar().forEach(prod -> System.out.println(prod.getNombre() + " - " + prod.getPrecio()));

			usuarioService.listar().forEach(user -> System.out.println(user.getNombre() + " - " + user.getEmail()));
		};
	}
}
