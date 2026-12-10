package com.test.kata_backend.document;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.elasticsearch.annotations.Document;

/**
 * Copie de l'utilisateur indexée dans Elasticsearch pour la recherche.
 * Le mot de passe n'y est volontairement pas stocké.
 */
@Document(indexName = "users")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UsersDocument {

    @Id
    private String id;
    private Integer idSql;
    private String username;
    private String firstname;
    private String email;
}
