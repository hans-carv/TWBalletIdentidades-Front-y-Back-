package com.qv.ballet_api.service;

import com.qv.ballet_api.entity.Usuario;
import com.qv.ballet_api.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.oauth2.client.oidc.userinfo.OidcUserRequest;
import org.springframework.security.oauth2.client.oidc.userinfo.OidcUserService;
import org.springframework.security.oauth2.core.OAuth2AuthenticationException;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.stereotype.Service;

@Service
public class CustomOAuth2UserService extends OidcUserService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Override
    public OidcUser loadUser(OidcUserRequest userRequest) throws OAuth2AuthenticationException {
        OidcUser oidcUser = super.loadUser(userRequest);

        String email = oidcUser.getAttribute("email");
        String nombre = oidcUser.getAttribute("name");

        usuarioRepository.findByEmail(email).orElseGet(() -> {
            Usuario nuevo = new Usuario();
            nuevo.setEmail(email);
            nuevo.setNombre(nombre != null ? nombre : "Usuario Google");
            nuevo.setPassword("");
            nuevo.setRol(Usuario.Rol.ROLE_USER);
            nuevo.setActivo(true);
            return usuarioRepository.save(nuevo);
        });

        return oidcUser;
    }
}