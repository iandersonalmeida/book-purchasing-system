package ian.projects.catalogservice.infrastructure.repository;


import ian.projects.catalogservice.domain.Catalog;
import ian.projects.catalogservice.domain.CatalogRepository;

public class InMemoryCatalogRepository implements CatalogRepository {

	private Catalog catalog;	

	public InMemoryCatalogRepository(Catalog catalog) {
		this.catalog = catalog;
	}

	@Override
	public Catalog getCatalog() {
		return catalog;
	}
}
