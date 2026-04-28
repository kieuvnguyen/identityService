package com.my_app.controller;

import com.my_app.dto.request.AuthenticationRequest;
import com.my_app.dto.request.IntrospectRequest;
import com.my_app.dto.request.LogoutRequest;
import com.my_app.dto.request.RefreshTokenRequest;
import com.my_app.dto.response.AuthenticationResponse;
import com.my_app.dto.response.IntrospectResponse;
import com.my_app.service.AuthenticationService;
import com.nimbusds.jose.JOSEException;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.text.ParseException;

@RestController
@RequestMapping("/identity/auth")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE,makeFinal = true)
@Slf4j
public class AuthenticationController {
    AuthenticationService authenticationService;


    @PostMapping("/outbound/authentication")
    public ResponseEntity<AuthenticationResponse> outboundAuthentication(@RequestParam("code") String code)
            throws JOSEException {


        return ResponseEntity.ok(authenticationService.outboundAuthentication(code));
    }

    @PostMapping("/token")
    ResponseEntity<AuthenticationResponse> authenticate(@RequestBody AuthenticationRequest request) throws JOSEException {
        var result = authenticationService.authenticate(request);
        return ResponseEntity.ok(result);
    }

    @PostMapping("/introspect")
    ResponseEntity<IntrospectResponse> authenticate(@RequestBody IntrospectRequest request) throws JOSEException, ParseException {
        var result = authenticationService.introspect(request);
        return ResponseEntity.ok(result);
    }

    @PostMapping("/logout")
    ResponseEntity<Void> logout(@RequestBody LogoutRequest request) throws JOSEException, ParseException {
        authenticationService.logout(request);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/refresh")
    ResponseEntity<AuthenticationResponse> refreshToken(@RequestBody RefreshTokenRequest request)
            throws JOSEException, ParseException {
        return ResponseEntity.ok(authenticationService.refreshToken(request));
    }
}
