package com.example.test.mapper;

import com.example.test.dto.response.BrandResponse;
import com.example.test.model.Brand;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface BrandMapper {

    @Mapping(target = "logo_url", expression = "java(buildLogoURL(brand))")
    BrandResponse toBrandResponse(Brand brand);

    default String buildLogoURL(Brand brand){

        return  "https://shopiot-files.s3.ap-southeast-1.amazonaws.com/brand-logo/"
                + brand.getId() + "/" + brand.getLogo();
    }
}
