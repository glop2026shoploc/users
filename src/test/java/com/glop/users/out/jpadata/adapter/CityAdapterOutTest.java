package com.glop.users.out.jpadata.adapter;

import com.glop.users.domain.model.address.CityModel;
import com.glop.users.out.jpadata.entity.CityEntity;
import com.glop.users.out.jpadata.mapper.CityMapper;
import com.glop.users.out.jpadata.repository.CityRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;
import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CityAdapterOutTest {
    private static final UUID CITY_ID = UUID.randomUUID();

    @Mock
    private CityRepository cityRepository;
    @Mock
    private CityMapper cityMapper;
    @InjectMocks
    private CityAdapterOut adapter;

    @Test
    void testFindByIdShouldMapCityWhenFound() {
        CityEntity entity = new CityEntity();
        CityModel expected = CityModel.builder().id(CITY_ID).name("Lille").build();
        when(cityRepository.findById(CITY_ID)).thenReturn(Optional.of(entity));
        when(cityMapper.toCityModel(entity)).thenReturn(expected);

        assertThat(adapter.findById(CITY_ID)).contains(expected);
    }

    @Test
    void testFindByIdShouldReturnEmptyWhenCityIsUnknown() {
        when(cityRepository.findById(CITY_ID)).thenReturn(Optional.empty());

        assertThat(adapter.findById(CITY_ID)).isEmpty();
        verify(cityMapper, never()).toCityModel(any());
    }
}
