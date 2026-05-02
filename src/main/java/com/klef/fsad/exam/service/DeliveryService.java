package com.klef.fsad.exam.service;

import com.klef.fsad.exam.model.Delivery;
import com.klef.fsad.exam.repository.DeliveryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class DeliveryService {

    @Autowired
    private DeliveryRepository deliveryRepository;

    public String addDelivery(Delivery delivery) {
        deliveryRepository.save(delivery);
        return "Delivery added successfully!";
    }

    public String deleteDelivery(Long deliveryId) {
        Optional<Delivery> delivery = deliveryRepository.findById(deliveryId);
        if (delivery.isPresent()) {
            deliveryRepository.delete(delivery.get());
            return "Delivery deleted successfully!";
        } else {
            return "Delivery ID not found!";
        }
    }
}
