package com.example.foodorder.selection;

import com.example.foodorder.model.Restaurant;
import org.springframework.stereotype.Component;

import java.util.Comparator;
import java.util.List;

@Component("LOWEST_COST")
public class LowestCostSelectionStrategy implements SelectionStrategy {
    @Override
    public Restaurant choose(List<Candidate> candidates) {
        return candidates.stream().min(Comparator.comparing(c -> c.total)).map(c -> c.restaurant).orElse(null);
    }
}
