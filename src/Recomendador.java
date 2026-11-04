import model.estiloArtistico;

import java.util.List;
//CLASSE SOB ALTERAÇÃO
public class Recomendador {
    public void recomendar(Nivel nivelUsuario, List<estiloArtistico> estilos) {
        for (estiloArtistico estilo : estilos) {
                System.out.println("Estilo compatível: "+ estilo.getNome());//elemento estilo=cada estilo artistico especifico.
                estilo.consultarEstilo();
                System.out.println(estilo.consultarEstilo());
            }
        }
    }