
package org.example.mapper;

import org.example.Client;
import org.example.dto.request.ClientRequest;
import org.example.dto.response.ClientResponse;
import org.springframework.stereotype.Component;

@Component
public class ClientMapper {

    public Client toEntity(ClientRequest request) {
        return new Client(
                request.name(),
                request.phone()
        );
    }

    public ClientResponse toResponse(Client client) {
        return new ClientResponse(
                client.getId(),
                client.getName(),
                client.getPhone()
        );
    }
}
