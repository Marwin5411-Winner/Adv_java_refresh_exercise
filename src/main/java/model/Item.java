package model;

import java.util.UUID;

public interface Item {
    UUID getId();
    String getName();
    double getPrice();
    String getDescription();
}