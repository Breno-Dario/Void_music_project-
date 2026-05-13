package com.br.music.void_music.service;

import com.br.music.void_music.dto.TrackPage;
import com.br.music.void_music.model.Track;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.ArrayList;
import java.util.List;

//Serviço reponsável por buscar música na API
@Service
public class MusicService {

    /*
    Chave de API configura no applicatio.properties
     */
    @Value("${lastfm.api.key}")
    private String apiKey;

    /*
    Cliente HTTP usado para fazer requisições para a API
     */
    private final WebClient webClient = WebClient.builder()
            .baseUrl("https://ws.audioscrobbler.com/2.0/")
            .build();

    /*
    Responsável por converter JSON em objetos Java
     */
    private final ObjectMapper mapper = new ObjectMapper();


    /**
     * Busca músicas pelo nome/artista informado
     *
     * @param artist Nome digitado pelo usuário
     * @param page Página atual
     * @return Objeto TrackPage contendo músicas e paginação
     */
    public TrackPage searchTracks(String artist, int page) {

        //Lista onde será armazenados as músicas
        List<Track> tracks = new ArrayList<>();


        try {

            //Garante que a página nunca seja menor que 1
            if (page < 1) page = 1;

            final int finalPage = page;

            /*
            Faz requisições GET para a API do Last.fm
             */
            String json = webClient.get()
                    .uri(uriBuilder -> uriBuilder
                            .queryParam("method", "track.search")
                            .queryParam("track", artist)
                            .queryParam("api_key", apiKey)
                            .queryParam("format", "json")
                            .queryParam("limit", 50)
                            .queryParam("page", finalPage)
                            .build())
                    .retrieve()
                    .bodyToMono(String.class)
                    .block();

            // Caso a API não entrega nada, dando total 1 página
            if (json == null || json.isEmpty()) {
                return new TrackPage(tracks, page, 1);
            }

            //Coverter o JSON recebido em árvore JSON
            JsonNode root = mapper.readTree(json);

            //Navega nos resultados
            JsonNode results = root.path("results");

            //Lista múscias retornadas como resultado
            JsonNode trackList = results.path("trackmatches").path("track");

            //Verificar se realmente é uma lista
            if (!trackList.isArray()) {
                return new TrackPage(tracks, page, 1);
            }

            //Total de resultado encontrados
            int totalResults = results.path("opensearch:totalResults").asInt(0);

            //Quantidade de intes encontrados
            int itemsPerPage = results.path("opensearch:itemsPerPage").asInt(50);

            //Calcula total de página
            int totalPages = (int) Math.ceil((double) totalResults / itemsPerPage);

            /*
            Percorrer todas as músicas retornadas
             */
            for (JsonNode item : trackList) {

                //Criar um novo objeto track
                Track track = new Track();

                //Obtém o nome da música
                String trackName = item.path("name").asText();

                //Obtém a nome do artista
                String artistName = item.path("artist").asText();

                //Definir os dados da músicas
                track.setName(trackName);
                track.setArtist(artistName);

                //Usar a URL do Last.fm
                track.setUrl(item.path("url").asText());


                /**
                 * Busca imagem do álbum da música
                 */
                String imageUrl = fetchAlbumCover(artistName, trackName);

                // Define imagem da música
                track.setImageUrl(imageUrl);

                // Adiciona música na lista
                tracks.add(track);
            }

            //Retorna os resultados
            return new TrackPage(tracks, page, totalPages);

        } catch (Exception e) {

            //Erro personalizado
            throw new RuntimeException("Erro ao buscar músicas: " + e.getMessage(), e);
        }
    }

    /**
     * Busca capa do álbum da música
     *
     * @param artist Nome do artista
     * @param track Nome da música
     * @return URL da imagem do álbum
     */
    private String fetchAlbumCover(String artist, String track) {
        try {

            // Faz requisição para obter detalhes da música
            String json = webClient.get()
                    .uri(uriBuilder -> uriBuilder
                            .queryParam("method", "track.getinfo")
                            .queryParam("artist", artist)
                            .queryParam("track", track)
                            .queryParam("api_key", apiKey)
                            .queryParam("format", "json")
                            .build())
                    .retrieve()
                    .bodyToMono(String.class)
                    .block();

            //Se não retornar JSON
            if (json == null) {
                return fallbackImage();
            }

            // Converte JSON em objeto navegável
            JsonNode root = mapper.readTree(json);

            // Lista de imagens do álbum
            JsonNode album = root.path("track").path("album");

            // Lista de imagens do álbum
            JsonNode images = album.path("image");

            //Verificar se existem imagens
            if (images.isArray()) {

                String best = "";

                // Pecorrer unagens disponícveis
                for (JsonNode img : images) {

                    //Tamanho da imagem
                    String size = img.path("size").asText();

                    //URL da imagem
                    String url = img.path("#text").asText();

                    /*
                    Priorizar imagem extralarge
                     */
                    if ("extralarge".equals(size) && !url.isEmpty()) {
                        return url;
                    }

                    /*
                    Guarda imagem large como fallback
                     */
                    if ("large".equals(size)) {
                        best = url;
                    }
                }

                //Retorna melhor imagem encontrada
                if (!best.isEmpty()) return best;
            }

            //Ingnora erro e usa imagem padrão
        } catch (Exception ignored) {}
        return fallbackImage();
    }

    /*
    Retorna imagem padrão caso não exista capa

    @return URL da imagem padrão
     */
    private String fallbackImage() {
        return "https://via.placeholder.com/300x300.png?text=No+Image";
    }
}