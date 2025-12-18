package com.algaworks.osworks.api.controller;

import com.algaworks.osworks.domain.model.Client;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;

@RestController
public class ClientController {

    @GetMapping("/clients")
    public List<Client> list() {
        var client1 = new Client();
        client1.setId(1L);
        client1.setName("Raphael");
        client1.setEmail("nacarato.raphael@gmail.com");
        client1.setTelephone("1212153252");

        var client2 = new Client();
        client2.setId(2L);
        client2.setName("Maria");
        client2.setEmail("maria.silva@gmail.com");
        client2.setTelephone("3123434243");

        return Arrays.asList(client1, client2);
    }
}
