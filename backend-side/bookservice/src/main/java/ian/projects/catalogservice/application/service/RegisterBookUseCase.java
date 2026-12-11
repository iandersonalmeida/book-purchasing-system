package ian.projects.catalogservice.application.service;

import ian.projects.catalogservice.domain.BookEntity;
import ian.projects.catalogservice.domain.Catalog;
import ian.projects.catalogservice.domain.CatalogRepository;
import ian.projects.catalogservice.domain.ISBN;
import ian.projects.catalogservice.domain.Price;

public class RegisterBookUseCase {

	private CatalogRepository catalogRepository;

	public RegisterBookUseCase(CatalogRepository catalogRepository) {
		super();
		this.catalogRepository = catalogRepository;
		
	}

	public CatalogRepository getCatalogRepository() {
		return catalogRepository;
	}
	
	public Catalog getCatalogFromRepository() {
		
		return catalogRepository.getCatalog();
	}
	
	public String registerBook(ISBN isbn, String title, String author, Price price) {
		
		BookEntity bookEntity = new BookEntity(isbn, title, author, price);
		
		catalogRepository.getCatalog().addBookInCatalog(bookEntity);
		
		return "Book registered successfully!";
		
		
	}

}
