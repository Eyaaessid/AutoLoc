package tn.esprit.autoloc.service;

import tn.esprit.autoloc.entity.Client;
import tn.esprit.autoloc.web.dto.ClientRequestDto;
import tn.esprit.autoloc.web.dto.ClientResponseDto;

import java.util.List;
import java.util.Set;

public interface IClientService {
    ClientResponseDto create(ClientRequestDto dto);
    Client create(Client entite);
    ClientResponseDto findById(Long id);
    List<Client> findAll();
    Client update(Long id, Client entite);
    void deleteById(Long id);
}
