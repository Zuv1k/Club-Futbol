/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package org.milaifontanals.persistenciaJDBC.test;

import java.time.LocalDate;
import java.util.List;
import org.milaifontanals.CapaModel_P1.*;
import org.milaifontanals.CapaModel_P1.Equip;
import org.milaifontanals.CapaModel_P1.Jugador;
import org.milaifontanals.InterficiePersistencia_P1.ExceptionClubDB;
import org.milaifontanals.PersistenciaJDBC.GestorClubJDBC;

/**
 *
 * @author kevin
 */
public class PropostaProvesJDBCGestioEquip {

    /**
     * @param args the command line arguments
     */private static GestorClubJDBC gDB;
    public static void main(String[] args) throws ExceptionClub, ExceptionClubDB {
        
        
        try {
            System.out.println("Intent de creació de la capa....");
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
        System.out.println("");
        Categoria c=Categoria.CADET;
        int temporada=2024;
        Categoria c2=Categoria.INFANTIL;
        System.out.println("Llistats d'equips amb la categoria "+c2+" temporada "+ temporada+"....");
        List <Equip> equips=gDB.llistatEquipsTemporadaCategoria(temporada, c2);
        for (Equip equip : equips) {
            System.out.println(equip);
        }
        System.out.println("");
        //Creem un nou equip
        Equip eq_test=new Equip(temporada,"Cadet Femeni B", c, 'D');
        System.out.println("Creem l'equip ...." +eq_test+" ");
        gDB.crearEquip(eq_test);
        gDB.confirmarCanvis();
        System.out.println("");
        //Cerca i equip, llistat de posibles jugadors de l'equip i afegim
        System.out.println("Cerquem l'equip creat ....");
        System.out.println(gDB.cercaEquipNom(eq_test));
        System.out.println("Jugadors posibles de l'equip creat.... ");
        List <Jugador> jugadors_posibles=gDB.llistatEquipsPosiblesJugador(eq_test);
        for(Jugador jug : jugadors_posibles){
            System.out.println(jug);
        }
        System.out.println("");
        System.out.println("Filtrem entre els jugadors posibles per Ana...");

        System.out.println("");
        System.out.println("Inserim jugadors....");
        Jugador j2=gDB.cercaJugadorIDLegal("87654321X");
        Jugador j3=gDB.cercaJugadorIDLegal("88990011E");
        //gDB.insertarJugadorEquip(j2,eq_test);
        //gDB.insertarJugadorEquip(j3,eq_test);
        gDB.confirmarCanvis();
        System.out.println(gDB.cercaEquipNom(eq_test));
        System.out.println("");
        System.out.println("Donem de baixa al jugador "+j2.getNif()+" a l'equip "+eq_test.getNom());
        //gDB.deleteJugadorEquip(j2, eq_test);
        gDB.confirmarCanvis();
        System.out.println(gDB.cercaEquipNom(eq_test));
        System.out.println("");
        System.out.println("Donem de baixa als jugadors restants i eliminem l'equip creat...");
        //gDB.deleteJugadorEquip(j3, eq_test);
        gDB.confirmarCanvis();
        gDB.deleteEquip(eq_test);
        gDB.confirmarCanvis();
        if(gDB.cercaEquipNom(eq_test)==null){
            System.out.println("Equip no trobat");
        }else{
            System.out.println(gDB.cercaEquipNom(eq_test));
        }
        
               
        
    }
    
}
