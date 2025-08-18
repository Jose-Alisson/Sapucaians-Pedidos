package br.sapucaians.services;

import br.sapucaians.dto.LocalityDetailDTO;
import br.sapucaians.dto.LocalitySummaryDTO;
import br.sapucaians.model.Locality;
import br.sapucaians.repository.LocalityRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LocalityService {

    @Autowired
    private LocalityRepository repository;

    private final ModelMapper mapper = new ModelMapper();

    public LocalitySummaryDTO create(Locality localidade){
        return mapper.map(repository.save(mapper.map(localidade, Locality.class)), LocalitySummaryDTO.class);
    }

    public LocalitySummaryDTO update(Long id, LocalitySummaryDTO dto){
        Optional<Locality> localidade_ = repository.findById(id);

        if (localidade_.isPresent()){
            Locality localidade = Locality.builder()
                    .id(localidade_.get().getId())
                    .name(dto.getName())
                    .price(dto.getPrice())
                    .build();

            return mapper.map(repository.save(localidade), LocalitySummaryDTO.class);
        }

        throw new RuntimeException("A localidade com ID: %n não foi encontrado!!!".formatted(id));
    }

    public void delete(Long id){
        Optional<Locality> localidade_ = repository.findById(id);

        if (localidade_.isPresent()){
            repository.deleteById(id);
            return ;
        }

        throw new RuntimeException("A localidade com ID: %n não foi encontrado!!!".formatted(id));
    }

    public LocalitySummaryDTO getById(Long id){
        Optional<Locality> localidade_ = repository.findById(id);

        if (localidade_.isPresent()){
            return mapper.map(localidade_.get(), LocalitySummaryDTO.class);
        }

        throw new RuntimeException("A localidade com ID: %n não foi encontrado!!!".formatted(id));
    }

    public List<LocalitySummaryDTO> getAll(){
        return repository.findAll().stream().map(localidade -> mapper.map(localidade, LocalitySummaryDTO.class)).toList();
    }

    public List<LocalityDetailDTO> getAllDetail() {
        return repository.findAll().stream().map(localidade -> mapper.map(localidade, LocalityDetailDTO.class)).toList();
    }

    public LocalitySummaryDTO findByName(String name){
        Optional<Locality> localidade_ = repository.findByName(name);

        if (localidade_.isPresent()){
            return mapper.map(localidade_.get(), LocalitySummaryDTO.class);
        }

        throw new RuntimeException("A localidade com nome: %s não foi encontrado!!!".formatted(name));
    }


}
