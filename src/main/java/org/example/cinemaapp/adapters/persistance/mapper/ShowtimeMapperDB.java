package org.example.cinemaapp.adapters.persistance.mapper;

import org.example.cinemaapp.adapters.persistance.dao.ShowtimeDao;
import org.example.cinemaapp.core.domain.entity.Showtime;
import org.example.cinemaapp.core.domain.value.Money;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.Named;
import org.mapstruct.factory.Mappers;

import java.math.BigDecimal;
import java.util.Currency;
import java.util.List;

@Mapper(uses = {MovieMapperDB.class, AuditoriumMapperDB.class})
public interface ShowtimeMapperDB {

    ShowtimeMapperDB INSTANCE = Mappers.getMapper(ShowtimeMapperDB.class);

    @Named("mapPriceToCurrency")
    default String mapPriceToCurrency(Money price) {
        if (price == null || price.getCurrency() == null) {
            return null;
        }
        return price.getCurrency().getCurrencyCode();
    }

    @Named("mapPriceToValue")
    default BigDecimal mapPriceToValue(Money price) {
        if (price == null) {
            return null;
        }
        return price.getAmount();
    }

    @Mapping(target = "price", source = "price", qualifiedByName = "mapPriceToValue")
    @Mapping(target = "currency", source = "price", qualifiedByName = "mapPriceToCurrency")
    ShowtimeDao showtimeToShowtimeDao(Showtime showtime);

    @Named("mapToMoney")
    default Money mapToMoney(ShowtimeDao showtimeDao) {
        if (showtimeDao == null || showtimeDao.getPrice() == null || showtimeDao.getCurrency() == null) {
            return null;
        }
        return new Money(showtimeDao.getPrice(), Currency.getInstance(showtimeDao.getCurrency()));
    }

    @Mapping(target = "price", source = ".", qualifiedByName = "mapToMoney")
    @Mapping(source = "price", target = ".", ignore = true)
    @Mapping(source = "currency", target = ".", ignore = true)
    Showtime showtimeDaoToShowtime(ShowtimeDao showtimeDao);

    List<ShowtimeDao> showtimeListToShowtimeDaoList(List<Showtime> showtimeList);

    List<Showtime> showtimeDaoListToShowtimeList(List<ShowtimeDao> showtimeDaoList);
}
