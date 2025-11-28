package com.finance.ed.educatie_financiara.mapper;

public interface Mapper <Entity,DTO>{

    DTO toDTO(Entity entity);
    Entity toEntity(DTO dto);

}
