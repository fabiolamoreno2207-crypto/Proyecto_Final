package edu.unam.practica_uno.system.mapping;


import edu.unam.practica_uno.auth.dto.UserInfoDTO;
import edu.unam.practica_uno.auth.dto.UserInfoRoleDTO;
import edu.unam.practica_uno.auth.model.UserInfo;
import edu.unam.practica_uno.auth.model.UserInfoRole;
import edu.unam.practica_uno.system.model.dto.cliente.ClienteDTO;
import edu.unam.practica_uno.system.model.dto.parte.ParteDTO;
import edu.unam.practica_uno.system.model.dto.producto.AsignacionParteDTO;
import edu.unam.practica_uno.system.model.dto.producto.ProductoDTO;
import edu.unam.practica_uno.system.model.dto.productoparte.ProductoParteDTO;
import edu.unam.practica_uno.system.model.dto.ticket.TicketDTO;
import edu.unam.practica_uno.system.model.entity.*;

public class Mapper {
    //Producto a ProductoDTO
    public static ProductoDTO toProductoDTO(Producto producto){
        if(producto == null) return null;
        return ProductoDTO.builder()
                .id_producto(producto.getId_producto())
                .sku(producto.getSku())
                .nombre(producto.getNombre())
                .serie(producto.getSerie())
                .ubicacion(producto.getUbicacion())
                .build();
    }
    //ProductoDTO a Producto
    public static Producto toProducto(ProductoDTO productoDTO){
        if(productoDTO == null) return null;
        return Producto.builder()
                .id_producto(productoDTO.getId_producto())
                .sku(productoDTO.getSku())
                .nombre(productoDTO.getNombre())
                .serie(productoDTO.getSerie())
                .ubicacion(productoDTO.getUbicacion())
                .build();
    }


    // Parte a ParteDTO
    public static ParteDTO toParteDTO(Parte parte) {
        if (parte == null) return null;
        return ParteDTO.builder()
                .id_parte(parte.getId_parte())
                .sku(parte.getSku())
                .descripcion(parte.getDescripcion())
                .ubicacion(parte.getUbicacion())
                .stock(parte.getStock())
                .build();
    }

    // ParteDTO a Parte
    public static Parte toParte(ParteDTO parteDTO) {
        if (parteDTO == null) return null;
        return Parte.builder()
                .id_parte(parteDTO.getId_parte())
                .sku(parteDTO.getSku())
                .descripcion(parteDTO.getDescripcion())
                .ubicacion(parteDTO.getUbicacion())
                .stock(parteDTO.getStock())
                .build();
    }
    //Cliente a ClienteDTO
    public static ClienteDTO toClienteDTO(Cliente cliente){
        if(cliente==null){
            return null;
        }
        return ClienteDTO.builder()
                .id_cliente(cliente.getId_cliente())
                .nombre(cliente.getNombre())
                .email(cliente.getEmail())
                .telefono(cliente.getTelefono())
                .build();

    }
    //ClienteDTO a Cliente
    public static Cliente toCliente(ClienteDTO clienteDTO){
        if(clienteDTO==null){
            return null;
        }
        return Cliente.builder()
                .id_cliente(clienteDTO.getId_cliente())
                .nombre(clienteDTO.getNombre())
                .email(clienteDTO.getEmail())
                .telefono(clienteDTO.getTelefono())
                .build();

    }

    public static UserInfoDTO toUserInfoDTO(UserInfo entity) {
        if (entity == null) {
            return null;
        }
        return UserInfoDTO.builder()
                .useId(entity.getUseId())
                .useName(entity.getUseName())
                .useEmail(entity.getUseEmail())
                .usePasswd(entity.getUsePasswd())
                .role(entity.getRole() != null
                        ? toUserInfoRoleDTO(entity.getRole())
                        : null)
                .build();
    }

    // DTO → Entidad
    public static UserInfo toUserInfo(UserInfoDTO dto) {
        if (dto == null) {
            return null;
        }
        return UserInfo.builder()
                .useId(dto.getUseId())
                .useName(dto.getUseName())
                .useEmail(dto.getUseEmail())
                .usePasswd(dto.getUsePasswd())
                .role(dto.getRole() != null
                        ? toUserInfoRole(dto.getRole())
                        : null)
                .build();
    }

    // Role → RoleDTO
    public static UserInfoRoleDTO toUserInfoRoleDTO(UserInfoRole role) {
        if (role == null) {
            return null;
        }
        return UserInfoRoleDTO.builder()
                .usrId(role.getUsrId())
                .usrRoleName(role.getUsrRoleName())
                .build();
    }

    // RoleDTO → Role
    public static UserInfoRole toUserInfoRole(UserInfoRoleDTO dto) {
        if (dto == null) {
            return null;
        }
        return UserInfoRole.builder()
                .usrId(dto.getUsrId())
                .usrRoleName(dto.getUsrRoleName())
                .build();
    }



    public static ProductoParteDTO toProductoParteDTO(ProductoParte productoParte) {
        if (productoParte == null) {
            return null;
        }
        return ProductoParteDTO.builder()
                .productoNombre(productoParte.getProducto().getNombre())
                .cantidad(String.valueOf(productoParte.getCantidad()))
                .build();
    }

    public static AsignacionParteDTO toAsignacionParteDTO(ProductoParte productoParte){
        if(productoParte == null){
            return null;
        }
        return AsignacionParteDTO.builder()
                .id_asignacion(productoParte.getId_detalle())
                .id_producto(productoParte.getProducto().getId_producto())
                .id_parte(productoParte.getParte().getId_parte())
                .cantidad(productoParte.getCantidad())
                .build();
    }
    //Ticket a TicketDTO
    public static TicketDTO toTicketDTO(Ticket venta){
        if(venta==null){
            return null;
        }
        return TicketDTO.builder()
                .id_ticket(venta.getId_ticket())
                .cliente(venta.getCliente().getId_cliente())
                .fecha(venta.getFecha())
                .build();
    }


}
