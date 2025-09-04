package com.example.foodorder.selection;

import com.example.foodorder.model.Restaurant;
import org.springframework.stereotype.Component;

import java.util.Comparator;
import java.util.List;

@Component("HIGHEST_RATING")
public class HighestRatingSelectionStrategy implements SelectionStrategy {
    @Override
    public Restaurant choose(List<Candidate> candidates) {
        return candidates.stream().max(Comparator.comparing(c -> c.restaurant.getRating())).map(c -> c.restaurant).orElse(null);
    }
}
