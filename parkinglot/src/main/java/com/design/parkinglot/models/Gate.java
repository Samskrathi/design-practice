package com.design.parkinglot.models;

import lombok.experimental.SuperBuilder;

@SuperBuilder
public abstract class Gate {
    private Long gateId;
    private Long operatorId;

}
