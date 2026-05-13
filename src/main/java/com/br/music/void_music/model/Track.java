package com.br.music.void_music.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Track {

    //Nome da música
    private String name;

    //Nome do artista
    private String artist;

    //URL da imagem da capa de albúm
    private String imageUrl;

    //URL da imagem do artista
    private String artistImageUrl;

    //URL da músicas ou página dela
    private String url;
}