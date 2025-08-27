package org.example.util.mappers;


import org.example.model.dto.ClientDto;
import org.example.model.entities.Client;
import org.springframework.stereotype.Component;


@Component
public class ClientMapper {

    public ClientDto toDto(Client client) {
        if (client == null) return null;

        ClientDto dto = new ClientDto();
        dto.setId(client.getId());
        dto.setFirstname(client.getFirstname());
        dto.setLastname(client.getLastname());
        dto.setSecondname(client.getSecondname());
        dto.setBirthDate(client.getBirthDate());
        return dto;
    }

    public Client toEntity(ClientDto dto) {
        if (dto == null) return null;

        Client client = new Client();
        client.setFirstname(dto.getFirstname());
        client.setLastname(dto.getLastname());
        client.setSecondname(dto.getSecondname());
        client.setBirthDate(dto.getBirthDate());
        return client;
    }
}
