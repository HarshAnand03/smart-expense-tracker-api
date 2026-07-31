package com.example.expensetracker;

import com.example.expensetracker.model.Expense;
import com.example.expensetracker.repository.ExpenseRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
class ExpensetrackerApplicationTests {

	@Autowired
	private MockMvc mockMvc;

	@Autowired
	private ExpenseRepository expenseRepository;

	@Autowired
	private ObjectMapper objectMapper;

	@BeforeEach
	void cleanDatabase() {
		expenseRepository.deleteAll();
	}

	@Test
	void shouldAddExpense() throws Exception {

		Expense expense = new Expense();
		expense.setTitle("Lunch");
		expense.setAmount(BigDecimal.valueOf(250));
		expense.setCategory("Food");
		expense.setDate(LocalDate.now());

		mockMvc.perform(post("/expenses")
						.contentType(MediaType.APPLICATION_JSON)
						.content(objectMapper.writeValueAsString(expense)))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.title").value("Lunch"))
				.andExpect(jsonPath("$.category").value("Food"));
	}

	@Test
	void shouldReturnAllExpenses() throws Exception {

		Expense expense = new Expense();
		expense.setTitle("Movie");
		expense.setAmount(BigDecimal.valueOf(500));
		expense.setCategory("Entertainment");
		expense.setDate(LocalDate.now());

		expenseRepository.save(expense);

		mockMvc.perform(get("/expenses"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$", hasSize(1)));
	}

	@Test
	void shouldDeleteExpense() throws Exception {

		Expense expense = new Expense();
		expense.setTitle("Coffee");
		expense.setAmount(BigDecimal.valueOf(150));
		expense.setCategory("Food");
		expense.setDate(LocalDate.now());

		Expense saved = expenseRepository.save(expense);

		mockMvc.perform(delete("/expenses/" + saved.getId()))
				.andExpect(status().isOk());

		mockMvc.perform(get("/expenses"))
				.andExpect(jsonPath("$", hasSize(0)));
	}
}