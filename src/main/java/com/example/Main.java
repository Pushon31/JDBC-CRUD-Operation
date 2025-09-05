package com.example;

import com.EmpRepository;

public class Main {
    public static void main(String[] args) {
        //Example Usage of EmpRepository
        EmpRepository empRepo = new EmpRepository();

        empRepo.addEmp("Robiula", 50000.00, "2000-09-09", "Matuail");
        empRepo.addEmp("Monishaa", 55000.00, "2000-01-01", "Gendaria");
        empRepo.addEmp("Rakiba", 50000.00, "2000-09-09", "Khilgaon");
        empRepo.addEmp("Fahima", 50000.00, "2000-09-09", "Khilgaon");


        // empRepo.updateEmp(3, "Momin", 50000, "2020-03-03", "Mirpur");
        

        // empRepo.deleteEmp(1);

        empRepo.getAllEmp();
    }
}