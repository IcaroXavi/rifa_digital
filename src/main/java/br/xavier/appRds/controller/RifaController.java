package br.xavier.appRds.controller;

import java.io.UnsupportedEncodingException;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import br.xavier.appRds.model.NumeroRifa;
import br.xavier.appRds.repository.NumeroRifaRepository;
import br.xavier.appRds.service.CookieService;
import jakarta.servlet.http.HttpServletRequest;

@Controller
public class RifaController {

    @Autowired
    private NumeroRifaRepository numeroRifaRepository;

    // Rota GET para exibir a página da rifa
    @GetMapping("/rifa")
    public String exibirRifa(Model model, HttpServletRequest request) {
        List<NumeroRifa> numerosSalvos = numeroRifaRepository.findAll();

        // Mapeia os números ocupados usando as iniciais do nome do usuário
        var numerosOcupados = numerosSalvos.stream()
            .collect(Collectors.toMap(
                NumeroRifa::getNumero,
                numeroRifa -> getIniciaisNome(numeroRifa.getNomeUsuario())
            ));

        List<Integer> numerosDisponiveis = IntStream.rangeClosed(1, 100).boxed().collect(Collectors.toList());

        String nomeUsuario = null;
        try {
            nomeUsuario = CookieService.getCookie(request, "usuarioNome");
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }
        
        model.addAttribute("usuarioLogado", nomeUsuario);
        model.addAttribute("numerosDisponiveis", numerosDisponiveis);
        model.addAttribute("numerosOcupados", numerosOcupados);

        return "/rifa";
    }

    // Rota POST para confirmar e salvar os números selecionados
    @PostMapping("/confirmar-numeros")
    public String confirmarNumeros(@RequestParam("numerosEscolhidos") String numerosEscolhidos, HttpServletRequest request) {
        String usuarioLogado = null;
        try {
            usuarioLogado = CookieService.getCookie(request, "usuarioNome");
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        }

        if (usuarioLogado == null || usuarioLogado.isEmpty()) {
            return "redirect:/login"; 
        }

        // Divide a string de números e salva cada um
        if (numerosEscolhidos != null && !numerosEscolhidos.isEmpty()) {
            List<String> listaNumeros = Arrays.asList(numerosEscolhidos.split(","));

            for (String numeroStr : listaNumeros) {
                try {
                    Integer numero = Integer.parseInt(numeroStr.trim());
                    if (!numeroRifaRepository.existsById(numero)) {
                        NumeroRifa novoNumero = new NumeroRifa();
                        novoNumero.setNumero(numero);
                        novoNumero.setNomeUsuario(usuarioLogado);
                        numeroRifaRepository.save(novoNumero);
                    }
                } catch (NumberFormatException e) {
                    // Lidar com o caso de a string não ser um número
                }
            }
        }
        return "redirect:/rifa";
    }

    /**
     * Extrai as iniciais do primeiro e último nome de uma string de nome completo.
     * @param nomeCompleto O nome completo do usuário.
     * @return Uma string contendo as iniciais, no formato "P.S.".
     */
    private String getIniciaisNome(String nomeCompleto) {
        if (nomeCompleto == null || nomeCompleto.trim().isEmpty()) {
            return "";
        }
        String[] partes = nomeCompleto.trim().split("\\s+");
        if (partes.length == 1) {
            return partes[0].substring(0, 1).toUpperCase();
        }
        String primeiroNome = partes[0];
        String ultimoSobrenome = partes[partes.length - 1];
        return primeiroNome.substring(0, 1).toUpperCase() + "." + ultimoSobrenome.substring(0, 1).toUpperCase() + ".";
    }
}