package br.sapucaians.services;

import br.sapucaians.repository.DeliveryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class DeliveryService {

    @Autowired
    private DeliveryRepository repository;

    public Object getAllByDate(String datee) {
        return "";
    }
}
