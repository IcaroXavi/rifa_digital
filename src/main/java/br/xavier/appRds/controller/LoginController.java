package br.xavier.appRds.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import br.xavier.appRds.model.Usuario;
import br.xavier.appRds.repository.UsuarioRepository;
import br.xavier.appRds.service.CookieService;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;

@Controller
public class LoginController {

  @Autowired
  private UsuarioRepository ur;

  @GetMapping("/login")
  public String login() {
    return "login";
  }

  @GetMapping("/")
  public String arealogada() {
    return "redirect:/login";
  }

    @GetMapping("/rifa")
    public String abrirRifa() {
        return "rifa"; 
    }

  @PostMapping("/logar")
  public String loginUsuario(Usuario usuario, Model model, HttpServletResponse response) {
    Usuario user = this.ur.autenticar(usuario.getEmail(), usuario.getSenha());
    if (user != null) {
      try {
        CookieService.setCookie(response, "usuarioID", String.valueOf(user.getId()), 60);
      } catch (java.io.UnsupportedEncodingException e) {
        model.addAttribute("error", "Erro ao criar cookie de autenticação.");
        return "login";
      }
      return "redirect:/rifa";
    }
    model.addAttribute("error", "Usuário ou senha inválidos");
    return "login";
  }

  @GetMapping("/cadastro")
  public String cadastro() {
    return "cadastro";
  }

  @RequestMapping(value = "/cadastro", method = RequestMethod.POST)
  public String cadastrar(@Valid Usuario usuario, BindingResult result) {
    if (result.hasErrors()) {
      return "cadastro";
    }

    ur.save(usuario);

    return "redirect:/login";
  }

}
