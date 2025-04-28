package com.seguridad.login.controller;


import org.springframework.http.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.*;

@Controller
public class LoginController {

    private final String SECRET_KEY = "0x4AAAAAABLh25eYADV204Kl8dC4TKWSxwE"; // de Cloudflare

    @GetMapping("/login")
    public String loginPage() {
        return "login"; // login.html en templates o static
    }

    @PostMapping("/login")
    public String login(
            @RequestParam String username,
            @RequestParam String password,
            @RequestParam("cf-turnstile-response") String captchaResponse,
            Model model
    ) {
        if (!verifyCaptcha(captchaResponse)) {
            model.addAttribute("error", "Captcha inválido.");
            return "login";
        }

        // Verificación simple de usuario y contraseña (solo ejemplo)
        if ("admin".equals(username) && "1234".equals(password)) {
            return "redirect:/bienvenido";
        } else {
            model.addAttribute("error", "Credenciales inválidas.");
            return "login";
        }
    }

    private boolean verifyCaptcha(String response) {
        String url = "https://challenges.cloudflare.com/turnstile/v0/siteverify";

        RestTemplate restTemplate = new RestTemplate();
        Map<String, String> body = new HashMap<>();
        body.put("secret", SECRET_KEY);
        body.put("response", response);

        ResponseEntity<Map> resp = restTemplate.postForEntity(url, body, Map.class);
        Map<String, Object> responseBody = resp.getBody();

        return responseBody != null && Boolean.TRUE.equals(responseBody.get("success"));
    }

    @GetMapping("/bienvenido")
    @ResponseBody
    public String bienvenido() {
        return "<h1>Bienvenido al sistema</h1>";
    }
}