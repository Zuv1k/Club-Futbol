/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package org.milaifontanals.InterficiePersistencia_P1;

import java.time.LocalDate;
import java.util.List;
import org.milaifontanals.CapaModel_P1.*;

/**
 *
 * @author kevin
 */
public interface IGestorDB {
    public void crearEquip(Equip eq) throws ExceptionClubDB;
    public void insertarJugador(Jugador j) throws ExceptionClubDB;
    public Jugador cercaJugadorIDLegal(String j)throws ExceptionClubDB;
    public List<Jugador> llistatJugadorsCategoria(Categoria c,int temporada)throws ExceptionClubDB;
    public List<Jugador> llistatJugadorsData(LocalDate data)throws ExceptionClubDB;
    public void updateJugador(Jugador j)throws ExceptionClubDB;
    public void deleteJugador(Jugador j)throws ExceptionClubDB;
    public List<Equip> llistatEquipsTemporadaCategoria(int temporada,Categoria c)throws ExceptionClubDB;
    public List<Jugador>llistatEquipsPosiblesJugador(Equip eq)throws ExceptionClubDB;
    public void deleteJugadorEquip(int j, int eq) throws ExceptionClubDB ;
    public void insertarJugadorEquip(int j, int eq) throws ExceptionClubDB ;
    public boolean existenciaEquip(Equip eq)throws ExceptionClubDB;
    public int existenciaJugador(Jugador eq)throws ExceptionClubDB;
    public int qtJugadorsEquip (Equip eq)throws ExceptionClubDB;
    public void deleteEquip(Equip eq)throws ExceptionClubDB;
    public boolean login(Usuari u)throws ExceptionClubDB;
    public int JugadorsCoinciNC(String nom, String cognom) throws ExceptionClubDB;
    public int JugadorsCoinciNom(String nom)throws ExceptionClubDB;
    public int JugadorsCoinciCognom(String cognom)throws ExceptionClubDB;
    public void afegirTemporada(int temporada)throws ExceptionClubDB;
    public void TancaCapa() throws ExceptionClubDB;
    public boolean temporadaExistent(int t)throws ExceptionClubDB;
    public int conseguirIDCategoria(Categoria c)throws ExceptionClubDB;
    public Categoria obtenirCategoriaperID(int id)throws ExceptionClubDB;
    public void confirmarCanvis() throws ExceptionClubDB;
    public void desferCanvis() throws ExceptionClubDB;
    public Jugador obtenirJugadorperID(int id)throws ExceptionClubDB;
    public Equip obtenirEquipPerID(int id)throws ExceptionClubDB;
    public void insertarUser(Usuari u) throws ExceptionClubDB;
    public List<Jugador> LlistatJugadorsUnEquip(Equip eq) throws ExceptionClubDB;
    public Equip cercaEquipNom(Equip eq) throws ExceptionClubDB;
    public String JugadorPertany(Jugador j,Equip eq) throws ExceptionClubDB;
    public Equip esTitular(Jugador j,int temp)throws ExceptionClubDB;
    public List<Equip> llistatEquipsDelJugador(Jugador j)throws ExceptionClubDB;
    public Equip cercaEquipID(int id) throws ExceptionClubDB;
    public List<Jugador> llistatJugadorsnomOcogn(String j,Equip eq)throws ExceptionClubDB;
    public List<Equip> llistatEquipsDelJugadorFiltreTemp(Jugador j, int temp) throws ExceptionClubDB;
    public List<Jugador> LlistatJugadorsAmbNom(String nom) throws ExceptionClubDB;
    public List<Jugador> LlistatJugadorsAmbCognom(String cognom) throws ExceptionClubDB ;
    public List<Jugador> LlistatJugadorsAmbNomCognom(String cognom,String nom) throws ExceptionClubDB ;
    public List<Integer> LlistatTemporades() throws ExceptionClubDB;
    public Jugador cercaJugadorNom(String nom) throws ExceptionClubDB;
    public Jugador cercaJugadorCognom(String cognom) throws ExceptionClubDB;
    public Jugador cercaJugadorNomCognom(String nom,String cognom) throws ExceptionClubDB;
    public List<Jugador> llistatJugadors() throws ExceptionClubDB;
    public void elimarMembresiaTotsEquips(Jugador j) throws ExceptionClubDB;
    public List<Equip> LlistatEquips() throws ExceptionClubDB;
    public boolean asossiacioEquiJugadorTitular(int j,int eq) throws ExceptionClubDB;
    public void TreureTitularitat(int j,int eq) throws ExceptionClubDB;
    public void insertarTitularitat(int j,int eq) throws ExceptionClubDB;
    public boolean mateixSexeoMixta(Jugador j) throws ExceptionClubDB;
    public int JugadorNumEquips(Jugador j) throws ExceptionClubDB;
    public boolean existeixUser() throws ExceptionClubDB;
}
