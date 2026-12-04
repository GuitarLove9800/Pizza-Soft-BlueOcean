	// ==========================================
	// FUNCIONES Y SUBPROCESOS (Nombres corregidos)
	// ==========================================
	
	Funcion opcionMenu <- menuPrincipal
		Mostrar "====================================="
		Mostrar "Pizza Soft by BlueOcean - Menú"
		Mostrar "1. Registrar cliente"
		Mostrar "2. Realizar pedido"
		Mostrar "3. Salir"
		Mostrar "Seleccione una opcion:"
		Leer opcionMenu
FinFuncion

Funcion nombreCliente <- registrarCliente
	Mostrar "===== REGISTRO DE CLIENTE ====="
	Mostrar "Ingrese nombre:"
	Leer nombreCliente
FinFuncion

Funcion mostrarTamaños
	Mostrar "===== MENU DE PIZZAS ====="
	Mostrar "Tamaños:"
	Definir i Como Entero
	Para i <- 1 Hasta 6 Con Paso 1 Hacer
		Escribir i, ". ", nombreTamaño(i), " $", proporcionTamaño(i)
	FinPara
FinFuncion

Funcion tamañoProporcional <- proporcionTamaño(opcionT)
	Segun opcionT hacer
		Caso 1: tamañoProporcional <- 0.3265
		Caso 2: tamañoProporcional <- 0.51
		Caso 3: tamañoProporcional <- 0.7347
		Caso 4: tamañoProporcional <- 1
		Caso 5: tamañoProporcional <- 1.306	
		Caso 6: tamañoProporcional <- 2.0408
		De Otro Modo: tamañoProporcional <- 0
	FinSegun
FinFuncion

Funcion tipoTamaño <- nombreTamaño (opcionT)
	Segun opcionT hacer 
		Caso 1: tipoTamaño <- "Pizzeta (20cm diámetro)"
		Caso 2: tipoTamaño <- "Personal (25cm diámetro)"
		Caso 3: tipoTamaño <- "Pequeña (30cm diámetro)"
		Caso 4: tipoTamaño <- "Mediana (35cm diámetro)"
		Caso 5: tipoTamaño <- "Grande (40cm diámetro)"	
		Caso 6: tipoTamaño <- "Jumbo (50cm diámetro)"
		De Otro Modo: tipoTamaño <- ""
	FinSegun
FinFuncion

Funcion cantidadP <- pedirCantidadPizza
	Mostrar "¿Cuántas pizzas?"
	Leer cantidadP
	Mientras cantidadP <= 0 Hacer
		Mostrar "Debe ser al menos 1. Intenta de nuevo:"
		Leer cantidadP
	FinMientras
FinFuncion

Funcion mostrarSabor
	Mostrar "Sabores de Pizza:"
	Definir i Como Entero
	Para i <- 1 Hasta 7 Con Paso 1 Hacer
		Escribir i, ". ", nombreSabor(i), " $", saborPrecio(i)
	FinPara
FinFuncion

Funcion precioSabor <- saborPrecio (opcionS)
	Segun opcionS hacer
		Caso 1: precioSabor <- 100
		Caso 2: precioSabor <- 149
		Caso 3: precioSabor <- 133
		Caso 4: precioSabor <- 125
		Caso 5: precioSabor <- 139
		Caso 6: precioSabor <- 146
		Caso 7: precioSabor <- 149
		De Otro Modo: precioSabor <- 0
	FinSegun
FinFuncion

Funcion sabor <- nombreSabor (opcionS)
	Segun opcionS hacer
		Caso 1: sabor <- "Pepperoni"
		Caso 2: sabor <- "Hawaiana"
		Caso 3: sabor <- "Al pastor"
		Caso 4: sabor <- "Cuatro quesos"
		Caso 5: sabor <- "Mexicana"
		Caso 6: sabor <- "BBQ Chicken"
		Caso 7: sabor <- "Especial de la Casa"
		De Otro Modo: sabor <- ""
	FinSegun
FinFuncion

Funcion mostrarBebidas
	Mostrar "Bebidas:"
	Definir i Como Entero
	Para i <- 1 Hasta 3 Con Paso 1 Hacer
		Escribir i, ". ", nombreBebida(i)
	FinPara
FinFuncion

Funcion saborBebida <- nombreBebida(opcionB)
	Segun opcionB hacer
		Caso 1: saborBebida <- "De sabor"
		Caso 2: saborBebida <- "Coca Cola"
		Caso 3: saborBebida <- "Agua"
		De Otro Modo: saborBebida <- "No disponible"
	FinSegun
FinFuncion

Funcion mostrarTamañoBebida
	Mostrar "Tamaños de bebida:"
	Definir i Como Entero
	Para i <- 1 Hasta 2 Con Paso 1 Hacer
		Escribir i, ". ", tipodeBebida(i), " $", valorBebida(i)
	FinPara
FinFuncion

Funcion precioBebida <- valorBebida (opcionV)
	Segun opcionV hacer
		Caso 1: precioBebida <- 12
		Caso 2: precioBebida <- 40
		De Otro Modo: precioBebida <- 0
	FinSegun
FinFuncion

Funcion tipoBebida <- tipodeBebida(opcionV)
	Segun opcionV hacer
		Caso 1: tipoBebida <- "600ml"
		Caso 2: tipoBebida <- "2L"
		De Otro Modo: tipoBebida <- "N/A"
	FinSegun
FinFuncion

Funcion cantidadB <- pedirCantidadBebida
	Mostrar "¿Cuantas bebidas?"
	Leer cantidadB
FinFuncion

Funcion mostrarExtras
	Mostrar "Extras:"
	Definir i Como Entero
	Para i <- 1 Hasta 2 Con Paso 1 Hacer
		Escribir i, ". ", nombreExtras(i), " $", valorExtra(i)
	FinPara
FinFuncion

Funcion saborExtras <- nombreExtras(opcionE)
	Segun opcionE hacer
		Caso 1: saborExtras <- "Pan de ajo"
		Caso 2: saborExtras <- "Dedos de queso"
		De Otro Modo: saborExtras <- "No disponible"
	FinSegun
FinFuncion

Funcion precioExtras <- valorExtra(opcionE)
	Segun opcionE hacer
		Caso 1: precioExtras <- 31
		Caso 2: precioExtras <- 39
		De Otro Modo: precioExtras <- 0
	FinSegun
FinFuncion

Funcion cantidadE <- pedirCantidadExtras
	Mostrar "¿Cuantos extras?"
	Leer cantidadE
FinFuncion

Funcion precioP <- calcularPrecioPizza(precioSabor, tamañoProporcional)
	precioP <- precioSabor * tamañoProporcional
FinFuncion

Funcion subPizzas <- calcularSubtotalPizzas(cantidadPizzas, precioPizza)
	subPizzas <- cantidadPizzas * precioPizza
FinFuncion

Funcion subExtrasBebidas <- calcularSubtotalExtrasBebidas(cantidadBebidas, precioBebida, cantidadExtras, precioExtra)
	subExtrasBebidas <- (cantidadBebidas * precioBebida) + (cantidadExtras * precioExtra)
FinFuncion

Funcion sub <- calcularSubtotal(subtotalPizzas, subtotalExtrasBebidas)
	sub <- subtotalPizzas + subtotalExtrasBebidas
FinFuncion

Funcion montoDescuento <- calcularDescuento(cantidadPizzas, subtotalPizzas)
	Definir PORCENTAJE_DESCUENTO Como Real
	PORCENTAJE_DESCUENTO <- 0.20
	Si cantidadPizzas >= 2 Entonces
		montoDescuento <- subtotalPizzas * PORCENTAJE_DESCUENTO
	SiNo
		montoDescuento <- 0
	FinSi
FinFuncion

Funcion ivaMonto <- calcularIVA(subtotalGeneral, descuento)
	Definir PORCENTAJE_IVA Como Real
	PORCENTAJE_IVA <- 0.16
	ivaMonto <- (subtotalGeneral - descuento) * PORCENTAJE_IVA
FinFuncion

Funcion total <- calcularTotal(subtotalGeneral, descuento, iva)
	total <- (subtotalGeneral - descuento) + iva
FinFuncion

// --- TICKET MODULARIZADO EN 3 SUBPROCESOS ---

SubProceso imprimirEncabezado(nombreCliente)
	Definir clienteFinal Como Cadena
	Si nombreCliente == "" Entonces
		clienteFinal <- "Mostrador"
	SiNo
		clienteFinal <- nombreCliente
	FinSi
	
	Mostrar "====================================="
	Mostrar "  TICKET DE VENTA - PIZZA SOFT       "
	Mostrar "====================================="
	Mostrar "Cliente: ", clienteFinal
	Mostrar "-------------------------------------"
	Mostrar "DETALLE DE CONSUMO:"
FinSubProceso

SubProceso imprimirDetalle(cantidad, descripcion, precioUnitario)
	Definir importe Como Real
	Si cantidad > 0 Entonces
		importe <- cantidad * precioUnitario
		Mostrar " * ", descripcion
		Mostrar "   Cant: ", cantidad, " | P.Unit: $", precioUnitario, " | Importe: $", importe
	FinSi
FinSubProceso

SubProceso imprimirTotales(subtotalPizzas, subtotalExtrasBebidas, descuento, iva, total)
	Definir subtotalGeneral Como Real
	subtotalGeneral <- subtotalPizzas + subtotalExtrasBebidas
	
	Mostrar "-------------------------------------"
	Mostrar "Subtotal Pizzas:         $", subtotalPizzas
	Mostrar "Subtotal Bebidas/Extras: $", subtotalExtrasBebidas
	Mostrar "Subtotal General:        $", subtotalGeneral
	Mostrar "Descuento (20% Pizzas): -$", descuento
	Mostrar "IVA (16%):               $", iva
	Mostrar "====================================="
	Mostrar "TOTAL A PAGAR:           $", total
	Mostrar "====================================="
FinSubProceso


// ==========================================
// ALGORITMO PRINCIPAL
// ==========================================
Algoritmo Pizzeria
	Definir cantidadPizza, agregarBebida, tamañoBebida, cantidadBebida, agregarExtras, cantidadExtras como Entero
	Definir nombre, tipoTamaño, sabor, saborBebida, tipoBebida, saborExtras como Cadena
	Definir tamañoProporcional, precioSabor, precioP, precioBebida, precioExtras, sub, subPizzas, subExtrasBebidas, montoDescuento, ivaMonto, total como Real
	
	nombre <- ""
	agregarBebida <- 0
	cantidadBebida <- 0
	precioBebida <- 0
	saborBebida <- "Ninguna"
	tipoBebida <- "Ninguno"
	
	agregarExtras <- 0
	cantidadExtras <- 0
	precioExtras <- 0
	saborExtras <- "Ninguno"
	
	Repetir
		opcionMenu <- menuPrincipal
		Segun opcionMenu
			Caso 1:
				nombre <- registrarCliente
				
			Caso 2: 
				mostrarTamaños
				Leer opcionT
				tamañoProporcional <- proporcionTamaño(opcionT)
				tipoTamaño <- nombreTamaño (opcionT)
				cantidadPizza <- pedirCantidadPizza
				
				mostrarSabor
				Leer opcionS
				precioSabor <- saborPrecio (opcionS)
				sabor <- nombreSabor (opcionS)
				
				Mostrar "¿Desea agregar bebidas? (Escriba 1 para Sí, otro número para No):"
				Leer agregarBebida
				Si (agregarBebida == 1) Entonces
					mostrarBebidas
					Leer opcionB
					saborBebida <- nombreBebida(opcionB)
					mostrarTamañoBebida
					Leer opcionV
					precioBebida <- valorBebida (tamañoV)
					tipoBebida <- tipodeBebida(tamañoV)
					cantidadBebida <- pedirCantidadBebida
				FinSi
				
				Mostrar "¿Desea agregar extras? (Escriba 1 para Sí, otro número para No):"
				Leer agregarExtras
				Si (agregarExtras == 1) Entonces
					mostrarExtras
					Leer opcionE
					saborExtras <- nombreExtras(opcionE)
					precioExtras <- valorExtra(opcionE)
					cantidadExtras <- pedirCantidadExtras
				FinSi
				
				// 1. Cálculos modularizados
				precioP <- calcularPrecioPizza(precioSabor, tamañoProporcional)
				subPizzas <- calcularSubtotalPizzas(cantidadPizza, precioP)
				subExtrasBebidas <- calcularSubtotalExtrasBebidas(cantidadBebida, precioBebida, cantidadExtras, precioExtras)
				sub <- calcularSubtotal(subPizzas, subExtrasBebidas)
				
				montoDescuento <- calcularDescuento(cantidadPizza, subPizzas)
				ivaMonto <- calcularIVA(sub, montoDescuento)
				total <- calcularTotal(sub, montoDescuento, ivaMonto)
				
				// 2. Impresión del Ticket dividido en 3 subprocesos
				imprimirEncabezado(nombre)
				imprimirDetalle(cantidadPizza, "Pizza " + sabor + " " + tipoTamaño, precioP)
				
				Si agregarBebida == 1 Entonces
					imprimirDetalle(cantidadBebida, "Bebida " + saborBebida + " (" + tipoBebida + ")", precioBebida)
				FinSi
				
				Si agregarExtras == 1 Entonces
					imprimirDetalle(cantidadExtras, "Extra " + saborExtras, precioExtras)
				FinSi
				
				imprimirTotales(subPizzas, subExtrasBebidas, montoDescuento, ivaMonto, total)
				
			Caso 3: 
				Mostrar "¡Gracias por usar el sistema de Pizza Soft!"
				
			De Otro Modo: 
				Mostrar "Opción no válida, intente de nuevo."
		FinSegun
Hasta Que opcionMenu == 3
FinAlgoritmo