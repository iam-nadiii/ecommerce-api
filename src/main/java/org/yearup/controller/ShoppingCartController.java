package org.yearup.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.yearup.model.ShoppingCart;
import org.yearup.model.ShoppingCartItem;
import org.yearup.model.User;
import org.yearup.service.ShoppingCartService;
import org.yearup.service.UserService;

import java.security.Principal;

@CrossOrigin
@RestController
@RequestMapping("/cart")
@PreAuthorize("isAuthenticated()")
public class ShoppingCartController {
    private final ShoppingCartService shoppingCartService;
    private final UserService userService;

    // constructor injection
    public ShoppingCartController(ShoppingCartService shoppingCartService, UserService userService) {
        this.shoppingCartService = shoppingCartService;
        this.userService = userService;
    }

    @GetMapping
    public ResponseEntity<ShoppingCart> getCart(Principal principal) {
        String userName = principal.getName();
        User user = userService.getByUserName(userName);
        int userId = user.getId();

        return ResponseEntity.ok(shoppingCartService.getByUserId(userId));
    }

    @PostMapping("/products/{productId}")
    public ResponseEntity<ShoppingCart> addProduct(@PathVariable int productId, Principal principal) {
        String userName = principal.getName();
        User user = userService.getByUserName(userName);
        int userId = user.getId();

        ShoppingCart cart = shoppingCartService.addProduct(userId, productId);
        return ResponseEntity.status(201).body(cart);
    }

    @PutMapping("/products/{productId}")
    public ResponseEntity<ShoppingCart> updateProduct(@PathVariable int productId,
                                                      @RequestBody ShoppingCartItem item,
                                                      Principal principal) {
        String userName = principal.getName();
        User user = userService.getByUserName(userName);
        int userId = user.getId();

        ShoppingCart cart = shoppingCartService.updateProduct(userId, productId, item.getQuantity());
        return ResponseEntity.ok(cart);
    }

    @DeleteMapping
    public ResponseEntity<ShoppingCart> clearCart(Principal principal) {
        String userName = principal.getName();
        User user = userService.getByUserName(userName);
        int userId = user.getId();

        ShoppingCart cart = shoppingCartService.clearCart(userId);
        return ResponseEntity.ok(cart);
    }
}
