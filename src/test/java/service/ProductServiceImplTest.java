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

public class ProductServiceImplTest {
	
	private ProductService service;
	
	@BeforeEach
	void setUp() {
		service = new ProductServiceImpl( new InMemoryProductDao());
		service.create(new Product("NB-001", "Spiral Notebook", 3.99, 10));
		
	}
	
	@Test
	void purchaseReducesQuantity() {
		Product result = service.purchase("NB-001", 3);
		assertEquals(7, result.getQuantity());
	}
	
	@Test
	void  purchaseMoreStockThrowsAndLeavesInventoryUnchanged() {
		assertThrows (InsufficientStockException.class,() -> service.purchase("NB-001",100));
		Product product = service.getRequired("NB-001");
		assertEquals (10, product.getQuantity() );
	}
	
	@Test
	void restockIncreasesQuantity() {
		Product result = service.restock("NB-001", 5);
		assertEquals(15, result.getQuantity());
	}
	
	@Test
	void createDuplicateSkuThrows() {
		assertThrows (DuplicateSkuException.class,
				() -> service.create(new Product("NB-001", "Composition Notebook", 5.00, 3)));
	}
	
	@Test
	void getMissingProductThrows() {
		assertThrows (ProductNotFoundException.class,() -> service.getRequired("XX-999"));	
	}
	
	@Test
	void restockZeroThrows() {
		assertThrows (InvalidProductException.class,() -> service.restock("NB-001", 0));
	}

}
