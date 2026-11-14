import model.Nivel;
import model.Estilos;

import java.util.List;
//CLASSE SOB ALTERAÇÃO
public class Recomendador {
    public void recomendar(Nivel nivelUsuario, List<Estilos> estilos) {
        for (Estilos estilo : estilos) {
                System.out.println("Estilo compatível: "+ estilo.getNome());//elemento estilo=cada estilo especifico.
                estilo.consultarEstilo();
                System.out.println(estilo.consultarEstilo());
            }
        }
    }