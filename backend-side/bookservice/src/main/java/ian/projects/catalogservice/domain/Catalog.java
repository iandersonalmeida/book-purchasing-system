package ian.projects.catalogservice.domain;

import java.util.ArrayList;
import java.util.List;

public class Catalog {

	private List<BookEntity> books = new ArrayList<>();

	public void addBook(BookEntity bookEntity) {

		books.add(bookEntity);
	}

	public List<BookEntity> getBook() {

		return books;
	}
}
