package controllers;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;
import java.util.UUID;

import entities.Endereco;
import entities.Funcionario;

public class FuncionarioController {

	public void cadastrarFuncionario() {
		
		//criando objeto da classe scanner
		var scanner = new Scanner(System.in);
		
		System.out.println("\nCADASTRO DE FUNCIONARIO: \n");
		
		//criando um objeto da classe funcionario
		var funcionario = new Funcionario();
		
		//instanciando o atributo funcionario
		funcionario.setEndereco(new Endereco());
		
		
		//IDs 
		funcionario.setId(UUID.randomUUID()); //gerando um id aleatorio para o funcionario
		funcionario.getEndereco().setId(UUID.randomUUID()); //gerando um id aleatorio para o endereço do funcionario
		
		
		System.out.println("INFORME O NOME.....:");
		funcionario.setNome(scanner.nextLine());
		
		System.out.println("CPF..........:");
		funcionario.setCpf(scanner.nextLine());
		
		System.out.println("DATA DE ADMISSÃO dd/MM/yyyy");
		var input = scanner.nextLine();
		var dataAdmissao = LocalDate.parse(input, DateTimeFormatter.ofPattern("dd/MM/yyyy"));
		funcionario.setDataAdmissao(dataAdmissao);
		
		System.out.println("LOGRADOURO...........:");
		funcionario.getEndereco().setLogradouro(scanner.nextLine());
		
		System.out.println("COMPLEMENTO...........:");
		funcionario.getEndereco().setComplemento(scanner.nextLine());
		
		System.out.println("BAIRRO...........:");
		funcionario.getEndereco().setBairro(scanner.nextLine());
		
		System.out.println("CIDADE...........:");
		funcionario.getEndereco().setCidade(scanner.nextLine());
		
		System.out.println("ESTADO...........:");
		funcionario.getEndereco().setEstado(scanner.nextLine());
		
		System.out.println("CEP...........:");
		funcionario.getEndereco().setCep(scanner.nextLine());
		
		
		
		scanner.close();
					
	}
	
}
