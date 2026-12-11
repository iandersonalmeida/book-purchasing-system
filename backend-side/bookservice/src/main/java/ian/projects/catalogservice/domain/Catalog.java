package ian.projects.catalogservice.domain;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class Catalog {

	private static final Logger log = LoggerFactory.getLogger(Catalog.class);

	private List<BookEntity> books = new ArrayList<>();

	public void addBookInCatalog(BookEntity bookEntity) {

		boolean bookAlreadyExists = books.contains(bookEntity);
		//log.info("book already exists = " + bookAlreadyExists);

		if (bookAlreadyExists) {
			throw new IllegalArgumentException("There is already a book in the catalog with this ISBN!");
		} else {
			books.add(bookEntity);
			//log.info("Book added Successfully!");
		}

	}

	public List<BookEntity> getBook() {

		return books;
	}

}
