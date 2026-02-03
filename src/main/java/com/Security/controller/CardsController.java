package com.Security.controller;

import com.Security.model.Cards;
import com.Security.repository.CardsRepository;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@AllArgsConstructor
public class CardsController {

    private final CardsRepository cardsRepository;
    @GetMapping("/myCard")

    public List<Cards> getCardsDetails(@RequestParam long id){
        List<Cards> cards = cardsRepository.findByCustomerId(id);
        if (cards != null ) {
            return cards;
        }else {
            return null;
        }
    }
}
