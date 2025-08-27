package br.xavier.appRds.service;

import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class CookieService {

  public static void setCookie(HttpServletResponse response, String key, String valor, int segundos) throws UnsupportedEncodingException {
      Cookie cookie = new Cookie(key, URLEncoder.encode(valor, "UTF-8"));
      cookie.setPath("/");
      cookie.setMaxAge(segundos);
      response.addCookie(cookie);
    } 
  public static String getCookie(HttpServletRequest request, String key) throws UnsupportedEncodingException {
      Cookie[] cookies = request.getCookies();
      if (cookies != null) {
          for (Cookie cookie : cookies) {
              if (key.equals(cookie.getName())) {
                  String valor = URLDecoder.decode(cookie.getValue(), "UTF-8");
                  return valor;
              }
          }
      }
      return null;
  }
}
  
