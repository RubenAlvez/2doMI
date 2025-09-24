/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CapaLogica;

import CapaPersistencia.PersistenciaPersona;

/**
 *
 * @author Usuario
 */
/**
    *Metodo encargado de  comunicar con la persistencia
    * @throws PersonaException
    */
public class FachadaPersona {
    public void guardarPersonas(Persona perso) throws  Exception {
         PersistenciaPersona pers = new PersistenciaPersona();
         pers.guardarPersonas(perso);
      
    }
   // public Persona busquedaPorCi (String ci) throws PersonaException,BDException);
  //          Persona per = new Persona();
  //  PersistenciaPersona pers = new PersistenciaPersona();
   //         per = pers.busquedaporCi(ci);
   //         return per;
}
//public void  eliminarPersona(String ci) throws PersonaException