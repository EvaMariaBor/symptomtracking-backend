package de.htw_berlin.symptomtracking;

import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@Service
public class SymptomService {

    private final SymptomRepository repository;

    public SymptomService(SymptomRepository repository) {
        this.repository = repository;
    }

    public List<Symptom> getAll() {
        return repository.findAll();
    }

    public Symptom get(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Symptom save(Symptom symptom) {
        return repository.save(symptom);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }

    // Symptom bearbeiten
    public Symptom update(Long id, Symptom symptom) {
        Symptom existing = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Symptom nicht gefunden"));

        existing.setBezeichnung(symptom.getBezeichnung());
        existing.setStaerke(symptom.getStaerke());

        return repository.save(existing);
    }
}