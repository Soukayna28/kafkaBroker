package ma.formations.jms.kafkabroker.controller;

import lombok.RequiredArgsConstructor;
import ma.formations.jms.kafkabroker.model.Commande;
import ma.formations.jms.kafkabroker.producer.CommandeProducer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/commandes")
@RequiredArgsConstructor
public class CommandeController {

    private final CommandeProducer producer;

    @PostMapping
    public ResponseEntity<String> creerCommande(@RequestBody Commande commande) {
        producer.envoyerCommande(commande);
        return ResponseEntity.ok("Commande envoyée");
    }
}
