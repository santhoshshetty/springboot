package com.eazybytes.cards.service.impl;

import com.eazybytes.cards.constants.CardsConstants;
import com.eazybytes.cards.dto.CardsDto;
import com.eazybytes.cards.entity.Cards;
import com.eazybytes.cards.exception.CardsAlreadyExistsException;
import com.eazybytes.cards.exception.ResourceNotFoundException;
import com.eazybytes.cards.mapper.CardsMapper;
import com.eazybytes.cards.repository.CardsRepository;
import com.eazybytes.cards.service.ICardsService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.Random;

@Service
@AllArgsConstructor
public class CardsServiceImpl implements ICardsService {

    private CardsRepository cardsRepository;

    @Override
    public void createCard(String mobileNumber) {
        Optional<Cards> cards=cardsRepository.findByMobileNumber(mobileNumber);
        if(cards.isPresent())
            throw new CardsAlreadyExistsException("Cards With Mobile Number exists: "+mobileNumber);
        cardsRepository.save(createdCard(mobileNumber));
    }

    public Cards createdCard(String mobileNumber){
        Cards cards=new Cards();
        long cardNumber=100000000L+new Random().nextInt(900000000);
        cards.setCardNumber(cardNumber);
        cards.setMobileNumber(mobileNumber);
        cards.setCardType(CardsConstants.CREDIT_CARD);
        cards.setTotalLimit(CardsConstants.NEW_CARD_LIMIT);
        cards.setAmountUsed(0);
        cards.setAvailableAmount(CardsConstants.NEW_CARD_LIMIT);
        return cards;
    }

    @Override
    public CardsDto getCard(String mobileNumber) {
        Cards cards=cardsRepository.findByMobileNumber(mobileNumber).orElseThrow(
                ()->new ResourceNotFoundException("Cards","Mobile Number", mobileNumber)
        );
        return CardsMapper.mapToCardsDto(cards,new CardsDto());
    }

    @Override
    public boolean updateCard(CardsDto cardsDto) {
        Cards cards=cardsRepository.findByMobileNumber(cardsDto.getMobileNumber())
                .orElseThrow(()-> new ResourceNotFoundException("Cards","Mobile Number", cardsDto.getMobileNumber()));
        cardsRepository.save(CardsMapper.mapToCards(cardsDto, cards));
        return true;
    }

    @Override
    public boolean deleteCard(String mobileNumber) {
        Cards cards=cardsRepository.findByMobileNumber(mobileNumber)
                .orElseThrow(()-> new ResourceNotFoundException("Cards","Mobile Number", mobileNumber));
        cardsRepository.deleteById(cards.getCardId());
        return true;
    }

}
