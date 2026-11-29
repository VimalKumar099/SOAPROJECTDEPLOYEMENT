
package com.bytevault.order.repository;

import com.bytevault.order.entity.ProductShare;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ProductShareRepository
        extends JpaRepository<ProductShare, Long> {

    List<ProductShare> findBySharedWithUserId(Long userId);

    List<ProductShare> findByOwnerUserId(Long userId);

    boolean existsByProductIdAndSharedWithUserId(
        Long productId, Long userId
    );

    void deleteByProductIdAndOwnerUserIdAndSharedWithUserId(
        Long productId, Long ownerId, Long sharedWithUserId
    );
}
