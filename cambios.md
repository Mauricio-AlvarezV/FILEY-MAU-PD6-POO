
Que cambios hice?

Agregué dos nuevas funcionalidades al módulo de gestión de pagos:

1- La lista de editoriales que han saldado el pago de su reservación

Se implementó una consulta SQL que agrupa los pagos por reservación y calcula el monto total pagado. Posteriormente, se compara esta cantidad con el costo total de la reservación para identificar cuáles ya fueron liquidadas.

2- la lista de pagos pendientes para cubrir la reservación

Implementé la consulta que obtiene el costo total de cada reservación, que suma los pagos registrados y calcula el saldo pendiente mediante la resta del total pagado al costo de la reservación. También tiene en cuenta las reservaciones que todavía no tienen pagos registrados.


En PagoDAO agregué los dos metodos en pagoDA0- 
En PagoController agregué los metodos para consultar  los resultados de los métodos que agregué en pagoDAO
Incorporé al menú de gestión de pagos para que se pueda consultar desde ahí