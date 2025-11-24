package com.example.wikiver01.api;

import com.example.wikiver01.modelos.Comentario;
import com.example.wikiver01.modelos.Comunidad;
import com.example.wikiver01.modelos.Enemigo;
import com.example.wikiver01.modelos.ItemJuego;
import com.example.wikiver01.modelos.Juegos;
import com.example.wikiver01.modelos.Mision;
import com.example.wikiver01.modelos.Publicacion;
import com.example.wikiver01.modelos.Usuarios;
import com.example.wikiver01.modelos.Zonas;

import java.util.List;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Path;
import retrofit2.http.Query;

public interface WikiApiInterface {
    @GET("juegos")
    Call<List<Juegos>> obtenerJuegos();

    @GET("zonas")
    Call<List<Juegos>> obtenerZonas();

    @GET("juego/{idJuego}")
    Call<Juegos> obtenerJuegoPorId(@Path("idJuego") int idJuego);
    @GET("juego/{idJuego}/items")
    Call<List<ItemJuego>> obtenerItemsPorJuego(@Path("idJuego") int idJuego);

    @GET("juego/{idJuego}/enemigos")
    Call<List<Enemigo>> obtenerEnemigosPorJuego(@Path("idJuego") int idJuego);
    @GET("juego/{idJuego}/zonas")
    Call<List<Zonas>> obtenerZonasPorJuego(@Path("idJuego") int idJuego);

    @GET("juego/{idJuego}/misiones")
    Call<List<Mision>> obtenerMisionPorJuego(@Path("idJuego") int idJuego);

    @GET("/comunidad/{idJuego}")
    Call<Comunidad> obtenerComunidadPorId(@Path("idJuego") int idJuego);

    @GET("/comunidad/{idComunidad}/publicaciones")
    Call<List<Publicacion>> obtenerPublicacionDeComunidadPorId(@Path("idComunidad") int idComunidad);
    @GET("/comunidad/{idPublicacion}/publicacion")
    Call<Publicacion> obtenerPublicacionDeComunidad(@Path("idPublicacion") int idPublicacion);

    @GET("/comunidad/{idPublicacion}/comentario")
    Call<List<Comentario>> obtenerComentariosDePublicaciones(@Path("idPublicacion") int idPublicacion);

    @FormUrlEncoded
    @POST("/usuarios/login")
    Call<Usuarios> iniciarSesion(@Field("email") String email, @Field("password") String password);

    @FormUrlEncoded
    @POST("/publicacion")
    Call<Publicacion> publicar(@Field("idUsuario") int idUsuario, @Field("idComunidad") int idComunidad, @Field("tituloP") String tituloP, @Field("contenidoP") String contenidoP);

    @FormUrlEncoded
    @PUT("publicacion/{idPublicacion}")
    Call<Publicacion> actualizarPublicacion(
            @Path("idPublicacion") int idPublicacion,
            @Field("idUsuario") int idUsuario,
            @Field("contenidoP") String contenidoP
    );

}
