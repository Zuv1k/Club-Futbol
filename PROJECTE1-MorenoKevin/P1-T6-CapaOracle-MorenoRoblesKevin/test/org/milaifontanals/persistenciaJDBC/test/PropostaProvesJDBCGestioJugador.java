/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package org.milaifontanals.persistenciaJDBC.test;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import org.milaifontanals.CapaModel_P1.*;
import org.milaifontanals.InterficiePersistencia_P1.ExceptionClubDB;
import org.milaifontanals.PersistenciaJDBC.GestorClubJDBC;

/**
 *
 * @author kevin
 */
public class PropostaProvesJDBCGestioJugador {

    /**
     * @param args the command line arguments
     */
    private static GestorClubJDBC gDB;
    
    public static void main(String[] args) throws ExceptionClubDB, ExceptionClub {
        Categoria c=Categoria.CADET;
        int temporada=2024;
        
        //conexio
        try {
            System.out.println("Intent de creació de la capa...");
            gDB = new GestorClubJDBC();
            System.out.println("Capa de persistència creada");
            System.out.println("Tot correcte");
        } catch (ExceptionClubDB ex) {
            ex.printStackTrace();
            System.out.println("Problema en crear capa de persistència:");
            System.out.println(ex.getMessage());
            System.out.println("Avortem programa");
            return;
        }
        //login amb un usuari amb un contrasenya encriptada a la bbdd
        System.out.println("");
        String user="kevin";
        String password="kevin";
        System.out.println("Login....");
        Usuari u=new Usuari(user,password);
        if(gDB.login(u)){
            System.out.println("Sessio iniciada amb "+u.getLogin());
        }else{
            System.out.println("Error de login");
        }
        System.out.println("");
        //cerca un jugador per IdLegal
        System.out.println("Cerquem el jugador 12345678Z....");
        Jugador j_cercat=gDB.cercaJugadorIDLegal("12345678Z");
        System.out.println(j_cercat);
        System.out.println("Fitxa personal del jugador "+j_cercat.getNom()+" "+j_cercat.getCognom());
        List <Equip> equips=gDB.llistatEquipsDelJugadorFiltreTemp(j_cercat,temporada);
        
        System.out.println("");
        gDB.desferCanvis();

        //llistat de jugadors de X categoria i X temporada
        System.out.println("Llistat de jugadors de la categoria "+c.name()+" a la temporada "+temporada+"....");
        List <Jugador> jugadors=gDB.llistatJugadorsCategoria(c, temporada);
        System.out.println("Jugadors de la categoria: " +c.name());
        for (Jugador jugador : jugadors) {
            System.out.println(jugador);
        }
        System.out.println("");
        
        //llistat de jugadors a partir de...
        LocalDate data= LocalDate.of(2013, 02, 04);
        System.out.println("Jugadors nascut despres de "+data+"....");
        List <Jugador> jugadors_data=gDB.llistatJugadorsData(data);
        
        for (Jugador jugador : jugadors_data) {
            System.out.println(jugador);
        }
        System.out.println("");
        
        //alta i cerca d'un jugador 

        Jugador j1= new Jugador("Kevin","Moreno","ES9121000418450200051323","47669507Y",'H',LocalDate.of(2000, 12, 17),LocalDate.of(2025, 12, 17),"Esparreguera,Barcelona 08292","C:/foto.png");
        System.out.println("Donem d'alta al "+j1+"....");
        gDB.insertarJugador(j1);
        System.out.println("Cerca del jugador donat d'alta....");
        System.out.println(gDB.cercaJugadorIDLegal(j1.getNif()));
        //modificacio del jugador
        System.out.println("");
        System.out.println("Modifquem el nom del jugador que s'ha donat d'alta.... ");
        Jugador j1_modificar=gDB.cercaJugadorIDLegal(j1.getNif());
        j1_modificar.setNom("Manel");
        gDB.updateJugador(j1_modificar);
        System.out.println(gDB.cercaJugadorIDLegal(j1_modificar.getNif()));
        System.out.println("");
        System.out.println("Eliminacio del jugador: "+j1_modificar.getNom()+" "+j1_modificar.getCognom()+"....");
        gDB.deleteJugador(j1_modificar);  
        if(gDB.cercaJugadorIDLegal(j1_modificar.getNif())==null){
            System.out.println("Jugador eliminat correctament.");
        }else{
            System.out.println(gDB.cercaJugadorIDLegal(j1_modificar.getNif()));
        }
        gDB.confirmarCanvis();
        List <Jugador> jugadorsNom=gDB.LlistatJugadorsAmbNom("Carlos");
        for (Jugador jugador : jugadorsNom) {
            System.out.println(jugador);
        }
        
        List <Jugador> jugadorsCognom=gDB.LlistatJugadorsAmbCognom("Lopez");
        for (Jugador jugador : jugadorsCognom) {
            System.out.println(jugador);
        }
        
        List <Jugador> jugadorsNomCognom=gDB.LlistatJugadorsAmbNomCognom("Lopez","Ana");
        for (Jugador jugador : jugadorsNomCognom) {
            System.out.println(jugador);
        }
        
        gDB.TancaCapa();
       
        
    }
}
