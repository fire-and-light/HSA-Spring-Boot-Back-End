package com.example.demo.services;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Random;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.example.demo.models.Card;
import com.example.demo.repositories.CardRepository;

@Service
public class CardService {
    private CardRepository cr;

    public CardService(CardRepository cr) {
        super();
        this.cr = cr;
    }

    @Transactional
    public String issueCard(String email, String name) {
        Card card = new Card(email, name, this.generateRandom16DigitNumber(), this.generateRandom3DigitNumber(), this.generateDateFiveYearsFromNow());
        this.cr.save(card);
        return "New card activated";
    }
    
    private String generateRandom16DigitNumber() {
        Random random = new Random();
        long min = 1_000_000_000_000_000L;
        long max = 9_999_999_999_999_999L;
        long randomNumber = min + (long)(random.nextDouble() * (max - min + 1));
        return String.format("%016d", randomNumber);
    }

    private String generateRandom3DigitNumber() {
        Random random = new Random();
        int randomNumber = random.nextInt(900) + 100;
        return String.valueOf(randomNumber);
    }

    private String generateDateFiveYearsFromNow() {
        LocalDate currentDate = LocalDate.now();
        LocalDate fiveYearsFromNow = currentDate.plusYears(5);
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        return fiveYearsFromNow.format(formatter);
    }
}