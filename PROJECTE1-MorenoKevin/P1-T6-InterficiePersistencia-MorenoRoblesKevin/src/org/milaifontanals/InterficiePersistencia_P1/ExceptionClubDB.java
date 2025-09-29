/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.milaifontanals.InterficiePersistencia_P1;

/**
 *
 * @author kevin
 */
public class ExceptionClubDB extends Exception{
    public ExceptionClubDB(String message){
        super(message);
    }
    public ExceptionClubDB(String message, Throwable cause) {
        super(message, cause);
    }
    
}
