
package uk.ac.westminster.products_api;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DigitalProductTest {

    @Test
    void shouldUpdatePriceWhenValid() {
        DigitalProduct ebook = new DigitalProduct(
                1L, "E-book", 9.99, "/dl/1", 4.2
        );

        ebook.setPrice(7.49);

        assertEquals(7.49, ebook.getPrice(), 0.001);
    }

    @Test
    void shouldRejectNegativePrice() {
        DigitalProduct ebook = new DigitalProduct(
                1L, "E-book", 9.99, "/dl/1", 4.2
        );

        assertThrows(IllegalArgumentException.class,
                () -> ebook.setPrice(-0.01));
    }

    @Test
    void shouldApplyNormalDiscount() {
        DigitalProduct ebook = new DigitalProduct(
                1L, "E-book", 100.0, "/dl/1", 10.0
        );

        ebook.applyDiscount(0.20);

        assertEquals(80.0, ebook.getDiscountedPrice(), 0.001);
    }

    @Test
    void shouldReturnOriginalPriceWhenDiscountIsZero() {
        DigitalProduct ebook = new DigitalProduct(
                1L, "E-book", 100.0, "/dl/1", 10.0
        );

        ebook.applyDiscount(0.0);

        assertEquals(100.0, ebook.getDiscountedPrice(), 0.001);
    }

    @Test
    void shouldReturnZeroWhenDiscountIsOne() {
        DigitalProduct ebook = new DigitalProduct(
                1L, "E-book", 100.0, "/dl/1", 10.0
        );

        ebook.applyDiscount(1.0);

        assertEquals(0.0, ebook.getDiscountedPrice(), 0.001);
    }
}
