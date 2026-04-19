package exo3;


public class ProductService {

    private final ProductApiClient apiClient;

    public ProductService(ProductApiClient apiClient) {
        this.apiClient = apiClient;
    }

    public Product getProduct(String productId) {
        if (productId == null || productId.isBlank()) {
            throw new IllegalArgumentException("L'ID produit ne peut pas être vide");
        }
        // Peut lever ApiException si l'API échoue
        return apiClient.getProduct(productId);
    }
}
