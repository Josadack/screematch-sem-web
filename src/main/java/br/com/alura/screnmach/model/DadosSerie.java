package br.com.alura.screnmach.model;

import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record DadosSerie(@JsonAlias("Title") String titulo,
                         @JsonAlias("totalSeasons") Integer totalTemporada,
                         @JsonAlias("imdbRating") String avaliacao) {
}

//O JSONALIAS() CONSEGUE FAZER REFERENCIA AO ATRIBUTO
/*
 * A diferença é que o JsonProperty pode ser utilizado tanto no processo de serialização quanto de desserialização.
 *
 * Isso significa que, se no fim do código escrevermo o trecho @JsonProperty("imdbVotes") String votos, ao gerar um
 * json com dados sequenciais será incluído o nome "imdb votes". Então, tenta ler imdb votes e escrever também.
 *
 * Já o JsonAlias é utilizado apenas para ler o json. Sendo assim, lerá o title, porém quando for escrever
 */
