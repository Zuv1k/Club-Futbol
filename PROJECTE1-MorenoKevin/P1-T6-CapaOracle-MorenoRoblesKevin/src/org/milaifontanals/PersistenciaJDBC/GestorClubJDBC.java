/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.milaifontanals.PersistenciaJDBC;

import java.io.FileInputStream;
import java.io.IOException;
import java.security.MessageDigest;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Properties;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.milaifontanals.CapaModel_P1.*;
import org.milaifontanals.CapaModel_P1.Equip;
import org.milaifontanals.CapaModel_P1.ExceptionClub;
import org.milaifontanals.CapaModel_P1.Jugador;
import org.milaifontanals.CapaModel_P1.Usuari;
import org.milaifontanals.InterficiePersistencia_P1.*;

/**
 *
 * @author Usuari
 */
public class GestorClubJDBC implements IGestorDB{
       
    private Connection conn;
    
    private PreparedStatement psTemporadaExistent;
    private PreparedStatement psnewTemporada;
    private PreparedStatement psInsertJugador;
    private PreparedStatement psEquipExistent;
    private PreparedStatement psJugadorExistent;
    private PreparedStatement psIDCategoria;
    private PreparedStatement psCreaEquip;
    private PreparedStatement psJCoincidentNom;
    private PreparedStatement psJCoincidentCogNom;
    private PreparedStatement psJCoincident;
    private PreparedStatement psCercaJugadorIDLegal;
    private PreparedStatement psLlistatCategoria;
    private PreparedStatement psLlistatData;
    private PreparedStatement psUpdateJugador;
    private PreparedStatement psDeleteJugador;
    private PreparedStatement psLlistatEquipsTC;
    private PreparedStatement psCategoriaPerID;
    private PreparedStatement psLlistatJugadorsPosibles;
    private PreparedStatement psDeleteJugadorEquip;
    private PreparedStatement psActuMembreJugador;
    private PreparedStatement psObtenirJugadorPerID;
    private PreparedStatement psObtenirEquipPerID;
    private PreparedStatement psInsertarJugadorEquip;
    private PreparedStatement psCountEquip;
    private PreparedStatement psDeleteEquip;
    private PreparedStatement psLogin;
    private PreparedStatement psInsertUser;
    private PreparedStatement psLlistatJugadorsUnEquip;
    private PreparedStatement psCercaEquipNom;
    private PreparedStatement psCercaEquipID;
    private PreparedStatement psJugadorPertany;
    private PreparedStatement psesTitular;
    private PreparedStatement psLlistatEquipsDelJugador; 
    private PreparedStatement psLlistatJugadorsnomOcogn;
    private PreparedStatement psllistatEquipsDelJugadorFiltreTemp;
    private PreparedStatement psModificarTitularitat;
    private PreparedStatement psCercaJugadorNom;
    private PreparedStatement psLlistatJugadorsAmbNom;
    private PreparedStatement psLlistatJugadorsAmbCognom;
    private PreparedStatement psLlistatJugadorsAmbNomCognom;
    private PreparedStatement psLlistatTemporades;
    private PreparedStatement psCercaJugadorCognom;
    private PreparedStatement psCercaJugadorNomCognom;
    private PreparedStatement psLlistatJugadors;
    private PreparedStatement psLlistatEquips;       
    private PreparedStatement psasossiacioEquiJugador;
    private PreparedStatement psTreureTitularitat;
    private PreparedStatement psInsertarTitularitat;
    private PreparedStatement psmateixSexeoMixta;
    private PreparedStatement psJugadorNumEquips;
    private PreparedStatement psUserExistent;
            
    public GestorClubJDBC()throws ExceptionClubDB {
        String nomFitxer = "clubJDBC.xml";
        try {
            Properties props = new Properties();
            props.loadFromXML(new FileInputStream(nomFitxer));
            String[] claus = {"url", "user", "password"};
            String[] valors = new String[3];
            for (int i = 0; i < claus.length; i++) {
                valors[i] = props.getProperty(claus[i]);
                if (valors[i] == null || valors[i].isEmpty()) {
                    throw new ExceptionClubDB("L'arxiu " + nomFitxer + " no troba la clau " + claus[i]);
                }
            }
            conn = DriverManager.getConnection(valors[0], valors[1], valors[2]);
            conn.setAutoCommit(false);
        } catch (IOException ex) {
            throw new ExceptionClubDB("Problemes en recuperar l'arxiu de configuració " + nomFitxer, ex);
        } catch (SQLException ex) {
            throw new ExceptionClubDB("No es pot establir la connexió.", ex);
        }
    }

    @Override
    public void crearEquip(Equip eq) throws ExceptionClubDB {
        
        if(!temporadaExistent(eq.getTemporada())){
            afegirTemporada(eq.getTemporada());
        }
        if(existenciaEquip(eq)){
            throw new ExceptionClubDB("Aquest equip ja existeix. ");
        }
        int idCat=conseguirIDCategoria(eq.getCategoria());
        if (psCreaEquip == null) {
            try {
                psCreaEquip = conn.prepareStatement("insert into equip (categoria,nom,tipus,temporada)values(?,?,?,?)");
            } catch (SQLException ex) {
                throw new ExceptionClubDB("Error en preparar sentència psIDCategoria", ex);
            }
        }
        try {
            psCreaEquip.setInt(1, idCat);
            psCreaEquip.setString(2, eq.getNom());
            psCreaEquip.setString(3,String.valueOf(eq.getTipus()));
            psCreaEquip.setInt(4, eq.getTemporada());
            psCreaEquip.executeUpdate();
        } catch (SQLException ex) {
            throw new ExceptionClubDB("Error en intentar inserir l' equip " + eq.getNom(), ex);
        }       
    }
    @Override
    public void insertarUser(Usuari u) throws ExceptionClubDB {
        if (psInsertUser == null) {
            try {
                psInsertUser = conn.prepareStatement("insert into usuari (login,nom,password)values(?,?,?)");
            } catch (SQLException ex) {
                throw new ExceptionClubDB("Error en preparar sentència psInsertUser", ex);
            }
        }
        try {
            psInsertUser.setString(1,u.getLogin() );
            psInsertUser.setString(2, u.getNom());
            psInsertUser.setString(3,u.getPassword());
            psInsertUser.executeUpdate();
        } catch (SQLException ex) {
            throw new ExceptionClubDB("Error en intentar inserir l' usuari " + u.getNom(), ex);
        }   
    }
    @Override
    public boolean existeixUser() throws ExceptionClubDB{
        if (psUserExistent == null) {
            try {
                psUserExistent = conn.prepareStatement("SELECT count(*) as num FROM usuari");
            } catch (SQLException ex) {
                throw new ExceptionClubDB("Error en preparar sentència psUserExistent", ex);
            }
        }
        try {
            try (ResultSet rs = psUserExistent.executeQuery()) {
                if(rs.next()){
                    int count=rs.getInt("num");
                    return count>0;
                }
            }
        } catch (SQLException ex) {
            throw new ExceptionClubDB("Aquest usuari no existeix.", ex);
        }
        return false;
    }
    @Override
    public void insertarJugador(Jugador j) throws ExceptionClubDB {
        if (psInsertJugador == null) {
            try {
                psInsertJugador = conn.prepareStatement("insert into jugador (nom,cognom,sexe,data_naix,idLegal,IBAN,any_fi_revisio_medica,adresa,foto)values(?,?,?,?,?,?,?,?,?)");
            } catch (SQLException ex) {
                throw new ExceptionClubDB("Error en preparar sentència psInsertJugador", ex);
            }
        }
        try {
            psInsertJugador.setString(1,j.getNom() );
            psInsertJugador.setString(2, j.getCognom());
            psInsertJugador.setString(3,String.valueOf(j.getSexe()));
            psInsertJugador.setDate(4, java.sql.Date.valueOf(j.getDataNaix()));
            psInsertJugador.setString(5, j.getNif());
            psInsertJugador.setString(6, j.getIban());
            psInsertJugador.setDate(7, java.sql.Date.valueOf(j.getRivisioMedica()));
            psInsertJugador.setString(8, j.getAdreca());
            psInsertJugador.setString(9, j.getFoto());
            psInsertJugador.executeUpdate();
        } catch (SQLException ex) {
            throw new ExceptionClubDB("Error en intentar inserir el jugador " + j.getNom(), ex);
        }   
    }

    @Override
    public Jugador cercaJugadorIDLegal(String j) throws ExceptionClubDB {
            if (psCercaJugadorIDLegal == null) {
                try {
                    psCercaJugadorIDLegal = conn.prepareStatement(
                        "SELECT id, nom, cognom, sexe, data_naix, idLegal, IBAN, any_fi_revisio_medica, adresa, foto " +
                        " FROM jugador WHERE idLegal = ?"
                    );
                } catch (SQLException ex) {
                    throw new ExceptionClubDB("Error en preparar sentència psCercaJcnom", ex);
                }
            }
            try {
                psCercaJugadorIDLegal.setString(1, j);
                try (ResultSet rs = psCercaJugadorIDLegal.executeQuery()) {
                    if (rs.next()) {
                       
                        try{
                          Jugador jug=crearJugadorResultSet(rs);
                          return jug;
                        }catch(ExceptionClub ex){
                            throw new ExceptionClubDB(ex.getMessage(), ex);
                        }     
                    }
                }catch(SQLException ex){
                    throw new ExceptionClubDB("No s'ha trobat cap jugador amb aquest nom.");
                }
            } catch (SQLException ex) {
                throw new ExceptionClubDB("Error en la consulta de jugador per nom", ex);
            }
            return null;
    }
    
    @Override
    public Jugador cercaJugadorNom(String nom) throws ExceptionClubDB {
            if (psCercaJugadorNom == null) {
                try {
                    psCercaJugadorNom = conn.prepareStatement(
                        "SELECT id, nom, cognom, sexe, data_naix, idLegal, IBAN, any_fi_revisio_medica, adresa, foto " +
                        " FROM jugador WHERE UPPER(nom) = UPPER(?)"
                    );
                } catch (SQLException ex) {
                    throw new ExceptionClubDB("Error en preparar sentència cercaJugadorNom", ex);
                }
            }
            try {
                psCercaJugadorNom.setString(1, nom);
                try (ResultSet rs = psCercaJugadorNom.executeQuery()) {
                    if (rs.next()) {
                       
                        try{
                          Jugador jug=crearJugadorResultSet(rs);
                          return jug;
                        }catch(ExceptionClub ex){
                            throw new ExceptionClubDB(ex.getMessage(), ex);
                        }     
                    }
                }catch(SQLException ex){
                    throw new ExceptionClubDB("No s'ha trobat cap jugador amb aquest nom.");
                }
            } catch (SQLException ex) {
                throw new ExceptionClubDB("Error en la consulta de jugador per nom", ex);
            }
            return null;
    }
    @Override
    public Jugador cercaJugadorCognom(String cognom) throws ExceptionClubDB {
            if (psCercaJugadorCognom == null) {
                try {
                    psCercaJugadorCognom = conn.prepareStatement(
                        "SELECT id, nom, cognom, sexe, data_naix, idLegal, IBAN, any_fi_revisio_medica, adresa, foto " +
                        " FROM jugador WHERE UPPER(cognom) = UPPER(?)"
                    );
                } catch (SQLException ex) {
                    throw new ExceptionClubDB("Error en preparar sentència psCercaJugadorCognom", ex);
                }
            }
            try {
                psCercaJugadorCognom.setString(1, cognom);
                try (ResultSet rs = psCercaJugadorCognom.executeQuery()) {
                    if (rs.next()) {
                       
                        try{
                          Jugador jug=crearJugadorResultSet(rs);
                          return jug;
                        }catch(ExceptionClub ex){
                            throw new ExceptionClubDB(ex.getMessage(), ex);
                        }     
                    }
                }catch(SQLException ex){
                    throw new ExceptionClubDB("No s'ha trobat cap jugador amb aquest nom.");
                }
            } catch (SQLException ex) {
                throw new ExceptionClubDB("Error en la consulta de jugador per nom", ex);
            }
            return null;
    }
    @Override
    public Jugador cercaJugadorNomCognom(String nom,String cognom) throws ExceptionClubDB {
            if (psCercaJugadorNomCognom == null) {
                try {
                    psCercaJugadorNomCognom = conn.prepareStatement(
                        "SELECT id, nom, cognom, sexe, data_naix, idLegal, IBAN, any_fi_revisio_medica, adresa, foto " +
                        " FROM jugador WHERE UPPER(nom)=UPPER(?) and UPPER(cognom) = UPPER(?)"
                    );
                } catch (SQLException ex) {
                    throw new ExceptionClubDB("Error en preparar sentència cercaJugadorNomCognom", ex);
                }
            }
            try {
                psCercaJugadorNomCognom.setString(1, nom);
                psCercaJugadorNomCognom.setString(2, cognom);
                
                try (ResultSet rs = psCercaJugadorNomCognom.executeQuery()) {
                    if (rs.next()) {
                       
                        try{
                          Jugador jug=crearJugadorResultSet(rs);
                          return jug;
                        }catch(ExceptionClub ex){
                            throw new ExceptionClubDB(ex.getMessage(), ex);
                        }     
                    }
                }catch(SQLException ex){
                    throw new ExceptionClubDB("No s'ha trobat cap jugador amb aquest nom.");
                }
            } catch (SQLException ex) {
                throw new ExceptionClubDB("Error en la consulta de jugador per nom", ex);
            }
            return null;
    }

    @Override
    public List<Jugador> llistatJugadorsCategoria(Categoria c,int temporada) throws ExceptionClubDB {
        List<Jugador> jugadors = new ArrayList<>();
        if (psLlistatCategoria == null) {
            try {
                psLlistatCategoria = conn.prepareStatement("SELECT j.id, j.nom, j.cognom, j.sexe, j.data_naix, j.idLegal, j.IBAN, j.any_fi_revisio_medica, j.adresa, j.foto " +
                                                            " FROM jugador j" +
                                                            " JOIN membre m ON j.id = m.jugador" +
                                                            " JOIN equip e ON m.equip = e.id" +
                                                            " JOIN categoria c ON e.categoria = c.id" +
                                                            " WHERE c.nom = ? " +
                                                            "  AND e.temporada = ? " +
                                                            "" +
                                                            " UNION" +
                                                            "" +
                                                            " SELECT j.id, j.nom, j.cognom, j.sexe, j.data_naix, j.idLegal, j.IBAN, j.any_fi_revisio_medica, j.adresa, j.foto\n" +
                                                            " FROM jugador j" +
                                                            " WHERE j.data_naix IS NOT NULL\n" +
                                                            " AND EXISTS (" +
                                                            "      SELECT 1" +
                                                            "      FROM categoria c" +
                                                            "      WHERE c.nom = ? " +
                                                            "        AND EXTRACT(YEAR FROM SYSDATE) - EXTRACT(YEAR FROM j.data_naix) BETWEEN c.edat_min AND c.edat_max" +
                                                            "  )");
            } catch (SQLException ex) {
                throw new ExceptionClubDB("Error en preparar sentència psLlistatCategoria", ex);
            }
        }
         try {
            psLlistatCategoria.setString(1, c.name());
            psLlistatCategoria.setInt(2, temporada);
            psLlistatCategoria.setString(3, c.name());
            try (ResultSet rs = psLlistatCategoria.executeQuery()) {
                while (rs.next()) {
                    try{
                    Jugador jugador = crearJugadorResultSet(rs);
                    if(jugador.getCategoriaJugador().equals(c)){
                        jugadors.add(jugador);
                    }
                    }catch(ExceptionClub ex){
                        throw new ExceptionClubDB(ex.getMessage(), ex);
                    }
                }
            }
        } catch (SQLException e) {
            throw new ExceptionClubDB("Error al obtener los jugadores de la categoría: " + e.getMessage(), e);
        }
        return jugadors;
    }
    
    @Override
    public List<Jugador> llistatJugadorsData(LocalDate data) throws ExceptionClubDB {
        List<Jugador> jugadors = new ArrayList<>();
        if (psLlistatData == null) {
            try {
                psLlistatData = conn.prepareStatement("SELECT id, nom, cognom, sexe, data_naix, idLegal, IBAN, any_fi_revisio_medica, adresa, foto " 
                                                            +" FROM jugador WHERE data_naix>?");
                                                             
            } catch (SQLException ex) {
                throw new ExceptionClubDB("Error en preparar sentència psLlistatData", ex);
            }
        }
    try {
            psLlistatData.setDate(1, java.sql.Date.valueOf(data));
            try (ResultSet rs = psLlistatData.executeQuery()) {
                while (rs.next()) {
                    try{
                    Jugador jugador =crearJugadorResultSet(rs);
                    jugadors.add(jugador);
                    }catch(ExceptionClub ex){
                        throw new ExceptionClubDB(ex.getMessage(), ex);
                    }
                }
            }
        } catch (SQLException ex) {
            throw new ExceptionClubDB("Error al obtenir els jugadors amb la data superior: "+data,  ex);
        }
        return jugadors;
    }
    
    @Override
    public List<Jugador> llistatJugadors() throws ExceptionClubDB {
        List<Jugador> jugadors = new ArrayList<>();
        if (psLlistatJugadors == null) {
            try {
                psLlistatJugadors = conn.prepareStatement("SELECT id, nom, cognom, sexe, data_naix, idLegal, IBAN, any_fi_revisio_medica, adresa, foto " 
                                                            +" FROM jugador");
                                                             
            } catch (SQLException ex) {
                throw new ExceptionClubDB("Error en preparar sentència psLlistatJugadors", ex);
            }
        }
    try {
            try (ResultSet rs = psLlistatJugadors.executeQuery()) {
                while (rs.next()) {
                    try{
                    Jugador jugador =crearJugadorResultSet(rs);
                    jugadors.add(jugador);
                    }catch(ExceptionClub ex){
                        throw new ExceptionClubDB(ex.getMessage()+" "+rs.getString("idLegal"));
                    }
                }
            }
        } catch (SQLException ex) {
            throw new ExceptionClubDB("Error al obtenir els jugadors: "+  ex);
        }
        return jugadors;
    }
    @Override
    public boolean mateixSexeoMixta(Jugador j) throws ExceptionClubDB {
        if (psmateixSexeoMixta == null) {
            try {
                psmateixSexeoMixta = conn.prepareStatement("select e.tipus as sexe from membre m join equip e on m.equip=e.id where jugador=?");                   
            } catch (SQLException ex) {
                throw new ExceptionClubDB("Error en preparar sentència psmateixSexeoMixta", ex);
            } 
        } 
        try {
            psmateixSexeoMixta.setInt(1,j.getId());
            try (ResultSet rs = psmateixSexeoMixta.executeQuery()) {
                while (rs.next()) {
                    if(rs.getString("sexe").charAt(0)!='M'){
                        return false;
                    }
                }
                return true;
            }
        } catch (SQLException ex) {
            throw new ExceptionClubDB("Error el tipus del equip del jugador: ",  ex);
        }     
    }
    
    @Override
    public void updateJugador(Jugador j) throws ExceptionClubDB {
        if (psUpdateJugador == null) {
            try {
                psUpdateJugador = conn.prepareStatement("UPDATE jugador SET nom = ?, cognom = ?, sexe = ?, data_naix = ?, IBAN = ?, " +
                "any_fi_revisio_medica = ?, adresa = ?, foto = ?,idLegal = ? WHERE id = ?");                   
            } catch (SQLException ex) {
                throw new ExceptionClubDB("Error en preparar sentència psUpdateJugador", ex);
            } 
        }
        try {
            psUpdateJugador.setString(1, j.getNom());
            psUpdateJugador.setString(2, j.getCognom());
            psUpdateJugador.setString(3, String.valueOf(j.getSexe()));
            psUpdateJugador.setDate(4, java.sql.Date.valueOf(j.getDataNaix()));
            psUpdateJugador.setString(5, j.getIban());
            psUpdateJugador.setDate(6, java.sql.Date.valueOf(j.getRivisioMedica()));
            psUpdateJugador.setString(7, j.getAdreca());
            psUpdateJugador.setString(8, j.getFoto());
            psUpdateJugador.setString(9, j.getNif());
            psUpdateJugador.setInt(10, j.getId());
            int rowsAffected = psUpdateJugador.executeUpdate();
            if (rowsAffected == 0) {
                throw new ExceptionClubDB("No s'ha trobat cap jugador amb aquest ID ");
            }  
        } catch (SQLException ex) {
            throw new ExceptionClubDB("Error al actualitzar les dades del jugador.", ex);
        }
    }

    @Override
    public void deleteJugador(Jugador j) throws ExceptionClubDB {
        if (psDeleteJugador == null) {
            try {
                psDeleteJugador = conn.prepareStatement("DELETE FROM jugador WHERE id = ?");                   
            } catch (SQLException ex) {
                throw new ExceptionClubDB("Error en preparar sentència psDeleteJugador", ex);
            } 
        }
        try {
        psDeleteJugador.setInt(1, j.getId());
        int rowsAffected = psDeleteJugador.executeUpdate();
            if (rowsAffected == 0) {
                throw new ExceptionClubDB("No s'ha trobat cap jugador amb aquest " + j.getNif()+" idLegal");
            }
        } catch (SQLException ex) {
            throw new ExceptionClubDB("Error al eliminar el jugador de la base de dades.", ex);
        }
    }

    @Override
    public List<Equip> llistatEquipsTemporadaCategoria(int temporada,Categoria c) throws ExceptionClubDB {
        List<Equip> equips = new ArrayList<>();
        
        if (psLlistatEquipsTC == null) {
            try {
                psLlistatEquipsTC = conn.prepareStatement("SELECT id, categoria, nom, tipus, temporada FROM equip WHERE categoria= ? and temporada = ? ");
            } catch (SQLException ex) {
                throw new ExceptionClubDB("Error en preparar sentència psLlistatEquipsTC", ex);
            }
        }
         try {
            psLlistatEquipsTC.setInt(1, conseguirIDCategoria(c));
            psLlistatEquipsTC.setInt(2, temporada);
            try (ResultSet rs = psLlistatEquipsTC.executeQuery()) {
                while (rs.next()) {
                        Equip equip = new Equip(rs.getInt("id"), 
                                rs.getInt("temporada"), rs.getString("nom"), 
                                obtenirCategoriaperID(rs.getInt("categoria")), 
                                rs.getString("tipus").charAt(0));
                        equips.add(equip); 
                }
            }        
        } catch (SQLException e) {
            throw new ExceptionClubDB("Error al obtener los jugadores de la categoría: " + e.getMessage(), e);
        }
        return equips;
    }

    @Override
    public List<Jugador> llistatEquipsPosiblesJugador(Equip eq) throws ExceptionClubDB {
        List<Jugador> jugadors = new ArrayList<>();
        if (psLlistatJugadorsPosibles == null) {
            try {
                psLlistatJugadorsPosibles = conn.prepareStatement("SELECT id, nom, cognom,sexe, data_naix, idLegal, IBAN, any_fi_revisio_medica, adresa, foto" 
                                                            +" FROM jugador");
            } catch (SQLException ex) {
                throw new ExceptionClubDB("Error en preparar sentència psLlistatJugadorsPosibles", ex);
            }
        }
        try {
            try (ResultSet rs = psLlistatJugadorsPosibles.executeQuery()) {
                
                while (rs.next()) {
                    try{
                        Jugador jugador = crearJugadorResultSet(rs);
                        if(eq.getTemporada()!=LocalDate.now().getYear()){
                            jugador.setCategoriaJugador(Categoria.recalcularCategoria(jugador.getDataNaix(), eq.getTemporada()));
                        }
                        if(eq.validarJugador(jugador)&& JugadorPertany(jugador,eq)==null){
                            jugadors.add(jugador);
                        }
                    }catch(ExceptionClub ex){
                        throw new ExceptionClubDB(ex.getMessage(), ex);
                    }
                }
            }
        } catch (SQLException e) {
            throw new ExceptionClubDB("Error al obtener los jugadores de la categoría: " + e.getMessage(), e);
        }
        return jugadors;
    }

    @Override
    public void deleteJugadorEquip(int j, int eq) throws ExceptionClubDB {
        if (psDeleteJugadorEquip == null) {
            try {
                psDeleteJugadorEquip = conn.prepareStatement("DELETE FROM membre WHERE equip = ? and jugador = ?");
            } catch (SQLException ex) {
                throw new ExceptionClubDB("Error en preparar sentència psDeleteJugadorEquip", ex);
            }
        }
        try {
            psDeleteJugadorEquip.setInt(1, eq);
            psDeleteJugadorEquip.setInt(2, j);
            psDeleteJugadorEquip.executeUpdate();
        } catch (SQLException ex) {
            throw new ExceptionClubDB("Error al eliminar el jugador del equip.", ex);
        }
    }
        
    @Override
    public void insertarJugadorEquip(int j, int eq) throws ExceptionClubDB {
        if (psInsertarJugadorEquip == null) {
            try {
                psInsertarJugadorEquip = conn.prepareStatement("INSERT INTO membre (jugador,titular,equip) values(?,'NO',?)");
            } catch (SQLException ex) {
                throw new ExceptionClubDB("Error en preparar sentència psInsertarJugadorEquip", ex);
            }
        }
        try {
            psInsertarJugadorEquip.setInt(1, j);
            psInsertarJugadorEquip.setInt(2, eq);
            psInsertarJugadorEquip.executeUpdate();
        } catch (SQLException ex) {
            throw new ExceptionClubDB("Error al inserir el jugador al equip.", ex);
        }
    }
    @Override
    public int JugadorNumEquips(Jugador j) throws ExceptionClubDB {
        if (psJugadorNumEquips == null) {
            try {
                psJugadorNumEquips = conn.prepareStatement("select count(*) as num from membre where jugador=?");
            } catch (SQLException ex) {
                throw new ExceptionClubDB("Error en preparar sentència psEquipExistent", ex);
            }
        }
         try {
            psJugadorNumEquips.setInt(1, j.getId());
            ResultSet rs = psJugadorNumEquips.executeQuery();
            if (rs.next()) {
                int count = rs.getInt("num"); 
                return count; 
            } else {
                return 0; 
            }
        } catch (SQLException ex) {
            throw new ExceptionClubDB(" Error de consulta d' equip existent ", ex);
        } 
    }

    @Override
    public boolean existenciaEquip(Equip eq) throws ExceptionClubDB {
        if (psEquipExistent == null) {
            try {
                psEquipExistent = conn.prepareStatement("SELECT count(*) as num from Equip where UPPER(nom)=UPPER(?) and temporada=?");
            } catch (SQLException ex) {
                throw new ExceptionClubDB("Error en preparar sentència psEquipExistent", ex);
            }
        }
         try {
            psEquipExistent.setString(1, eq.getNom());
            psEquipExistent.setInt(2, eq.getTemporada());
            ResultSet rs = psEquipExistent.executeQuery();
            if (rs.next()) {
                int count = rs.getInt("num"); 
                return count > 0; 
            } else {
                return false; 
            }
        } catch (SQLException ex) {
            throw new ExceptionClubDB(" Error de consulta d' equip existent ", ex);
        } 
    }

    @Override
    public int existenciaJugador(Jugador eq) throws ExceptionClubDB {
        if (psJugadorExistent == null) {
            try {
                psJugadorExistent = conn.prepareStatement("SELECT count(*) as num from jugador where idLegal=?");
            } catch (SQLException ex) {
                throw new ExceptionClubDB("Error en preparar sentència psJugadorExistent", ex);
            }
        }
        try {
            psJugadorExistent.setString(1, eq.getNif());
            ResultSet rs = psJugadorExistent.executeQuery();
            if (rs.next()) {
                int count = rs.getInt("num"); 
                return count; 
            } else {
                return 0; 
            }
        } catch (SQLException ex) {
            throw new ExceptionClubDB(" Error de consulta de jugador existent ", ex);
        } 
    }

    @Override
    public int qtJugadorsEquip(Equip eq) throws ExceptionClubDB {
        if (psCountEquip == null) {
            try {
                psCountEquip = conn.prepareStatement("SELECT count(*) as num from membre where equip = ?");
            } catch (SQLException ex) {
                throw new ExceptionClubDB("Error en preparar sentència psCountEquip", ex);
            }
        }
        try {
            psCountEquip.setInt(1, eq.getId());
            ResultSet rs = psCountEquip.executeQuery();
            if (rs.next()) {
                int count = rs.getInt("num"); 
                return count; 
            }
        } catch (SQLException ex) {
            throw new ExceptionClubDB(" Error de consulta de jugador existent ", ex);
        } 
        return 0;
    }

    @Override 
    public void deleteEquip(Equip eq) throws ExceptionClubDB {
        if (psDeleteEquip == null) {
            try {
                psDeleteEquip = conn.prepareStatement("DELETE FROM equip where id = ?");
            } catch (SQLException ex) {
                throw new ExceptionClubDB("Error en preparar sentència psDeleteEquip", ex);
            }
        }try {
            psDeleteEquip.setInt(1, cercaEquipNom(eq).getId());
            int rowsAffected = psDeleteEquip.executeUpdate();
                if (rowsAffected == 0) {
                    throw new ExceptionClubDB("No s'ha trobat l'equip "+eq.getNom());
                }
        } catch (SQLException ex) {
            throw new ExceptionClubDB("Error al eliminar l'equip", ex);
        } 
    }

    @Override
    public boolean login(Usuari u) throws ExceptionClubDB {
        if (psLogin == null) {
            try {
                psLogin = conn.prepareStatement("SELECT nom, login, TRIM(password) as password FROM usuari where login = ?");
            } catch (SQLException ex) {
                throw new ExceptionClubDB("Error en preparar sentència psLogin", ex);
            }
        }
        try {
            psLogin.setString(1, u.getLogin());
            try (ResultSet rs = psLogin.executeQuery()) {
                if(rs.next()){
                if (u.aunthenticate(rs.getString("password"))) {
                    return true;
                }
                throw new ExceptionClubDB("Contrassenya incorrecte.");
            }
        }
        } catch (SQLException ex) {
            System.out.println("Aqui no deberia llegar");
            throw new ExceptionClubDB("Aquest usuari no existeix.", ex);
        }
        return false;
    }

    @Override
    public int JugadorsCoinciNC(String nom, String cognom) throws ExceptionClubDB {
        if (psJCoincident == null) {
            try {
                psJCoincident = conn.prepareStatement("SELECT count(*) as num from Jugador where UPPER(nom)=UPPER(?) and UPPER(cognom)=UPPER(?)");
            } catch (SQLException ex) {
                throw new ExceptionClubDB("Error en preparar sentència psJCoincident", ex);
            }
        }
         try {
            psJCoincident.setString(1, nom);
            psJCoincident.setString(2, cognom);
            ResultSet rs = psJCoincident.executeQuery();
            if (rs.next()) {
                int count = rs.getInt("num"); 
                return count; 
            } else {
                return 0; 
            }
        } catch (SQLException ex) {
            throw new ExceptionClubDB(" Error de consulta de temporada existent ", ex);
        }  
    }
    @Override
    public int JugadorsCoinciNom(String nom) throws ExceptionClubDB {
        if (psJCoincidentNom == null) {
            try {
                psJCoincidentNom = conn.prepareStatement("SELECT count(*) as num from Jugador where UPPER(nom)=UPPER(?) ");
            } catch (SQLException ex) {
                throw new ExceptionClubDB("Error en preparar sentència psJCoincidentNom", ex);
            }
        }
         try {
            psJCoincidentNom.setString(1, nom);
            ResultSet rs = psJCoincidentNom.executeQuery();
            if (rs.next()) {
                int count = rs.getInt("num"); 
                return count; 
            } else {
                return 0; 
            }
        } catch (SQLException ex) {
            throw new ExceptionClubDB(" Error de consulta de temporada existent ", ex);
        }  
    }
    @Override
    public int JugadorsCoinciCognom(String cognom) throws ExceptionClubDB {
        if (psJCoincidentCogNom == null) {
            try {
                psJCoincidentCogNom = conn.prepareStatement("SELECT count(*) as num from Jugador where UPPER(cognom)=UPPER(?)");
            } catch (SQLException ex) {
                throw new ExceptionClubDB("Error en preparar sentència psJCoincidentCogNom", ex);
            }
        }
         try {
            psJCoincidentCogNom.setString(1, cognom);
            ResultSet rs = psJCoincidentCogNom.executeQuery();
            if (rs.next()) {
                int count = rs.getInt("num"); 
                return count; 
            } else {
                return 0; 
            }
        } catch (SQLException ex) {
            throw new ExceptionClubDB(" Error de consulta de temporada existent ", ex);
        }  
    }
    @Override
    public void afegirTemporada(int temporada) throws ExceptionClubDB {
        if (psnewTemporada == null) {
            try {
                psnewTemporada = conn.prepareStatement("insert into temporada (anny) values (?)");
            } catch (SQLException ex) {
                throw new ExceptionClubDB("Error en preparar sentència psnewTemporada", ex);
            }
        }
        try {
            psnewTemporada.setInt(1, temporada);
            psnewTemporada.executeUpdate();
        } catch (SQLException ex) {
            throw new ExceptionClubDB("Error en intentar inserir la temporada " + temporada, ex);
        }
    }
    
    @Override
    public void TancaCapa() throws ExceptionClubDB {
        if (conn != null) {
            try {
                conn.rollback();
            } catch (SQLException ex) {
                throw new ExceptionClubDB("Error en fer rollback final.", ex);
            }
            try {
                conn.close();
            } catch (SQLException ex) {
                throw new ExceptionClubDB("Error en tancar la connexió.\n", ex);
            }
        }
    }

    @Override
    public boolean temporadaExistent(int t) throws ExceptionClubDB {
         if (psTemporadaExistent == null) {
            try {
                psTemporadaExistent = conn.prepareStatement("SELECT count(*) as num from Temporada where anny=?");
            } catch (SQLException ex) {
                throw new ExceptionClubDB("Error en preparar sentència psTemporadaExistent", ex);
            }
        }
         try {
            psTemporadaExistent.setInt(1, t);
            ResultSet rs = psTemporadaExistent.executeQuery();
              if (rs.next()) {
            int count = rs.getInt("num"); 
            return count > 0; 
            } else {
                return false; 
            }
        } catch (SQLException ex) {
            throw new ExceptionClubDB(" Error de consulta de temporada existent ", ex);
        }  
    }

    @Override
    public int conseguirIDCategoria(Categoria c) throws ExceptionClubDB {
        if (psIDCategoria == null) {
            try {
                psIDCategoria = conn.prepareStatement("SELECT id from Categoria where nom=?");
            } catch (SQLException ex) {
                throw new ExceptionClubDB("Error en preparar sentència psIDCategoria", ex);
            }
        }
         try {
            psIDCategoria.setString(1, c.name());
            try (ResultSet rs = psIDCategoria.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("id"); 
                } else {
                    return -1; 
                }
            }
        } catch (SQLException ex) {
            throw new ExceptionClubDB(" Error de consulta de temporada existent ", ex);
        } 
    }
    @Override
    public List<Jugador> LlistatJugadorsUnEquip(Equip eq) throws ExceptionClubDB{
        List<Jugador> jugadors = new ArrayList<>();
        if (psLlistatJugadorsUnEquip == null) {
            try {
                psLlistatJugadorsUnEquip = conn.prepareStatement("select j.id, j.nom, j.cognom, j.sexe, j.data_naix, j.idLegal, j.IBAN, j.any_fi_revisio_medica, j.adresa, j.foto "
                        + " from jugador j join membre m "
                        + " on j.id=m.jugador where m.equip= ? ");
            } catch (SQLException ex) {
                throw new ExceptionClubDB("Error al preparar la sentencia psLlistatJugadorsUnEquip", ex);
            }
        }
        try {
            psLlistatJugadorsUnEquip.setInt(1, eq.getId());//problemes posibles
            try (ResultSet rs = psLlistatJugadorsUnEquip.executeQuery()) {
                while (rs.next()) {
                    try{
                        Jugador jugador = crearJugadorResultSet(rs);
                        jugadors.add(jugador);
                    }catch(ExceptionClub ex){
                        throw new ExceptionClubDB(ex.getMessage(), ex);
                    }
                }
            }
        } catch (SQLException e) {
            throw new ExceptionClubDB("Error al obtener los jugadores de la categoría: " + e.getMessage(), e);
        }
        return jugadors;
    }
    
    @Override
    public Categoria obtenirCategoriaperID(int id) throws ExceptionClubDB {
        if (psCategoriaPerID == null) {
            try {
                psCategoriaPerID = conn.prepareStatement("SELECT nom FROM categoria WHERE id = ?");
            } catch (SQLException ex) {
                throw new ExceptionClubDB("Error al preparar la sentencia obtenirCategoriaperID", ex);
            }
        }
        try {
            psCategoriaPerID.setInt(1, id);
            try (ResultSet rs = psCategoriaPerID.executeQuery()) {
                if (rs.next()) {
                    String nomCategoria = rs.getString("nom").toUpperCase();
                    return Categoria.valueOf(nomCategoria);
                } else {
                    throw new ExceptionClubDB("No s'ha trobat la categoría amb id: " + id);
                }
            }
        } catch (SQLException | IllegalArgumentException ex) {
            throw new ExceptionClubDB("Error a l'obtenir la categoría per ID", ex);
        }
    }
    
    @Override
    public void confirmarCanvis() throws ExceptionClubDB {
        try {
            conn.commit();
        } catch (SQLException ex) {
            throw new ExceptionClubDB("Error en confirmar canvis", ex);
        }
    }

    @Override
    public void desferCanvis() throws ExceptionClubDB {
        try {
            conn.rollback();
        } catch (SQLException ex) {
            throw new ExceptionClubDB("Error en desfer canvis", ex);
        }
    }
    
   
    
    @Override
    public Jugador obtenirJugadorperID(int id)throws ExceptionClubDB{
        if (psObtenirJugadorPerID == null) {
                try {
                    psObtenirJugadorPerID = conn.prepareStatement(
                        "SELECT id, nom, cognom, sexe, data_naix, idLegal, IBAN, any_fi_revisio_medica, adresa, foto " +
                        " FROM jugador WHERE id = ?"
                    );
                } catch (SQLException ex) {
                    throw new ExceptionClubDB("Error en preparar sentència psObtenirJugadorPerID", ex);
                }
            }
        try {
            psObtenirJugadorPerID.setInt(1, id);
            try (ResultSet rs = psObtenirJugadorPerID.executeQuery()) {
                if (rs.next()) {
                    try{
                        Jugador jug=crearJugadorResultSet(rs);
                        return jug;
                    }catch(ExceptionClub ex){
                        throw new ExceptionClubDB(ex.getMessage(), ex);
                    }     
                }
            }catch(SQLException ex){
                throw new ExceptionClubDB("No s'ha trobat cap jugador amb aquest ID.");
            }
        } catch (SQLException ex) {
                throw new ExceptionClubDB("Error en la consulta de jugador per ID", ex);
        }
        return null;
    }
    
    @Override
    public Equip obtenirEquipPerID(int id)throws ExceptionClubDB{
        if (psObtenirEquipPerID == null) {
                try {
                    psObtenirEquipPerID = conn.prepareStatement(
                        "SELECT id,nom,tipus,categoria,temporada FROM equip WHERE id = ?"
                    );
                } catch (SQLException ex) {
                    throw new ExceptionClubDB("Error en preparar sentència psObtenirEquipPerID", ex);
                }
            }
        try {
            psObtenirEquipPerID.setInt(1, id);
            try (ResultSet rs = psObtenirEquipPerID.executeQuery()) {
                if (rs.next()) {
                    Equip equip = new Equip(rs.getInt("id"), 
                        rs.getInt("temporada"), rs.getString("nom"), 
                        obtenirCategoriaperID(rs.getInt("categoria")), 
                        rs.getString("tipus").charAt(0));
                    return equip;   
                }
            }catch(SQLException ex){
                throw new ExceptionClubDB("No s'ha trobat cap equip amb aquest ID.");
            }
        } catch (SQLException ex) {
                throw new ExceptionClubDB("Error en la consulta d' equip per ID", ex);
        }
        return null;
    }
    
    private Jugador crearJugadorResultSet(ResultSet rs) throws SQLException, ExceptionClub {
        return new Jugador(
            rs.getString("nom"),
            rs.getString("cognom"),
            rs.getString("IBAN"),
            rs.getString("idLegal"),
            rs.getString("sexe").charAt(0),
            rs.getDate("data_naix").toLocalDate(),
            rs.getDate("any_fi_revisio_medica").toLocalDate(),
            rs.getString("adresa"),
            rs.getString("foto"),
            rs.getInt("id")
        );
    }
    @Override
    public Equip cercaEquipNom(Equip eq) throws ExceptionClubDB{
        if (psCercaEquipNom == null) {
            try {
                psCercaEquipNom = conn.prepareStatement("SELECT id,nom,tipus,categoria,temporada FROM equip WHERE UPPER(nom)=UPPER(?) and temporada=?");
            } catch (SQLException ex) {
                throw new ExceptionClubDB("Error en preparar sentència psCercaEquipNom", ex);
            }
        }
        try {
            psCercaEquipNom.setString(1, eq.getNom());
            psCercaEquipNom.setInt(2, eq.getTemporada());

            try (ResultSet rs = psCercaEquipNom.executeQuery()) {
                if (rs.next()) {
                    Equip equip = new Equip(rs.getInt("id"), 
                        rs.getInt("temporada"), rs.getString("nom"), 
                        obtenirCategoriaperID(rs.getInt("categoria")), 
                        rs.getString("tipus").charAt(0));

                    return equip;   
                }
            }catch(SQLException ex){
                throw new ExceptionClubDB("No s'ha trobat cap equip amb aquest Nom.");
            }
        } catch (SQLException ex) {
                throw new ExceptionClubDB("Error en la consulta d' equip per NOM", ex);
        }
        return null;
    }
    @Override
    public Equip cercaEquipID(int id) throws ExceptionClubDB{
        if (psCercaEquipID == null) {
            try {
                psCercaEquipID = conn.prepareStatement("SELECT id,nom,tipus,categoria,temporada FROM equip WHERE id=?");
            } catch (SQLException ex) {
                throw new ExceptionClubDB("Error en preparar sentència psCercaEquipID", ex);
            }
        }
        try {
            psCercaEquipID.setInt(1, id);
            try (ResultSet rs = psCercaEquipID.executeQuery()) {
                if (rs.next()) {
                    Equip equip = new Equip(rs.getInt("id"), 
                        rs.getInt("temporada"), rs.getString("nom"), 
                        obtenirCategoriaperID(rs.getInt("categoria")), 
                        rs.getString("tipus").charAt(0));
                    return equip;   
                }
            }catch(SQLException ex){
                throw new ExceptionClubDB("No s'ha trobat cap equip amb aquest Nom.");
            }
        } catch (SQLException ex) {
                throw new ExceptionClubDB("Error en la consulta d' equip per NOM", ex);
        }
        return null;
    }
    @Override
    public String JugadorPertany(Jugador j,Equip eq) throws ExceptionClubDB{
        if (psJugadorPertany == null) {
            try {
                psJugadorPertany = conn.prepareStatement("SELECT titular FROM membre WHERE equip=? and jugador=?");
            } catch (SQLException ex) {
                throw new ExceptionClubDB("Error en preparar sentència psJugadorPertany", ex);
            }
        }
        try {
            psJugadorPertany.setInt(1, cercaEquipNom(eq).getId());
            psJugadorPertany.setInt(2, j.getId());
            ResultSet rs = psJugadorPertany.executeQuery();
            if (rs.next()) {
                return rs.getString("titular");
            } else {
                return null; 
            }
        } catch (SQLException ex) {
            throw new ExceptionClubDB(" Error de consulta d' equip existent ", ex);
        }  
       
    }
    

    @Override
    public Equip esTitular(Jugador j,int temp)throws ExceptionClubDB{
        if (psesTitular == null) {
            try {
                psesTitular = conn.prepareStatement(
                    "SELECT e.id as id " + 
                    " FROM membre m " + 
                    " JOIN jugador j ON m.jugador = j.id " + 
                    " JOIN equip e ON m.equip = e.id " + 
                    " WHERE j.id = ? " + 
                    "  AND e.temporada = ? " + 
                    "  AND m.titular = 'SI'"
                );
            } catch (SQLException ex) {
                throw new ExceptionClubDB("Error en preparar sentència psesTitular", ex);
            }
        }
        try {
            psesTitular.setInt(1, j.getId());
            psesTitular.setInt(2, temp);
            ResultSet rs = psesTitular.executeQuery();
            if (rs.next()) {
                return obtenirEquipPerID(rs.getInt("id")); 
            } 
        } catch (SQLException ex) {
            throw new ExceptionClubDB(" Error de consulta d' equip existent ", ex);
        }  
        return null;
    }
    @Override
    public boolean asossiacioEquiJugadorTitular(int j,int eq) throws ExceptionClubDB{
        if (psasossiacioEquiJugador == null) {
            try {
                psasossiacioEquiJugador = conn.prepareStatement("SELECT titular FROM membre WHERE jugador=? and equip=?");
            } catch (SQLException ex) {
                throw new ExceptionClubDB("Error en preparar sentència psesTitular", ex);
            }
        }
        try {
            psasossiacioEquiJugador.setInt(1, j);
            psasossiacioEquiJugador.setInt(2, eq);
            ResultSet rs = psasossiacioEquiJugador.executeQuery();
            if (rs.next()) {         
                return rs.getString("titular").equals("SI"); 
            }
        } catch (SQLException ex) {
            throw new ExceptionClubDB(" Error de consulta d' equip existent ", ex);
        }  
        return false;
    }
    
    @Override 
    public List<Equip> llistatEquipsDelJugador(Jugador j) throws ExceptionClubDB {
        List <Equip> equips=new ArrayList();
        if (psLlistatEquipsDelJugador == null) {
            try {
                psLlistatEquipsDelJugador = conn.prepareStatement("SELECT equip,titular,jugador FROM membre WHERE jugador=?");
            } catch (SQLException ex) {
                throw new ExceptionClubDB("Error en preparar sentència psLlistatEquipsDelJugador", ex);
            }
        }
         try {
            psLlistatEquipsDelJugador.setInt(1, j.getId());
            try (ResultSet rs = psLlistatEquipsDelJugador.executeQuery()) {
                while (rs.next()) {
                    Equip eq=cercaEquipID(rs.getInt("equip"));
                    equips.add(eq);
                }
            }
        } catch (SQLException e) {
            throw new ExceptionClubDB("Error al obtener los jugadores de la categoría: " + e.getMessage(), e);
        }
        return equips;
    }
    @Override 
    public List<Equip> llistatEquipsDelJugadorFiltreTemp(Jugador j, int temp) throws ExceptionClubDB {
        List<Equip> equips = new ArrayList<>();
        if (psllistatEquipsDelJugadorFiltreTemp == null) {
            try {
                psllistatEquipsDelJugadorFiltreTemp = conn.prepareStatement("SELECT m.equip,m.titular,m.jugador FROM membre m join equip e on m.equip=e.id "
                        + " WHERE m.jugador=? and e.temporada=?");
            } catch (SQLException ex) {
                throw new ExceptionClubDB("Error en preparar sentència psllistatEquipsDelJugadorFiltreTemp", ex);
            }
        }
         try {
            psllistatEquipsDelJugadorFiltreTemp.setInt(1, j.getId());
            psllistatEquipsDelJugadorFiltreTemp.setInt(2, temp);
            try (ResultSet rs = psllistatEquipsDelJugadorFiltreTemp.executeQuery()) {
                while (rs.next()) {
                    Equip eq=cercaEquipID(rs.getInt("equip"));
                    equips.add(eq);
                }
            }        
        } catch (SQLException e) {
            throw new ExceptionClubDB("Error al obtener los jugadores de la categoría: " + e.getMessage(), e);
        }
        return equips;
    }

    @Override 
    public List<Jugador> llistatJugadorsnomOcogn(String j,Equip eq) throws ExceptionClubDB {
        List <Jugador> jugadors=new ArrayList();
        List <Jugador> jugadors_posibles=llistatEquipsPosiblesJugador(eq);
        
        if (psLlistatJugadorsnomOcogn == null) {
            try {
                psLlistatJugadorsnomOcogn = conn.prepareStatement("SELECT id, nom, cognom, sexe, data_naix, idLegal, IBAN, any_fi_revisio_medica, adresa, foto "+
                        "FROM jugador WHERE UPPER(nom) LIKE UPPER(?) or UPPER(cognom) LIKE UPPER(?)");
            } catch (SQLException ex) {
                throw new ExceptionClubDB("Error en preparar sentència psLlistatJugadorsnomOcogn", ex);
            }
        }
         try {
            psLlistatJugadorsnomOcogn.setString(1, j);
            psLlistatJugadorsnomOcogn.setString(2, j);
            try (ResultSet rs = psLlistatJugadorsnomOcogn.executeQuery()) {
                while (rs.next()) {
                    Jugador jg=crearJugadorResultSet(rs);
                    if(jugadors_posibles.contains(jg)){
                        jugadors.add(jg);
                    }
                }
                return jugadors;
            } catch (ExceptionClub ex) {
                throw new ExceptionClubDB(ex.getMessage());
            }
        } catch (SQLException e) {
            throw new ExceptionClubDB("Error al obtener los jugadores amb aquest nom o cognom: " + e.getMessage(), e);
        }      
    }
    
    
    @Override 
    public void TreureTitularitat(int j,int eq) throws ExceptionClubDB{
        if (psTreureTitularitat == null) {
            try {
                psTreureTitularitat = conn.prepareStatement("UPDATE membre SET titular = 'NO' WHERE jugador = ? AND equip = ? ");
            } catch (SQLException ex) {
                throw new ExceptionClubDB("Error en preparar sentència psTreureTitularitat", ex);
            }
        }
        try {
            psTreureTitularitat.setInt(1, j);
            psTreureTitularitat.setInt(2, eq);
            psTreureTitularitat.executeUpdate();
        } catch (SQLException ex) {
            throw new ExceptionClubDB("Error en intentar inserir l' equip ", ex);
        }  
    }
    @Override 
    public void insertarTitularitat(int j,int eq) throws ExceptionClubDB{
        if (psInsertarTitularitat == null) {
            try {
                psInsertarTitularitat = conn.prepareStatement("UPDATE membre SET titular = 'SI' WHERE jugador = ? AND equip = ? ");
            } catch (SQLException ex) {
                throw new ExceptionClubDB("Error en preparar sentència psInsertarTitularitat", ex);
            }
        }
        try {
            psInsertarTitularitat.setInt(1, j);
            psInsertarTitularitat.setInt(2, eq);
            psInsertarTitularitat.executeUpdate();
        } catch (SQLException ex) {
            throw new ExceptionClubDB("Error en intentar inserir l' equip titular jugador ", ex);
        }  
    }
    
    @Override 
    public List<Jugador> LlistatJugadorsAmbNom(String nom) throws ExceptionClubDB {
        List <Jugador> jugadors=new ArrayList();
        if (psLlistatJugadorsAmbNom == null) {
            try {
                psLlistatJugadorsAmbNom = conn.prepareStatement("SELECT id, nom, cognom, sexe, data_naix, idLegal, IBAN, any_fi_revisio_medica, adresa, foto "+
                        "FROM jugador WHERE UPPER(nom) LIKE UPPER(?) ");
            } catch (SQLException ex) {
                throw new ExceptionClubDB("Error en preparar sentència psLlistatJugadorsAmbNom", ex);
            }
        }
         try {
            psLlistatJugadorsAmbNom.setString(1, nom);
            try (ResultSet rs = psLlistatJugadorsAmbNom.executeQuery()) {
                while (rs.next()) {
                    Jugador jug=crearJugadorResultSet(rs);
                    jugadors.add(jug);
                }
            } catch (ExceptionClub ex) {
                throw new ExceptionClubDB(ex.getMessage());
            }
        } catch (SQLException e) {
            throw new ExceptionClubDB("Error al obtener els jugadors amb nom : " + e.getMessage(), e);
        }
        return jugadors;
    }
    @Override 
    public List<Jugador> LlistatJugadorsAmbCognom(String cognom) throws ExceptionClubDB {
        List <Jugador> jugadors=new ArrayList();
        if (psLlistatJugadorsAmbCognom == null) {
            try {
                psLlistatJugadorsAmbCognom = conn.prepareStatement("SELECT id, nom, cognom, sexe, data_naix, idLegal, IBAN, any_fi_revisio_medica, adresa, foto "+
                        "FROM jugador WHERE UPPER(cognom) LIKE UPPER(?) ");
            } catch (SQLException ex) {
                throw new ExceptionClubDB("Error en preparar sentència psLlistatJugadorsAmbCognom", ex);
            }
        }
         try {
            psLlistatJugadorsAmbCognom.setString(1, cognom);
            try (ResultSet rs = psLlistatJugadorsAmbCognom.executeQuery()) {
                while (rs.next()) {
                    Jugador jug=crearJugadorResultSet(rs);
                    jugadors.add(jug);
                }
            } catch (ExceptionClub ex) {
                throw new ExceptionClubDB(ex.getMessage());
            }
        } catch (SQLException e) {
            throw new ExceptionClubDB("Error al obtener els jugadors amb cognom : " + e.getMessage(), e);
        }
        return jugadors;
    }
    
    @Override 
    public List<Jugador> LlistatJugadorsAmbNomCognom(String cognom, String nom) throws ExceptionClubDB {
        List <Jugador> jugadors=new ArrayList();
        if (psLlistatJugadorsAmbNomCognom == null) {
            try {
                psLlistatJugadorsAmbNomCognom = conn.prepareStatement("SELECT id, nom, cognom, sexe, data_naix, idLegal, IBAN, any_fi_revisio_medica, adresa, foto "+
                        "FROM jugador WHERE UPPER(cognom) LIKE UPPER(?) and UPPER(nom) LIKE UPPER(?) ");
            } catch (SQLException ex) {
                throw new ExceptionClubDB("Error en preparar sentència psLlistatJugadorsAmbNomCognom", ex);
            }
        }
         try {
            psLlistatJugadorsAmbNomCognom.setString(1, cognom);
            psLlistatJugadorsAmbNomCognom.setString(2, nom);
            try (ResultSet rs = psLlistatJugadorsAmbNomCognom.executeQuery()) {
                while (rs.next()) {
                    Jugador jug=crearJugadorResultSet(rs);
                    jugadors.add(jug);
                }
            } catch (ExceptionClub ex) {
                throw new ExceptionClubDB(ex.getMessage());
            }
        } catch (SQLException e) {
            throw new ExceptionClubDB("Error al obtener els jugadors amb cognom i nom  : " + e.getMessage(), e);
        }
        return jugadors;
    }
    
    @Override 
    public List<Integer> LlistatTemporades() throws ExceptionClubDB {
        List <Integer> temporades=new ArrayList();
        if (psLlistatTemporades == null) {
            try {
                psLlistatTemporades = conn.prepareStatement("Select anny from temporada");
            } catch (SQLException ex) {
                throw new ExceptionClubDB("Error en preparar sentència psLlistatTemporades", ex);
            }
        }
            try (ResultSet rs = psLlistatTemporades.executeQuery()) {
                while (rs.next()) {
                    temporades.add(rs.getInt("anny"));
                } 
        } catch (SQLException e) {
            throw new ExceptionClubDB("Error al obtener les temporades : " + e.getMessage(), e);
        }
        return temporades;
    }
    @Override 
    public void elimarMembresiaTotsEquips(Jugador j) throws ExceptionClubDB {
            String sqlEliminarNoTitular = "DELETE FROM membre WHERE jugador = ? AND titular = 'NO'";
            String sqlEliminarTitular = "DELETE FROM membre WHERE jugador = ? AND titular = 'SI'";
            try {
                try (PreparedStatement psEliminarNoTitular = conn.prepareStatement(sqlEliminarNoTitular)) {
                    psEliminarNoTitular.setInt(1, j.getId());
                    int rowsNoTitular = psEliminarNoTitular.executeUpdate();
                }
                try (PreparedStatement psEliminarTitular = conn.prepareStatement(sqlEliminarTitular)) {
                    psEliminarTitular.setInt(1, j.getId());
                    int rowsTitular = psEliminarTitular.executeUpdate();
                }
            } catch (SQLException ex) {
                System.out.println(ex.getMessage());
                throw new ExceptionClubDB("Error al eliminar asociaciones del jugador de la base de datos.", ex);
            }
        }
    @Override 
    public List<Equip> LlistatEquips() throws ExceptionClubDB {
        List <Equip> equips=new ArrayList();
        if (psLlistatEquips == null) {
            try {
                psLlistatEquips = conn.prepareStatement("select id,nom,tipus,categoria,temporada from equip");
            } catch (SQLException ex) {
                throw new ExceptionClubDB("Error en preparar sentència psLlistatEquips", ex);
            }
        }
            try (ResultSet rs = psLlistatEquips.executeQuery()) {
                while (rs.next()) {
                    Equip equip = new Equip(rs.getInt("id"), 
                                rs.getInt("temporada"), rs.getString("nom"), 
                                obtenirCategoriaperID(rs.getInt("categoria")), 
                                rs.getString("tipus").charAt(0));
                    equips.add(equip);
                } 
        } catch (SQLException e) {
            throw new ExceptionClubDB("Error al obtener les temporades : " + e.getMessage(), e);
        }
        return equips;
    }  
}
    
    

