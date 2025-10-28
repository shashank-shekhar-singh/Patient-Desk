package com.patientdesk.service;

import com.patientdesk.dto.PatientRequestDTO;
import com.patientdesk.exception.EmailAlreadyExists;
import com.patientdesk.exception.PatientNotFoundException;
import com.patientdesk.mapper.PatientDTOMapper;
import com.patientdesk.dto.PatientResponseDTO;
import com.patientdesk.model.Patient;
import com.patientdesk.repository.PatientRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Service
public class PatientServiceImpl implements PatientService {

    private final PatientRepository repository;
    private final PatientDTOMapper mapper;

    public PatientServiceImpl(PatientRepository repository, PatientDTOMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public List<PatientResponseDTO> getPatients() {
        List<Patient> patients = repository.findAll();
        return patients.stream().map(mapper::toResponseDTO).toList();
    }

    @Override
    public PatientResponseDTO createPatient(PatientRequestDTO patientRequestDTO) {
        checkIfEmailAlreadyExists(patientRequestDTO);
        Patient newPatient = repository.save(mapper.toPatient(patientRequestDTO));
        return mapper.toResponseDTO(newPatient);
    }

    @Override
    public PatientResponseDTO updatePatient(UUID id, PatientRequestDTO patientRequestDTO) {
        Patient patient = repository.findById(id).orElseThrow(() -> new PatientNotFoundException("Patient not found with id: " + id));

        if(!patientRequestDTO.getEmail().equalsIgnoreCase(patient.getEmail()))
            checkIfEmailAlreadyExists(patientRequestDTO);

        patient.setName(patientRequestDTO.getName());
        patient.setEmail(patientRequestDTO.getEmail());
        patient.setAddress(patientRequestDTO.getAddress());
        patient.setDateOfBirth(LocalDate.parse(patientRequestDTO.getDateOfBirth()));
        patient.setRegisteredDate(LocalDate.parse(patientRequestDTO.getRegisteredDate()));

        return mapper.toResponseDTO(repository.save(patient));
    }

    @Override
    public void deletePatient(UUID id) {
        repository.deleteById(id);
    }

    private void checkIfEmailAlreadyExists(PatientRequestDTO patientRequestDTO) {
        if(repository.existsByEmail(patientRequestDTO.getEmail())) {
            throw new EmailAlreadyExists("This email " + patientRequestDTO.getEmail() + " already exists!");
        }
    }
}
