package com.br.music.void_music.dto;

import com.br.music.void_music.model.Track;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

/*
DTO responsavel por representar uma página de resultados de músicas.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TrackPage {

   //Lista múscias encontradas
   private List<Track> tracks;

   //Página atual da música
   private int page;

   //Quantidade total de página disponíveis
   private int totalPages;

}
