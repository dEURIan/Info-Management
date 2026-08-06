/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.enrollmentsystem;

/**
 *
 * @author ualfante
 */
public class Students {
    public void newstudent(int studid, String studname, String studadd, String studcrs, String studgender, String yrlvl){
        EnrollmentSystem b = new EnrollmentSystem();
        b.DBConnect();
        try{
            String query = "insert into Students values("+studid + "," +studname + "," + studadd + "," + studcrs + "," + studgender + "," + yrlvl)";   
            b.rs = b.st.executeQuery(query);
            System.out.println("Success with sql!");  
            
        }catch (Exception ex){
            System.out.print("not Success with sql!");
        }
     
    }
    
    public void deleteStudent(){
        
    }
    
    public void updateStudent(){
        
    }
}
