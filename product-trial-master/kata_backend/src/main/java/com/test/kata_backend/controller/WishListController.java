package com.test.kata_backend.controller;

import com.test.kata_backend.dto.request.WishListItemRequest;
import com.test.kata_backend.dto.response.WishListItemResponse;
import com.test.kata_backend.service.WishListItemService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/wish")
@RequiredArgsConstructor
@SecurityRequirement(name = "bearerAuth")
@Tag(name = "4. Wish", description = "Endpoints pour gérer la liste d’envies (wishlist) de l’utilisateur. Accessible uniquement aux utilisateurs authentifiés via JWT.")
public class WishListController {

    private final WishListItemService wishListItemService;

    @PostMapping("/add")
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Ajouter un produit à la liste d'envies")
    public WishListItemResponse add(@Valid @RequestBody WishListItemRequest request) {
        return wishListItemService.add(request);
    }

    @DeleteMapping("/delete")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Retirer un produit de la liste d'envies")
    public void delete(@RequestParam("id") Integer id) {
        wishListItemService.delete(id);
    }

    @GetMapping("/wishlist")
    @Operation(summary = "Lister la liste d'envies d'un utilisateur")
    public List<WishListItemResponse> getByUser(@RequestParam("userId") Integer userId) {
        return wishListItemService.findByUser(userId);
    }
}
