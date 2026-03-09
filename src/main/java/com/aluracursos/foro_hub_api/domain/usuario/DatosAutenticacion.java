package com.aluracursos.foro_hub_api.domain.usuario;

public record DatosAutenticacion(String login, String contrasena) {
    public DatosAutenticacion(Usuario usuario){
        this(usuario.getLogin(), usuario.getContrasena());
    }
}
