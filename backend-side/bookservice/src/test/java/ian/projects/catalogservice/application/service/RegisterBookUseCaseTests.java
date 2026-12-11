package ian.projects.catalogservice.application.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

import java.math.BigDecimal;
import java.util.Currency;

import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import ian.projects.catalogservice.domain.Catalog;
import ian.projects.catalogservice.domain.ISBN;
import ian.projects.catalogservice.domain.Price;
import ian.projects.catalogservice.domain.CatalogRepository;
import ian.projects.catalogservice.infrastructure.repository.InMemoryCatalogRepository;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class RegisterBookUseCaseTests {

	private static final Logger logger = LoggerFactory.getLogger(RegisterBookUseCase.class);

	@Test
	@Order(1)
	void shouldAccessCatalogRepository() {
		//logger.info("shouldCreateAndRegisterBook TEST - 1");

		// Given
		Catalog existingCatalog = new Catalog();
		CatalogRepository catalogRepository = new InMemoryCatalogRepository(existingCatalog);

		// When
		RegisterBookUseCase registerBookUseCase = new RegisterBookUseCase(catalogRepository);

		// Then
		assertSame(catalogRepository, registerBookUseCase.getCatalogRepository());
		// logger.info("catalog Repository :"+catalogRepository+" and
		// "+"createBookUseCase from getCatalogRepository(): "+
		// createBookUseCase.getCatalogRepository());
	}

	@Test
	@Order(2)
	void shouldGetCatalogFromRepository() {
		//logger.info("shouldCreateAndRegisterBook TEST - 2");

		// Given
		Catalog existingCatalog = new Catalog();
		CatalogRepository catalogRepository = new InMemoryCatalogRepository(existingCatalog);

		// When
		RegisterBookUseCase registerBookUseCase = new RegisterBookUseCase(catalogRepository);
		Catalog Expectedcatalog = registerBookUseCase.getCatalogFromRepository();

		// Then
		assertSame(Expectedcatalog, existingCatalog);
		//logger.info("Expectedcatalog: " + Expectedcatalog, "existingCatalog: " + existingCatalog);
	}

	@Test
	@Order(3)
	void shouldCreateAndRegisterBook() {
		//logger.info("shouldCreateAndRegisterBook TEST - 3");

		// Given...
		String value = "978-0-596-52068-7";
		BigDecimal amount = new BigDecimal("10.00");
		Currency currency = Currency.getInstance("EUR");

		// Book
		ISBN isbn = new ISBN(value);
		String author = "Eric Evans";
		String title = "Domain-Driven Design";
		Price price = new Price(amount, currency);

		// CatalogRepository
		Catalog existingCatalog = new Catalog();
		CatalogRepository catalogRepository = new InMemoryCatalogRepository(existingCatalog);

		// When
		RegisterBookUseCase registerBookUseCase = new RegisterBookUseCase(catalogRepository);
		Catalog catalog = registerBookUseCase.getCatalogFromRepository();
		String bookRegisteredSuccessfully;
		bookRegisteredSuccessfully = registerBookUseCase.registerBook(isbn, title, author, price);
		//bookRegisteredSuccessfully = registerBookUseCase.registerBook(isbn, title, author, price);
		
		// Then
		assertEquals(1, catalog.getBook().size());
		assertEquals(isbn, catalog.getBook().get(0).getIsbn());
		assertEquals("Book registered successfully!", bookRegisteredSuccessfully);
		

	}

}
