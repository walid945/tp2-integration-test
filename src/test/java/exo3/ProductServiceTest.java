package exo3;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
        import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductApiClient productApiClient;

    private ProductService productService;

    @BeforeEach
    void setUp() {
        productService = new ProductService(productApiClient);
    }

    @Test
    void getProduct_succes_retourneProduit() {
        String productId = "P001";
        Product fakeProduct = new Product(productId, "Clavier", 49.99);
        when(productApiClient.getProduct(productId)).thenReturn(fakeProduct);

        Product result = productService.getProduct(productId);

        assertNotNull(result);
        assertEquals("Clavier", result.getName());
        assertEquals(49.99, result.getPrice());
        verify(productApiClient, times(1)).getProduct(productId);
    }

    @Test
    void getProduct_donneesIncompatibles_retourneNull() {
        String productId = "P002";
        when(productApiClient.getProduct(productId)).thenReturn(null);

        Product result = productService.getProduct(productId);

        assertNull(result);
        verify(productApiClient).getProduct(productId);
    }


    void getProduct_echecApi_leveException() {
        String productId = "P003";
        when(productApiClient.getProduct(productId))
                .thenThrow(new ApiException("Serveur indisponible"));

        ApiException ex = assertThrows(ApiException.class,
                () -> productService.getProduct(productId));

        assertEquals("Serveur indisponible", ex.getMessage());
        verify(productApiClient).getProduct(productId);
    }

    @Test
    void getProduct_idVide_leveIllegalArgument() {
        assertThrows(IllegalArgumentException.class,
                () -> productService.getProduct(""));

        verifyNoInteractions(productApiClient);
    }
}
