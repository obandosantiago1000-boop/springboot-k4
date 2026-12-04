package com.santyago.projectsanty.mapper;

import com.santyago.projectsanty.dto.request.VentaRequestDto;
import com.santyago.projectsanty.dto.response.VentaResponseDto;
import com.santyago.projectsanty.model.Venta;
import org.springframework.stereotype.Component;
@Component
public class VentaMapper {


        public Venta dtoToEntity(VentaRequestDto dto) {
            if (dto == null) return null;
            Venta v = new Venta();
            v.setTotal(dto.total());
            v.setCliente(dto.cliente());
            v.setVueltos(dto.vueltos());
            return v;
        }




        public VentaResponseDto entityToDto(Venta venta) {
            if (venta == null) return null;
            return new VentaResponseDto(venta.getId(),
                    venta.getTotal(),venta.getCliente(),venta.getVueltos());
        }

        public void updateEntityFromDto(VentaRequestDto dto,Venta v) {
            if (dto == null || v == null) return;
            v.setTotal(dto.total());
            v.setCliente(dto.cliente());
            v.setVueltos(dto.vueltos());
        }
    }
