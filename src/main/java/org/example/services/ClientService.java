package org.example.services;


import lombok.RequiredArgsConstructor;
import org.example.model.dto.ClientDto;
import org.example.model.entities.Client;
import org.example.repositories.ClientRepository;
import org.example.util.mappers.ClientMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;



@Service
@RequiredArgsConstructor
public class ClientService {



    private final ClientRepository clientRepository;

    private final ClientMapper clientMapper;

    public List<ClientDto> getAllClients() {
        return clientRepository.findAll().stream().map(clientMapper::toDto).collect(Collectors.toList());
    }

    public void addClient(ClientDto clientDto) {
        Client client = clientMapper.toEntity(clientDto);
        Client savedClient = clientRepository.save(client);
        clientMapper.toDto(savedClient);
    }

    @Transactional
    public void updateClient(ClientDto clientDto, Long id) {
        if (!clientRepository.existsById(id)) {
            throw new RuntimeException("Client not found");
        }
        Client client = clientRepository.findById(id).orElse(clientMapper.toEntity(clientDto));
        client.setFirstname(clientDto.getFirstname());
        client.setLastname(clientDto.getLastname());
        client.setSecondname(clientDto.getSecondname());

        client = clientRepository.save(client);

        clientMapper.toDto(client);
    }


    public Client getClientEntityById(Long id) {
        return clientRepository.findById(id).orElse(null);
    }


    public Optional<ClientDto> getClientById(Long id) {
        return clientRepository.findById(id).map(clientMapper::toDto);
    }

}
