package com.aluracursos.foro_hub_api.controller;

import com.aluracursos.foro_hub_api.domain.usuario.DatosAutenticacion;
import com.aluracursos.foro_hub_api.domain.usuario.Usuario;
import com.aluracursos.foro_hub_api.infra.security.DatosTokenJWT;
import com.aluracursos.foro_hub_api.infra.security.TokenService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/login")
public class AutenticacionController {

    @Autowired
    TokenService tokenService;

    @Autowired
    AuthenticationManager manager;

    @PostMapping
    public ResponseEntity iniciarSesion(@RequestBody @Valid DatosAutenticacion datos){
        var authenticationToken = new UsernamePasswordAuthenticationToken(datos.login(), datos.contrasena());
         var autenticacion = manager.authenticate(authenticationToken);
         var tokenJWT = tokenService.generarToken((Usuario) autenticacion.getPrincipal());
         return ResponseEntity.ok(new DatosTokenJWT(tokenJWT));
    }
}
