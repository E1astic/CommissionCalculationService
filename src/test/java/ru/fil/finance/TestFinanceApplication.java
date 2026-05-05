package ru.fil.finance;

import org.springframework.boot.SpringApplication;

public class TestFinanceApplication {

	public static void main(String[] args) {
		SpringApplication.from(FinanceApplication::main).run(args);
	}

}
