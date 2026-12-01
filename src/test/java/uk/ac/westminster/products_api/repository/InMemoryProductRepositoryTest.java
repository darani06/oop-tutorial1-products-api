
package uk.ac.westminster.products_api.repository;

import uk.ac.westminster.products_api.Product;
import uk.ac.westminster.products_api.DigitalProduct;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class InMemoryProductRepositoryTest {

    private InMemoryProductRepository repository;

    @BeforeEach
    void setUp() {
        repository = new InMemoryProductRepository();
    }

    @Test
    void shouldAssignIdWhenSavingNewProduct() {

        // Arrange
        Product notes = new DigitalProduct(
                null, "Course notes", 4.99, "/dl/2", 1.1
        );

        // Act
        Product saved = repository.save(notes);

        // Assert
        assertNotNull(saved.getId());
        assertSame(
                notes,
                repository.findById(saved.getId()).get()
        );
    }

    @Test
    void shouldReturnEmptyWhenIdDoesNotExist() {

        // Act
        var result = repository.findById(999L);

        // Assert
        assertTrue(result.isEmpty());
    }

    @Test
    void shouldDeleteProduct() {

        // Arrange
        Product notes = new DigitalProduct(
                null, "Course notes", 4.99, "/dl/2", 1.1
        );

        Product saved = repository.save(notes);
        Long id = saved.getId();

        // Act
        repository.delete(id);

        // Assert
        assertTrue(repository.findById(id).isEmpty());
    }
}
