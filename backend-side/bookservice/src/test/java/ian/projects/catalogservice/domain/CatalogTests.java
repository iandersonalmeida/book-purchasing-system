package ian.projects.catalogservice.domain;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

import java.math.BigDecimal;
import java.util.Currency;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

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
		existingCatalog.addBookInCatalog(bookEntity);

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
		existingCatalog.addBookInCatalog(bookEntity);

		// Then
		logger.info("BookEntity addded: " + bookEntity);
		logger.info("BookEntity in the existingCatalog: " + existingCatalog.getBook().get(0));
		logger.info("--------------------------------------------------");
		assertEquals(existingCatalog.getBook().get(0), bookEntity);
	}

	@Test
	@Order(4)
	void catalogShouldRejectDuplicateISBN() {
		logger.info("catalogShouldRejectDuplicateISBN() TEST - 2");

		// Given
		String value = "978-0-596-52068-7";

		ISBN isbn = new ISBN(value);

		BigDecimal amount = new BigDecimal("10.00");

		Currency currency = Currency.getInstance("EUR");

		Price price = new Price(amount, currency);

		String author = "Eric Evans";

		String title = "Domain-Driven Design ";

		String value2 = "978-0-596-52068-7";

		ISBN isbn2 = new ISBN(value2);

		BigDecimal amount2 = new BigDecimal("10.00");

		Currency currency2 = Currency.getInstance("EUR");

		Price price2 = new Price(amount2, currency2);

		String author2 = "Eric Evans";

		String title2 = "Domain-Driven Design 2";

		BookEntity bookEntity1 = new BookEntity(isbn, title, author, price);
		BookEntity bookEntity2 = new BookEntity(isbn2, title2, author2, price2);

		logger.info("bookEntity1 from CatalogTests: " + bookEntity1);
		logger.info("bookEntity2 from CatalogTests: " + bookEntity2);

		Catalog existingCatalog = new Catalog();

		// When
		Exception bookAdditionException = Assertions.assertThrows(IllegalArgumentException.class, () -> {
			existingCatalog.addBookInCatalog(bookEntity1);
			existingCatalog.addBookInCatalog(bookEntity2);
		});

		// Then
		assertEquals("There is already a book in the catalog with this ISBN!", bookAdditionException.getMessage());
		assertEquals(1, existingCatalog.getBook().size());
		assertEquals("9780596520687", bookEntity1.getIsbn().getValue());
		assertSame(existingCatalog.getBook().get(0), bookEntity1);

	}

}
