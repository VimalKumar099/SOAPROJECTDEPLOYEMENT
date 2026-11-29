
package com.bytevault.order.controller;

import com.bytevault.order.entity.ProductShare;
import com.bytevault.order.service.ProductShareService;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/shares")
public class ProductShareController {

    private final ProductShareService service;

    public ProductShareController(ProductShareService service) {
        this.service = service;
    }

    @PostMapping
    public ProductShare shareProduct(
            @RequestBody Map<String, Long> request) {

        return service.shareProduct(
            request.get("productId"),
            request.get("ownerId"),
            request.get("receiverId")
        );
    }

    @GetMapping("/user/{userId}")
    public List<ProductShare> getSharedProducts(
            @PathVariable Long userId) {
        return service.getSharedProducts(userId);
    }

    @DeleteMapping
    public void removeShare(
            @RequestParam Long productId,
            @RequestParam Long ownerId,
            @RequestParam Long receiverId) {

        service.removeShare(productId, ownerId, receiverId);
    }
}
