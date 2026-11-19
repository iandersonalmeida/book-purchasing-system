package ian.projects.backend.domain;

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

import ian.projects.catalogservice.domain.BookEntity;
import ian.projects.catalogservice.domain.Catalog;
import ian.projects.catalogservice.domain.ISBN;
import ian.projects.catalogservice.domain.Price;
import ian.projects.catalogservice.infrastructure.repository.InMemoryCatalogRepository;

//This class represents all the behaviors we are exploring around the Aggregate Catalog.

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class CatalogTests {

	private static final Logger logger = LoggerFactory.getLogger(CatalogTests.class);

	// Repository
	// Behaviors...................................................................................
	@Test
	@Order(1)
	void repositoryShouldReturnTheExistingCatalog() {
		logger.info("=================Repository Behaviors=======================");
		logger.info("repositoryShouldReturnTheExistingCatalog() TEST - 1");

		// Given
		Catalog existingCatalog = new Catalog();
		InMemoryCatalogRepository inMemoryCatalogRepository = new InMemoryCatalogRepository(existingCatalog);

		// When
		Catalog catalog = inMemoryCatalogRepository.getCatalog();

		// Then
		logger.info("catalog: " + catalog);
		logger.info("existingCatalog: " + existingCatalog);
		logger.info("--------------------------------------------------");
		assertSame(catalog, existingCatalog);

	}

	@Test
	@Order(2)
	void shouldReturnCatalogWithUpdatedState() {

		logger.info("shouldReturnCatalogWithUpdatedState() TEST - 2");

		// Given
		String value = "978-0-596-52068-7";

		ISBN isbn = new ISBN(value);

		BigDecimal amount = new BigDecimal("10.00");

		Currency currency = Currency.getInstance("EUR");

		Price price = new Price(amount, currency);

		String author = "Eric Evans";

		String title = "Domain-Driven Design";

		BookEntity bookEntity = new BookEntity(isbn, title, author, price);

		Catalog existingCatalog = new Catalog();

		InMemoryCatalogRepository inMemoryCatalogRepository = new InMemoryCatalogRepository(existingCatalog);

		// When
		existingCatalog.addBook(bookEntity);

		// Then
		assertEquals(inMemoryCatalogRepository.getCatalog().getBook(), existingCatalog.getBook());
		logger.info("inMemoryCatalogRepository.getCatalog(): " + inMemoryCatalogRepository.getCatalog().getBook());
		logger.info("existingCatalog: " + existingCatalog.getBook());

	}

	// Catalog
	// Behaviors..................................................................................................

	@Test
	@Order(3)
	void catalogShouldAddBook() {
		logger.info("=================Catalog Behaviors=======================");
		logger.info("catalogShouldAddBook() TEST - 1");

		// Given
		String value = "978-0-596-52068-7";

		ISBN isbn = new ISBN(value);

		BigDecimal amount = new BigDecimal("10.00");

		Currency currency = Currency.getInstance("EUR");

		Price price = new Price(amount, currency);

		String author = "Eric Evans";

		String title = "Domain-Driven Design";

		BookEntity bookEntity = new BookEntity(isbn, title, author, price);

		Catalog existingCatalog = new Catalog();

		// When
		existingCatalog.addBook(bookEntity);

		// Then
		logger.info("BookEntity addded: " + bookEntity);
		logger.info("BookEntity in the existingCatalog: " + existingCatalog.getBook().get(0));
		logger.info("--------------------------------------------------");
		assertEquals(existingCatalog.getBook().get(0), bookEntity);
	}

}
