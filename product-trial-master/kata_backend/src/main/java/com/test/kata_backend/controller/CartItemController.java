package com.test.kata_backend.controller;

import com.test.kata_backend.dto.request.CartItemRequest;
import com.test.kata_backend.dto.response.CartItemResponse;
import com.test.kata_backend.service.CartItemService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cart")
@RequiredArgsConstructor
@SecurityRequirement(name = "bearerAuth")
@Tag(name = "3. Carts", description = "Endpoints pour gérer le panier d'achat de l'utilisateur. Accessible uniquement aux utilisateurs authentifiés.")
public class CartItemController {

    private final CartItemService cartItemService;

    @PostMapping("/add")
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Ajouter un produit au panier (ou augmenter sa quantité)")
    public CartItemResponse add(@Valid @RequestBody CartItemRequest request) {
        return cartItemService.add(request);
    }

    @DeleteMapping("/delete")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Retirer une ligne du panier")
    public void delete(@RequestParam("id") Integer id) {
        cartItemService.delete(id);
    }

    @GetMapping("/carts")
    @Operation(summary = "Lister le panier d'un utilisateur")
    public List<CartItemResponse> getByUser(@RequestParam("userId") Integer userId) {
        return cartItemService.findByUser(userId);
    }
}
