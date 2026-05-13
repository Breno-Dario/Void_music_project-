package com.br.music.void_music.controller;

import com.br.music.void_music.model.Track;
import com.br.music.void_music.service.MusicService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class MusicController {

    /**
     * Injeta automaticamente o MusicService
     * Esse service contém a lógica de busca músicas.
     *
     */
    @Autowired
    private MusicService musicService;

    /*
    Rota principal da aplicação.
    Quando acessar "/", retorna a página index.html
     */
    @GetMapping("/")
    public String index() {
        return "index";
    }

    /**
     * Rota de busca de músicas.
     *
     * @param artist Nome do artista digitado pelo usuário
     * @param page Número da página atual da busca
     * @param model Objeto usado para enviar dados para o HTML
     * @return Página result.html com os resultados da busca
     */
    @GetMapping("/search")
   public String search(
           @RequestParam String artist,
           @RequestParam(defaultValue = "1") int page,
           Model model) {

        //Chama service para buscar música do artista
        var result = musicService.searchTracks(artist, page);

        //Enviar dados para cada tracks, artist, page e totalpage
        model.addAttribute("tracks", result.getTracks());
        model.addAttribute("artist", artist);
        model.addAttribute("page", result.getPage());
        model.addAttribute("totalPages", result.getTotalPages());

        //Retorna a página result.html
        return "result";
    }

}