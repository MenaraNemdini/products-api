
package uk.ac.westminster.products_api;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import uk.ac.westminster.products_api.repository.ProductRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductRepository repository;

    @InjectMocks
    private ProductService service;

    @Test
    void shouldReturnAllProducts() {

        DigitalProduct ebook = new DigitalProduct(
                1L, "E-book", 9.99, "/dl/1", 10.0
        );

        when(repository.findAll()).thenReturn(List.of(ebook));

        List<Product> result = service.getAllProducts();

        assertEquals(1, result.size());
        assertEquals("E-book", result.get(0).getName());
    }

    @Test
    void shouldReturnProductById() {

        DigitalProduct ebook = new DigitalProduct(
                1L, "E-book", 9.99, "/dl/1", 10.0
        );

        when(repository.findById(1L)).thenReturn(Optional.of(ebook));

        Optional<Product> result = service.findById(1L);

        assertTrue(result.isPresent());
        assertEquals("E-book", result.get().getName());
    }

    @Test
    void shouldReturnEmptyWhenProductNotFound() {

        when(repository.findById(99L)).thenReturn(Optional.empty());

        Optional<Product> result = service.findById(99L);

        assertTrue(result.isEmpty());
    }

    @Test
    void shouldSaveNewProduct() {

        DigitalProduct ebook = new DigitalProduct(
                null, "New E-book", 12.99, "/dl/new", 10.0
        );

        when(repository.save(ebook)).thenReturn(ebook);

        service.addProduct(ebook);

        verify(repository).save(ebook);
    }

    @Test
    void shouldDeleteProduct() {

        service.deleteById(1L);

        verify(repository).delete(1L);
    }

}
