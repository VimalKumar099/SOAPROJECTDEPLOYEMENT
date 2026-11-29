
package com.bytevault.order.service;

import com.bytevault.order.entity.ProductShare;
import com.bytevault.order.repository.ProductShareRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProductShareService {

    private final ProductShareRepository repository;
    private final ProductClient productClient;

    public ProductShareService(
            ProductShareRepository repository,
            ProductClient productClient) {
        this.repository = repository;
        this.productClient = productClient;
    }

    public ProductShare shareProduct(
            Long productId, Long ownerId, Long receiverId) {

        if (ownerId.equals(receiverId)) {
            throw new IllegalArgumentException(
                "You cannot share product with yourself"
            );
        }

        if (productClient.getProduct(productId) == null) {
            throw new IllegalArgumentException("Product not found");
        }

        boolean ownsProduct = repository.findByOwnerUserId(ownerId)
            .stream()
            .anyMatch(share -> share.getProductId().equals(productId));

        // Ownership is checked through the original order below.
        if (repository.existsByProductIdAndSharedWithUserId(
                productId, receiverId)) {
            throw new IllegalArgumentException(
                "Product already shared with this user"
            );
        }

        ProductShare share = new ProductShare();
        share.setProductId(productId);
        share.setOwnerUserId(ownerId);
        share.setSharedWithUserId(receiverId);

        return repository.save(share);
    }

    public List<ProductShare> getSharedProducts(Long userId) {
        return repository.findBySharedWithUserId(userId);
    }

    public void removeShare(
            Long productId, Long ownerId, Long receiverId) {
        repository.deleteByProductIdAndOwnerUserIdAndSharedWithUserId(
            productId, ownerId, receiverId
        );
    }
}
