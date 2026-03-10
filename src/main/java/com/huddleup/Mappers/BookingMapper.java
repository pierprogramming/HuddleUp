package com.huddleup.Mappers;

import com.huddleup.Model.CreateBookingRequest;
import com.huddleup.Model.dtos.CreateBookingRequestDto;
import com.huddleup.Model.dtos.CreateBookingResponseDto;
import com.huddleup.Model.entities.Booking;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedSourcePolicy = ReportingPolicy.IGNORE)
public interface BookingMapper {

    CreateBookingRequest fromDto(CreateBookingRequestDto dto);
    CreateBookingResponseDto toDto(Booking booking);
}
