package com.clinic.patient_service.controllers;

import com.clinic.patient_service.models.PatientDao;
import com.clinic.patient_service.models.dtos.PatientDto;
import com.clinic.patient_service.repositories.PatientRepository;
import com.clinic.patient_service.services.PatientService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/patients")
public class PatientController {


    private final PatientService patientService;

   public PatientController( PatientService patientService){
       this.patientService = patientService;
   }

   @PostMapping
    public PatientDto add(@RequestBody PatientDto patient){
       System.out.println("Saving patient: " + patient.getName() + ", " + patient.getAge() + ", " + patient.getGender());
       return patientService.save(patient);
   }

    @GetMapping
    public List<PatientDao> getAllPatients() {
        return patientService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<PatientDao>getPatientById(@PathVariable Integer id){
        PatientDao patientDao = patientService.findById(id);
        if(patientDao == null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(patientDao);
    }


}
