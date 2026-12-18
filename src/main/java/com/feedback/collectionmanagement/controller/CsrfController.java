
package com.feedback.collectionmanagement.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class CsrfController {

    @GetMapping("/csrf")
    public ResponseEntity<CsrfResponse> getCsrfToken(CsrfToken csrfToken) {

        CsrfResponse response = new CsrfResponse(
            csrfToken.getHeaderName(),
            csrfToken.getParameterName(),
            csrfToken.getToken()
        );

        return ResponseEntity.ok(response);
    }

    public record CsrfResponse(
        String headerName,
        String parameterName,
        String token
    ) {}
}
