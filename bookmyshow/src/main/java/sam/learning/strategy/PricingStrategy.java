package sam.learning.strategy;

import sam.learning.model.Booking;

public interface PricingStrategy {

    public Double calculatePrice(Booking booking);
}
