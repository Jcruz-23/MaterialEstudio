---
tags:
  - requerimentos/ejercicios
  - requerimentos/casos_de_uso
concepto_clave: "Ejercicios de ingeniería de requerimientos"
tipo: caso_uso
dependencias: ["[[Definiciones]]"]
aplicaciones: []
referencia_bibliografica_especifica: ""
dificultad: media
estado: pendiente
---

Ejercicio 12

![[Requerimentos/ESPECIFICACIONES DE DOMINIO ADICIONALES PARA INGENIERÍA DE REQUERIMIENTOS.pdf#page=1&rect=55,180,534,622|ESPECIFICACIONES DE DOMINIO ADICIONALES PARA INGENIERÍA DE REQUERIMIENTOS, p.1]]

Clases:
Persona, Dueño, Mascota, Turno, Empleado, Veterinario, Recepcionista, Registro, Tratamiento (Encapsula estudios complementarios y dar de alta), Ficha, Vacuna, Recordatorio, Factura, Reporte y Estadistica.

-Persona es padre de Dueño y Empleado.
-Empleado es padre de Veterinario y Recepcionista.


![[Requerimentos/ESPECIFICACIONES DE DOMINIO ADICIONALES PARA INGENIERÍA DE REQUERIMIENTOS.pdf#page=1&rect=60,57,540,146|ESPECIFICACIONES DE DOMINIO ADICIONALES PARA INGENIERÍA DE REQUERIMIENTOS, p.1]]
![[Requerimentos/ESPECIFICACIONES DE DOMINIO ADICIONALES PARA INGENIERÍA DE REQUERIMIENTOS.pdf#page=2&rect=54,423,533,793|ESPECIFICACIONES DE DOMINIO ADICIONALES PARA INGENIERÍA DE REQUERIMIENTOS, p.2]]
clases:
Prestamo, Libro, Revista, Tesis, Estudiante, Docente, Investigador, Usuario,Item, Bibliotecario, Sancion, ReservaLibro, ReservaSala, Sala, Reporte, 

-Item es padre de Libro, Revista y Tesis.
-Usuario es padre de Estudiante, Docente e Investigador

![[Requerimentos/ESPECIFICACIONES DE DOMINIO ADICIONALES PARA INGENIERÍA DE REQUERIMIENTOS.pdf#page=2&rect=55,59,549,394|ESPECIFICACIONES DE DOMINIO ADICIONALES PARA INGENIERÍA DE REQUERIMIENTOS, p.2]]
![[Requerimentos/ESPECIFICACIONES DE DOMINIO ADICIONALES PARA INGENIERÍA DE REQUERIMIENTOS.pdf#page=3&rect=58,675,552,781|ESPECIFICACIONES DE DOMINIO ADICIONALES PARA INGENIERÍA DE REQUERIMIENTOS, p.3]]
Clases: 
Cliente, Restaurante, Repartidor, Persona, Pedido, Menu, Plato, Bebida, Medio de pago, Ruta, Calificacion, Comentario, Liquidacion 
 
-Persona es padre de Repartidor y Cliente.

UC:
-IniciarSesion(Usuario)
-Registrarse(Usuario)
-IngresarPlato(Restaurante)
-ArmarPedido(Cliente)
-RealizarPedido(Restaurante)
-BuscarRepartidor(Restaurante)
-EntregarPedido(Repartidor)
-GenerarRuta(Repartidor)
-Actualizar Estado(Repartidor)
-CancelarPedido(Cliente)
-Calificar(Cliente)
-CalcularLiquidaciones(Sistema)



![[Requerimentos/ESPECIFICACIONES DE DOMINIO ADICIONALES PARA INGENIERÍA DE REQUERIMIENTOS.pdf#page=3&rect=51,244,546,651|ESPECIFICACIONES DE DOMINIO ADICIONALES PARA INGENIERÍA DE REQUERIMIENTOS, p.3]]
Clases: 
	Vehiculo, Cliente, Recepcionista, Mecanico, Presupuesto, OrdenDeTrabajo, Tarea, Adicional, Stock, Repuesto, SolicitudCompra, Factura, Detalle, Persona. 

UC:

-RegistrarDatos(Recepcionista)
-CargarPresupuesto(Mecanico)
-EnviarPresupuesto(Mecanico)
-ActualizarTarea(Mecanico)
-CargarPresupuestoAdicional(Mecanico)
-EnviarPresupuestoAdicional(Mecanico)
-BuscarRepuesto(Mecanico)
-CargarDetalle(Mecanico)
-NotificarCliente(Sistema)
-EnviarFactura(Sistema)
-EnviarDetalle(Sistema)


![[Requerimentos/ESPECIFICACIONES DE DOMINIO ADICIONALES PARA INGENIERÍA DE REQUERIMIENTOS.pdf#page=3&rect=50,78,540,213|ESPECIFICACIONES DE DOMINIO ADICIONALES PARA INGENIERÍA DE REQUERIMIENTOS, p.3]]
![[Requerimentos/ESPECIFICACIONES DE DOMINIO ADICIONALES PARA INGENIERÍA DE REQUERIMIENTOS.pdf#page=4&rect=60,465,529,777|ESPECIFICACIONES DE DOMINIO ADICIONALES PARA INGENIERÍA DE REQUERIMIENTOS, p.4]]
Clases:
Evento, Productor, UbicacionNumerada, Sector, Usuario, Reserva, Entrada, PersonalControl, Pago, Marketplace, Reporte, Liquidacion.

UC:
-CargarEvento(Productor)
-Registrarse(Usuario)
-IniciarSesion(Usuario)
-ComprarEntrada(Usuario)
-EfectuarPago(Usuario)
-ElegirSector(Usuario)
-ReservarEntrada(Sistema)
-CancelarEvento(Productor)
-DevolverDinero(Productor)
-PublicarEntrada(Usuario)
-EnviarReporte(Sistema)
-EnviarLiquidacion(Sistema)




