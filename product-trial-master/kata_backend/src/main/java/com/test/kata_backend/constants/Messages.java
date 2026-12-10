package com.test.kata_backend.constants;

/**
 * Messages renvoyés par l'API. Remplace l'ancienne classe {@code config.Common}
 * (qui mélangeait messages, configuration et état mutable partagé).
 */
public final class Messages {

    private Messages() {
    }

    public static final String PRODUCT_CREATED = "Produit créé avec succès";
    public static final String PRODUCT_UPDATED = "Produit enregistré avec succès";
    public static final String PRODUCT_NOT_FOUND = "Produit non trouvé";

    public static final String USER_NOT_FOUND = "Utilisateur non trouvé";
    public static final String USER_CREATED = "Utilisateur créé avec succès";
    public static final String USERNAME_EXISTS = "Nom d'utilisateur déjà utilisé";
    public static final String EMAIL_EXISTS = "Adresse e-mail déjà utilisée";
    public static final String INVALID_CREDENTIALS = "Adresse e-mail ou mot de passe invalide";

    public static final String CART_ITEM_ADDED = "Produit ajouté au panier.";
    public static final String CART_ITEM_NOT_FOUND = "Ce produit n'est pas dans votre panier.";

    public static final String WISH_ITEM_ADDED = "Produit ajouté à la liste d'envies.";
    public static final String WISH_ITEM_ALREADY_EXISTS = "Ce produit est déjà dans votre liste d'envies.";
    public static final String WISH_ITEM_NOT_FOUND = "Ce produit n'est pas dans votre liste d'envies.";

    public static final String ACCESS_DENIED = "Accès refusé : action réservée à l'administrateur";
    public static final String UNEXPECTED_ERROR = "Une erreur interne est survenue";
}
