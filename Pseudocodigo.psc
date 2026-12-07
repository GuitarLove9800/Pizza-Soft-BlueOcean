// ==========================================
// FUNCIONES Y SUBPROCESOS (Integración Fase 2)
// ==========================================

SubProceso mostrarBienvenida
	Escribir "============================================================"
	Escribir "               ____  _              ____         __ _       "
	Escribir "              |  _ \(_)__________ _/ ___|  ___  / _| |_     "
	Escribir "              | |_) | |_  /_  / _` \___ \ / _ \| |_| __|    "
	Escribir "              |  __/| |/ / / / (_| |___) | (_) |  _| |_     "
	Escribir "              |_|   |_/__/___\__,_|____/ \___/|_|  \__|     "
	Escribir "============================================================"
	Escribir "           ¡BIENVENIDO A PIZZA SOFT BY BLUEOCEAN!           "
	Escribir ""
FinSubProceso

Funcion valor <- leerEntero(minimo, maximo)
	Definir valor Como Entero
	Repetir
		Leer valor
		Si valor < minimo O valor > maximo Entonces
			Mostrar "Entrada inválida. Ingrese un número entre ", minimo, " y ", maximo, ":"
		FinSi
	Hasta Que valor >= minimo Y valor <= maximo
FinFuncion

Funcion resp <- iniciarSistema
	Definir resp Como Entero
	Escribir "¿Desea iniciar el sistema de ventas? (1 para Sí, 2 para No): "
	resp <- leerEntero(1, 2)
FinFuncion

Funcion opcionMenu <- menuPrincipal
	Definir opcionMenu Como Entero
	Mostrar "====================================="
	Mostrar "Pizza Soft by BlueOcean - Menú"
	Mostrar "1. Registrar Cliente"
	Mostrar "2. Realizar Pedido"
	Mostrar "3. Consultar Pedidos"
	Mostrar "4. Buscar Pedido por Cliente"
	Mostrar "5. Ordenar Pedidos por Total"
	Mostrar "6. Salir"
	Mostrar "Seleccione una opción:"
	opcionMenu <- leerEntero(1, 6)
FinFuncion

Funcion nombreCliente <- registrarCliente
	Definir nombreCliente, letrasValidas, letra Como Cadena
	Definir i, j Como Entero
	Definir esValido, encontrada, tieneLetra Como Logico
	letrasValidas <- "abcdefghijklmnñopqrstuvwxyzABCDEFGHIJKLMNÑOPQRSTUVWXYZáéíóúÁÉÍÓÚ "
	Escribir "===== REGISTRO DE CLIENTE ====="
	Repetir
		Escribir Sin Saltar "Ingrese nombre: "
		Leer nombreCliente
		esValido <- Verdadero
		tieneLetra <- Falso
		Si Longitud(nombreCliente) = 0 Entonces
			esValido <- Falso
		SiNo
			Para i <- 1 Hasta Longitud(nombreCliente) Hacer
				letra <- Subcadena(nombreCliente, i, i)
				Si letra <> " " Entonces
					tieneLetra <- Verdadero
				FinSi
				encontrada <- Falso
				Para j <- 1 Hasta Longitud(letrasValidas) Hacer
					Si letra = Subcadena(letrasValidas, j, j) Entonces
						encontrada <- Verdadero
					FinSi
				FinPara
				Si No encontrada Entonces
					esValido <- Falso
				FinSi
			FinPara
		FinSi
		Si No esValido O No tieneLetra Entonces
			Mostrar "Nombre inválido. Solo se permiten letras y espacios (sin números ni símbolos)."
		FinSi
	Hasta Que esValido Y tieneLetra
FinFuncion

Funcion telefono <- registrarTelefono
	Definir telefono Como Cadena
	Definir i Como Entero
	Definir esValido Como Logico
	Repetir
		Escribir "Ingrese número de teléfono (10 dígitos):"
		Leer telefono
		esValido <- Verdadero
		Si Longitud(telefono) <> 10 Entonces
			esValido <- Falso
		SiNo
			Para i <- 1 Hasta 10 Hacer
				Si Subcadena(telefono, i, i) < "0" O Subcadena(telefono, i, i) > "9" Entonces
					esValido <- Falso
				FinSi
			FinPara
		FinSi
		Si No esValido Entonces
			Mostrar "Número de teléfono inválido. Solo se permiten 10 números."
		FinSi
	Hasta Que esValido
FinFuncion

SubProceso mostrarTamanios
	Definir i Como Entero
	Mostrar "===== MENU DE PIZZAS ====="
	Mostrar "Tamaños:"
	Para i <- 1 Hasta 6 Con Paso 1 Hacer
		Escribir i, ". ", nombreTamanio(i), " (factor x", proporcionTamanio(i), ")"
	FinPara
FinSubProceso

Funcion tamanioProporcional <- proporcionTamanio(opcionT)
	Definir tamanioProporcional Como Real
	Segun opcionT Hacer
		Caso 1: tamanioProporcional <- 0.3265
		Caso 2: tamanioProporcional <- 0.51
		Caso 3: tamanioProporcional <- 0.7347
		Caso 4: tamanioProporcional <- 1
		Caso 5: tamanioProporcional <- 1.306
		Caso 6: tamanioProporcional <- 2.0408
		De Otro Modo: tamanioProporcional <- 0
	FinSegun
FinFuncion

Funcion tipoTamanio <- nombreTamanio(opcionT)
	Definir tipoTamanio Como Cadena
	Segun opcionT Hacer
		Caso 1: tipoTamanio <- "Pizzeta (20cm diámetro)"
		Caso 2: tipoTamanio <- "Personal (25cm diámetro)"
		Caso 3: tipoTamanio <- "Pequeña (30cm diámetro)"
		Caso 4: tipoTamanio <- "Mediana (35cm diámetro)"
		Caso 5: tipoTamanio <- "Grande (40cm diámetro)"
		Caso 6: tipoTamanio <- "Jumbo (50cm diámetro)"
		De Otro Modo: tipoTamanio <- ""
	FinSegun
FinFuncion

Funcion cantidadP <- pedirCantidadPizza
	Definir cantidadP Como Entero
	Mostrar "¿Cuántas pizzas?"
	cantidadP <- leerEntero(1, 999)
FinFuncion

SubProceso mostrarSabor
	Definir i Como Entero
	Mostrar "Sabores de Pizza (precio base Mediana):"
	Para i <- 1 Hasta 7 Con Paso 1 Hacer
		Escribir i, ". ", nombreSabor(i), " - $", saborPrecio(i)
	FinPara
FinSubProceso

Funcion precioSabor <- saborPrecio(opcionS)
	Definir precioSabor Como Real
	Segun opcionS Hacer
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

Funcion sabor <- nombreSabor(opcionS)
	Definir sabor Como Cadena
	Segun opcionS Hacer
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

SubProceso mostrarBebidas
	Definir i Como Entero
	Mostrar "Bebidas:"
	Para i <- 1 Hasta 3 Con Paso 1 Hacer
		Escribir i, ". ", nombreBebida(i)
	FinPara
FinSubProceso

Funcion saborBebida <- nombreBebida(opcionB)
	Definir saborBebida Como Cadena
	Segun opcionB Hacer
		Caso 1: saborBebida <- "De sabor"
		Caso 2: saborBebida <- "Coca Cola"
		Caso 3: saborBebida <- "Agua"
		De Otro Modo: saborBebida <- ""
	FinSegun
FinFuncion

SubProceso mostrarTamanioBebida
	Definir i Como Entero
	Mostrar "Tamaños de bebida:"
	Para i <- 1 Hasta 2 Con Paso 1 Hacer
		Escribir i, ". ", tipodeBebida(i), " - $", valorBebida(i)
	FinPara
FinSubProceso

Funcion precioBebida <- valorBebida(opcionV)
	Definir precioBebida Como Real
	Segun opcionV Hacer
		Caso 1: precioBebida <- 12
		Caso 2: precioBebida <- 40
		De Otro Modo: precioBebida <- 0
	FinSegun
FinFuncion

Funcion tipoBebida <- tipodeBebida(opcionV)
	Definir tipoBebida Como Cadena
	Segun opcionV Hacer
		Caso 1: tipoBebida <- "600ml"
		Caso 2: tipoBebida <- "2L"
		De Otro Modo: tipoBebida <- ""
	FinSegun
FinFuncion

Funcion cantidadB <- pedirCantidadBebida
	Definir cantidadB Como Entero
	Mostrar "¿Cuántas bebidas?"
	cantidadB <- leerEntero(1, 999)
FinFuncion

SubProceso mostrarExtras
	Definir i Como Entero
	Mostrar "Extras:"
	Para i <- 1 Hasta 2 Con Paso 1 Hacer
		Escribir i, ". ", nombreExtras(i), " - $", valorExtra(i)
	FinPara
FinSubProceso

Funcion saborExtras <- nombreExtras(opcionE)
	Definir saborExtras Como Cadena
	Segun opcionE Hacer
		Caso 1: saborExtras <- "Pan de ajo"
		Caso 2: saborExtras <- "Dedos de queso"
		De Otro Modo: saborExtras <- ""
	FinSegun
FinFuncion

Funcion precioExtras <- valorExtra(opcionE)
	Definir precioExtras Como Real
	Segun opcionE Hacer
		Caso 1: precioExtras <- 31
		Caso 2: precioExtras <- 39
		De Otro Modo: precioExtras <- 0
	FinSegun
FinFuncion

Funcion cantidadE <- pedirCantidadExtras
	Definir cantidadE Como Entero
	Mostrar "¿Cuántos extras?"
	cantidadE <- leerEntero(1, 999)
FinFuncion

// --- MÓDULO FINANCIERO ---

Funcion precioP <- calcularPrecioPizza(precioSabor, tamanioProporcional)
	Definir precioP Como Real
	precioP <- precioSabor * tamanioProporcional
FinFuncion

Funcion subPizzas <- calcularSubtotalPizzas(cantidadPizzas, precioPizza)
	Definir subPizzas Como Real
	subPizzas <- cantidadPizzas * precioPizza
FinFuncion

Funcion subExtrasBebidas <- calcularSubtotalExtrasBebidas(cantidadBebidas, precioBebida, cantidadExtras, precioExtra)
	Definir subExtrasBebidas Como Real
	subExtrasBebidas <- (cantidadBebidas * precioBebida) + (cantidadExtras * precioExtra)
FinFuncion

Funcion sub <- calcularSubtotal(subtotalPizzas, subtotalExtrasBebidas)
	Definir sub Como Real
	sub <- subtotalPizzas + subtotalExtrasBebidas
FinFuncion

Funcion montoDescuento <- calcularDescuento(cantidadPizzas, subtotalPizzas)
	Definir montoDescuento, PORCENTAJE_DESCUENTO Como Real
	PORCENTAJE_DESCUENTO <- 0.20
	Si cantidadPizzas >= 2 Entonces
		montoDescuento <- subtotalPizzas * PORCENTAJE_DESCUENTO
	SiNo
		montoDescuento <- 0
	FinSi
FinFuncion

Funcion ivaMonto <- calcularIVA(subtotalGeneral, descuento)
	Definir ivaMonto, PORCENTAJE_IVA Como Real
	PORCENTAJE_IVA <- 0.16
	ivaMonto <- (subtotalGeneral - descuento) * PORCENTAJE_IVA
FinFuncion

Funcion total <- calcularTotal(subtotalGeneral, descuento, iva)
	Definir total Como Real
	total <- (subtotalGeneral - descuento) + iva
FinFuncion

// --- TICKET MODULARIZADO EN 3 SUBPROCESOS ---

SubProceso imprimirEncabezado(nombreCliente, telefonoCliente)
	Definir clienteFinal, telefonoFinal Como Cadena
	Si nombreCliente = "" Entonces
		clienteFinal <- "Mostrador"
	SiNo
		clienteFinal <- nombreCliente
	FinSi
	Si telefonoCliente = "" Entonces
		telefonoFinal <- "Mostrador"
	SiNo
		telefonoFinal <- telefonoCliente
	FinSi

	Mostrar "====================================="
	Mostrar "  TICKET DE VENTA - PIZZA SOFT       "
	Mostrar "====================================="
	Mostrar "Cliente: ", clienteFinal
	Mostrar "Teléfono: ", telefonoFinal
	Mostrar "-------------------------------------"
	Mostrar "DETALLE DE CONSUMO:"
FinSubProceso

SubProceso imprimirDetalle(cantidad, descripcion, precioUnitario)
	Definir importe Como Real
	Si cantidad > 0 Entonces
		importe <- cantidad * precioUnitario
		Mostrar " * ", descripcion
		Mostrar "   Cant: ", cantidad, " | P.Unit: $", redon(precioUnitario * 100) / 100, " | Importe: $", redon(importe * 100) / 100
	FinSi
FinSubProceso

SubProceso imprimirTotales(subtotalPizzas, subtotalExtrasBebidas, descuento, iva, total)
	Definir subtotalGeneral Como Real
	subtotalGeneral <- subtotalPizzas + subtotalExtrasBebidas

	Mostrar "-------------------------------------"
	Mostrar "Subtotal Pizzas:         $", redon(subtotalPizzas * 100) / 100
	Mostrar "Subtotal Bebidas/Extras: $", redon(subtotalExtrasBebidas * 100) / 100
	Mostrar "Subtotal General:        $", redon(subtotalGeneral * 100) / 100
	Mostrar "Descuento (20% Pizzas): -$", redon(descuento * 100) / 100
	Mostrar "IVA (16%):               $", redon(iva * 100) / 100
	Mostrar "====================================="
	Mostrar "TOTAL A PAGAR:           $", redon(total * 100) / 100
	Mostrar "====================================="
FinSubProceso

// --- GESTIÓN DE ARREGLOS, BÚSQUEDA Y ORDENAMIENTO ---

SubProceso guardarPedido(clientes, telefonos, resumenPedidos, totalesPedidos, totalRegistros Por Referencia, nombre, tel, resumen, total)
	Definir clienteFinal, telFinal, registroTexto Como Cadena
	Si totalRegistros >= 50 Entonces
		Mostrar "Memoria llena. No se pudo guardar el registro."
	SiNo
		Si nombre = "" Entonces
			clienteFinal <- "Mostrador"
		SiNo
			clienteFinal <- nombre
		FinSi
		Si tel = "" Entonces
			telFinal <- "N/A"
		SiNo
			telFinal <- tel
		FinSi
		
		totalRegistros <- totalRegistros + 1
		clientes[totalRegistros] <- clienteFinal
		telefonos[totalRegistros] <- telFinal
		resumenPedidos[totalRegistros] <- resumen
		totalesPedidos[totalRegistros] <- total
		
		// Genera la línea con formato CSV (separado por ;) y simula el guardado en el archivo
		registroTexto <- Concatenar(ConvertirATexto(totalRegistros), Concatenar(";", Concatenar(clienteFinal, Concatenar(";", Concatenar(telFinal, Concatenar(";", Concatenar(resumen, Concatenar(";", ConvertirATexto(redon(total * 100) / 100)))))))))
		// Escribir registroTexto al final de "ticketPizza.txt"
		Mostrar "Pedido guardado en memoria y en ticketPizza.txt"
	FinSi
FinSubProceso

SubProceso consultarPedidos(clientes, telefonos, resumenPedidos, totalesPedidos, totalRegistros)
	Definir i Como Entero
	Mostrar ""
	Mostrar "===== LISTA DE PEDIDOS ====="
	Si totalRegistros = 0 Entonces
		Mostrar "No hay pedidos registrados o aún no existe ticketPizza.txt"
	SiNo
		// Lee e imprime cada línea del archivo ticketPizza.txt separada por punto y coma (;)
		Para i <- 1 Hasta totalRegistros Con Paso 1 Hacer
			Mostrar i, ";", clientes[i], ";", telefonos[i], ";", resumenPedidos[i], ";", redon(totalesPedidos[i] * 100) / 100
		FinPara
	FinSi
FinSubProceso

SubProceso ejecutarBusqueda(clientes, telefonos, resumenPedidos, totalesPedidos, totalRegistros)
	Definir buscado, objetivo, clienteActual Como Cadena
	Definir i, j, longObj, longCli Como Entero
	Definir encontrado, coincide Como Logico

	Escribir Sin Saltar "Nombre del cliente a buscar: "
	Leer buscado

	Si buscado = "" Entonces
		Mostrar "Ingresa un nombre de cliente válido."
	SiNo
		Si totalRegistros = 0 Entonces
			Mostrar "No hay pedidos registrados en ticketPizza.txt"
		SiNo
			objetivo <- Minusculas(buscado)
			longObj <- Longitud(objetivo)
			encontrado <- Falso
			Mostrar ""
			Mostrar "===== RESULTADOS DE BÚSQUEDA ====="

			Para i <- 1 Hasta totalRegistros Con Paso 1 Hacer
				clienteActual <- Minusculas(clientes[i])
				longCli <- Longitud(clienteActual)
				coincide <- Falso

				// Búsqueda parcial (equivalente a .contains() en Java)
				Si longObj <= longCli Entonces
					Para j <- 1 Hasta (longCli - longObj + 1) Con Paso 1 Hacer
						Si Subcadena(clienteActual, j, j + longObj - 1) = objetivo Entonces
							coincide <- Verdadero
						FinSi
					FinPara
				FinSi

				Si coincide Entonces
					Mostrar "Pedido #", i, " | Cliente: ", clientes[i], " | Tel: ", telefonos[i], " | Resumen: ", resumenPedidos[i], " | Total: $", redon(totalesPedidos[i] * 100) / 100
					encontrado <- Verdadero
				FinSi
			FinPara

			Si No encontrado Entonces
				Mostrar "No se encontraron pedidos para el cliente: ", buscado
			FinSi
		FinSi
	FinSi
FinSubProceso

SubProceso ordenarPedidosPorTotal(clientes, telefonos, resumenPedidos, totalesPedidos, totalRegistros)
	Definir i, j Como Entero
	Definir tempC, tempTel, tempR, registroTexto Como Cadena
	Definir tempTot Como Real

	Si totalRegistros = 0 Entonces
		Mostrar "No hay pedidos en memoria para ordenar."
	SiNo
		// 1. Bubble Sort unificado
		Para i <- 1 Hasta totalRegistros - 1 Con Paso 1 Hacer
			Para j <- 1 Hasta totalRegistros - i Con Paso 1 Hacer
				Si totalesPedidos[j] > totalesPedidos[j + 1] Entonces
					tempC <- clientes[j]; clientes[j] <- clientes[j + 1]; clientes[j + 1] <- tempC
					tempTel <- telefonos[j]; telefonos[j] <- telefonos[j + 1]; telefonos[j + 1] <- tempTel
					tempR <- resumenPedidos[j]; resumenPedidos[j] <- resumenPedidos[j + 1]; resumenPedidos[j + 1] <- tempR
					tempTot <- totalesPedidos[j]; totalesPedidos[j] <- totalesPedidos[j + 1]; totalesPedidos[j + 1] <- tempTot
				FinSi
			FinPara
		FinPara

		// 2. Imprimir pedidos ordenados
		Mostrar ""
		Mostrar "===== PEDIDOS ORDENADOS POR TOTAL (MENOR A MAYOR) ====="
		Para i <- 1 Hasta totalRegistros Con Paso 1 Hacer
			Mostrar "Pedido #", i, " | Cliente: ", clientes[i], " | Tel: ", telefonos[i], " | Resumen: ", resumenPedidos[i], " | Total: $", redon(totalesPedidos[i] * 100) / 100
		FinPara

		// 3. Sobrescribir ticketPizza.txt con el nuevo orden
		Para i <- 1 Hasta totalRegistros Con Paso 1 Hacer
			registroTexto <- Concatenar(ConvertirATexto(i), Concatenar(";", Concatenar(clientes[i], Concatenar(";", Concatenar(telefonos[i], Concatenar(";", Concatenar(resumenPedidos[i], Concatenar(";", ConvertirATexto(redon(totalesPedidos[i] * 100) / 100)))))))))
			// Sobrescribir registroTexto en "ticketPizza.txt"
		FinPara
		Mostrar "Archivo ticketPizza.txt actualizado con el nuevo orden."
	FinSi
FinSubProceso

// --- FLUJO DE PEDIDO CON ESTADO REINICIADO ---

SubProceso tomarPedido(nombre, telefono, clientes, telefonos, resumenPedidos, totalesPedidos, totalRegistros Por Referencia)
	Definir opcionT, opcionS, opcionB, opcionV, opcionE, i Como Entero
	Definir cantidadPizza, agregarBebida, cantidadBebida, agregarExtras, cantidadExtras Como Entero
	Definir tipoTamanio, sabor, detallePizzas, saborBebida, tipoBebida, saborExtras, resumen Como Cadena
	Definir tamanioProporcional, precioSabor, precioP, subPizzas, precioBebida, precioExtras, subExtrasBebidas, sub, montoDescuento, ivaMonto, total Como Real

	tipoTamanio <- ""
	sabor <- ""
	detallePizzas <- ""
	subPizzas <- 0

	agregarBebida <- 0
	cantidadBebida <- 0
	precioBebida <- 0
	saborBebida <- "Ninguna"
	tipoBebida <- "Ninguno"

	agregarExtras <- 0
	cantidadExtras <- 0
	precioExtras <- 0
	saborExtras <- "Ninguno"

	cantidadPizza <- pedirCantidadPizza

	Para i <- 1 Hasta cantidadPizza Con Paso 1 Hacer
		Mostrar ""
		Mostrar "--- Pizza ", i, " de ", cantidadPizza, " ---"
		mostrarTamanios
		Mostrar "Seleccione el número de tamaño:"
		opcionT <- leerEntero(1, 6)
		tamanioProporcional <- proporcionTamanio(opcionT)
		tipoTamanio <- nombreTamanio(opcionT)

		mostrarSabor
		Mostrar "Seleccione un sabor:"
		opcionS <- leerEntero(1, 7)
		precioSabor <- saborPrecio(opcionS)
		sabor <- nombreSabor(opcionS)

		precioP <- calcularPrecioPizza(precioSabor, tamanioProporcional)
		subPizzas <- subPizzas + calcularSubtotalPizzas(1, precioP)
		Mostrar "Pizza #", i, " agregada: ", sabor, " ", tipoTamanio, " ($", redon(precioP * 100) / 100, ")"

		Si cantidadPizza > 1 Entonces
			Si i > 1 Entonces
				detallePizzas <- Concatenar(detallePizzas, ", ")
			FinSi
			detallePizzas <- Concatenar(detallePizzas, Concatenar(sabor, Concatenar(" ", tipoTamanio)))
		FinSi
	FinPara

	Mostrar "¿Desea agregar bebidas? (1 para Sí, 2 para No):"
	agregarBebida <- leerEntero(1, 2)
	Si agregarBebida = 1 Entonces
		mostrarBebidas
		Mostrar "Seleccione un sabor de bebida:"
		opcionB <- leerEntero(1, 3)
		saborBebida <- nombreBebida(opcionB)

		mostrarTamanioBebida
		Mostrar "Seleccione un tamaño de bebida:"
		opcionV <- leerEntero(1, 2)
		precioBebida <- valorBebida(opcionV)
		tipoBebida <- tipodeBebida(opcionV)
		cantidadBebida <- pedirCantidadBebida
	FinSi

	Mostrar "¿Desea agregar extras? (1 para Sí, 2 para No):"
	agregarExtras <- leerEntero(1, 2)
	Si agregarExtras = 1 Entonces
		mostrarExtras
		Mostrar "Seleccione el número de extra:"
		opcionE <- leerEntero(1, 2)
		saborExtras <- nombreExtras(opcionE)
		precioExtras <- valorExtra(opcionE)
		cantidadExtras <- pedirCantidadExtras
	FinSi

	// 1. Cálculos modularizados
	subExtrasBebidas <- calcularSubtotalExtrasBebidas(cantidadBebida, precioBebida, cantidadExtras, precioExtras)
	sub <- calcularSubtotal(subPizzas, subExtrasBebidas)
	montoDescuento <- calcularDescuento(cantidadPizza, subPizzas)
	ivaMonto <- calcularIVA(sub, montoDescuento)
	total <- calcularTotal(sub, montoDescuento, ivaMonto)

	// 2. Impresión del Ticket dividido en 3 subprocesos
	imprimirEncabezado(nombre, telefono)

	Si cantidadPizza = 1 Entonces
		imprimirDetalle(1, Concatenar("Pizza ", Concatenar(sabor, Concatenar(" ", tipoTamanio))), precioP)
	SiNo
		imprimirDetalle(cantidadPizza, Concatenar("Pizzas (", Concatenar(detallePizzas, ")")), subPizzas / cantidadPizza)
	FinSi

	Si agregarBebida = 1 Entonces
		imprimirDetalle(cantidadBebida, Concatenar("Bebida ", Concatenar(saborBebida, Concatenar(" (", Concatenar(tipoBebida, ")")))), precioBebida)
	FinSi

	Si agregarExtras = 1 Entonces
		imprimirDetalle(cantidadExtras, Concatenar("Extra ", saborExtras), precioExtras)
	FinSi

	imprimirTotales(subPizzas, subExtrasBebidas, montoDescuento, ivaMonto, total)

	// 3. Guardado del pedido en los arreglos
	resumen <- Concatenar(ConvertirATexto(cantidadPizza), Concatenar(" pizza(s) | Bebidas: ", Concatenar(ConvertirATexto(cantidadBebida), Concatenar(" | Extras: ", ConvertirATexto(cantidadExtras)))))
	guardarPedido(clientes, telefonos, resumenPedidos, totalesPedidos, totalRegistros, nombre, telefono, resumen, total)
FinSubProceso

// ==========================================
// ALGORITMO PRINCIPAL
// ==========================================
Algoritmo Pizzeria
	Definir opcionMenu, iniciar, totalRegistros Como Entero
	Definir nombre, telefono Como Cadena
	Definir clientes, telefonos, resumenPedidos Como Cadena
	Definir totalesPedidos Como Real
	
	Dimension clientes[50], telefonos[50], resumenPedidos[50], totalesPedidos[50]
	totalRegistros <- 0

	mostrarBienvenida
	iniciar <- iniciarSistema

	Si iniciar = 1 Entonces
		nombre <- ""
		telefono <- ""

		Repetir
			opcionMenu <- menuPrincipal
			Segun opcionMenu Hacer
				Caso 1:
					nombre <- registrarCliente
					telefono <- registrarTelefono
				Caso 2:
					tomarPedido(nombre, telefono, clientes, telefonos, resumenPedidos, totalesPedidos, totalRegistros)
					nombre <- ""
					telefono <- ""
				Caso 3:
					consultarPedidos(clientes, telefonos, resumenPedidos, totalesPedidos, totalRegistros)
				Caso 4:
					ejecutarBusqueda(clientes, telefonos, resumenPedidos, totalesPedidos, totalRegistros)
				Caso 5:
					ordenarPedidosPorTotal(clientes, telefonos, resumenPedidos, totalesPedidos, totalRegistros)
				Caso 6:
					Mostrar "¡Gracias por usar el sistema de Pizza Soft!"
			FinSegun
		Hasta Que opcionMenu = 6
	SiNo
		Mostrar "¡Gracias por usar el sistema de Pizza Soft!"
	FinSi
FinAlgoritmo
