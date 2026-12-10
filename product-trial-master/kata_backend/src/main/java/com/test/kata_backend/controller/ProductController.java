package com.test.kata_backend.controller;

import com.test.kata_backend.dto.request.ProductRequest;
import com.test.kata_backend.dto.response.ProductResponse;
import com.test.kata_backend.service.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/product")
@RequiredArgsConstructor
@SecurityRequirement(name = "bearerAuth")
@Tag(name = "2. Products", description = "Endpoints pour gérer les produits : création, récupération, mise à jour et suppression. Accessible uniquement aux utilisateurs authentifiés.")
public class ProductController {

    private final ProductService productService;

    @GetMapping("/products")
    @Operation(summary = "Lister tous les produits")
    public List<ProductResponse> getAll() {
        return productService.findAll();
    }

    @GetMapping("/product")
    @Operation(summary = "Récupérer un produit par son id")
    public ProductResponse getById(@RequestParam("id") Integer id) {
        return productService.findById(id);
    }

    @PostMapping("/create")
    @ResponseStatus(HttpStatus.CREATED)
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Créer un produit (admin)")
    public ProductResponse create(@Valid @RequestBody ProductRequest request) {
        return productService.create(request);
    }

    @PostMapping("/update")
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Mettre à jour un produit (admin) : l'id est dans le corps")
    public ProductResponse update(@Valid @RequestBody ProductRequest request) {
        if (request.id() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "L'id du produit est obligatoire");
        }
        return productService.update(request.id(), request);
    }

    @DeleteMapping("/delete")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @PreAuthorize("hasRole('ADMIN')")
    @Operation(summary = "Supprimer un produit (admin)")
    public void delete(@RequestParam("id") Integer id) {
        productService.delete(id);
    }
}
