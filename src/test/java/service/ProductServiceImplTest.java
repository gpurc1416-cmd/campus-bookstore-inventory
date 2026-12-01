package service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import dao.InMemoryProductDao;
import exception.DuplicateSkuException;
import exception.InsufficientStockException;
import exception.InvalidProductException;
import exception.ProductNotFoundException;
import model.Product;

/**
 * Unit tests for ProductServiceImpl (extra credit: unit testing with JUnit 5).
 *
 * Each test sets up a situation, runs one service method, and asserts the result.
 */
public class ProductServiceImplTest {
	
	private ProductService service;
	
	/** Runs before EVERY test: a fresh, empty store plus one notebook with 10 in stock. */
	@BeforeEach
	void setUp() {
		service = new ProductServiceImpl( new InMemoryProductDao());
		service.create(new Product("NB-001", "Spiral Notebook", 3.99, 10));
		
	}
	
	@Test
	void purchaseReducesQuantity() {
		Product result = service.purchase("NB-001", 3);
		assertEquals(7, result.getQuantity());          // 10 - 3 = 7
	}
	
	@Test
	void  purchaseMoreStockThrowsAndLeavesInventoryUnchanged() {
		// () -> wraps the call so assertThrows can run it and watch for the exception
		assertThrows (InsufficientStockException.class,() -> service.purchase("NB-001",100));
		
		// The rejected purchase must not have changed the stock
		Product product = service.getRequired("NB-001");
		assertEquals (10, product.getQuantity() );
	}
	
	@Test
	void restockIncreasesQuantity() {
		Product result = service.restock("NB-001", 5);
		assertEquals(15, result.getQuantity());        // 10+ 5 = 15
	}
	
	@Test
	void createDuplicateSkuThrows() {
		// NB-001 already exists from setUp()
		assertThrows (DuplicateSkuException.class,
				() -> service.create(new Product("NB-001", "Composition Notebook", 5.00, 3)));
	}
	
	@Test
	void getMissingProductThrows() {
		// XX-999 was never created
		assertThrows (ProductNotFoundException.class,() -> service.getRequired("XX-999"));	
	}
	
	@Test
	void restockZeroThrows() {
		assertThrows (InvalidProductException.class,() -> service.restock("NB-001", 0));
	}

}
