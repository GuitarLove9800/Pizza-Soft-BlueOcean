// ==========================================
// FUNCIONES Y SUBPROCESOS (Nombres corregidos)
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

Funcion resp <- iniciarSistema
    Definir resp Como Entero
    Escribir "¿Desea iniciar el sistema de ventas? (1 para Sí, 2 para No): "
    resp <- leerEntero(1, 2)
FinFuncion

Funcion valor <- leerEntero(minimo, maximo)
    Definir valor Como Entero
    Repetir
        Leer valor 
        Si valor < minimo o valor > maximo Entonces
            Mostrar "Entrada Invalida. Ingrese un número entre ", minimo, " y ", maximo, ":"
        FinSi
    Hasta Que valor >= minimo y valor <= maximo 
FinFuncion

Funcion op <- menuPrincipal
    Definir op Como Entero
    Escribir "====================================="
    Escribir "============================================="
    Escribir "Pizza Soft by BlueOcean - Menú"
    Escribir " 1 · Registrar Cliente "
    Escribir " 2 · Realizar Pedido"
    Escribir " 3 · Salir "
    Escribir "· Seleccione una Opción · "
	op <- leerEntero(1, 3)
FinFuncion

Funcion nombre <- registrarCliente
    Definir nombre, letrasValidas, letra Como Cadena
	Definir i, j Como Entero	
	Definir esValido, encontrada, tieneLetra Como Logico
	letrasValidas <- "abcdefghijklmnñopqrstuvwxyzABCDEFGHIJKLMNÑOPQRSTUVWXYZáéíóúÁÉÍÓÚ "
    Escribir "===== REGISTRO DE CLIENTE ====="
	Repetir
        Escribir Sin Saltar "Ingrese nombre: "
        Leer nombre
        esValido <- Verdadero
        tieneLetra <- Falso
        Si Longitud(nombre) = 0 Entonces
            esValido <- Falso
        SiNo
            Para i <- 1 Hasta Longitud(nombre) Hacer
                letra <- Subcadena(nombre, i, i)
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

Funcion opcionTamaños <- menuTamaños
	Mostrar "===== MENU DE PIZZAS ====="
	Mostrar "Tamaños:"
	Mostrar "1. Pizzeta (20cm diámetro)"
	Mostrar "2. Personal (25cm diámetro)"
	Mostrar "3. Pequeña (30cm diámetro)"
	Mostrar "4. Mediana (35cm diámetro)"
	Mostrar "5. Grande (40cm diámetro)"
	Mostrar "6. Jumbo (50cm diámetro)"
	Mostrar "Seleccione el numero de tamaño:"
	opcionTamaños <- leerEntero(1, 6)
FinFuncion

Funcion tamañoProporcional <- proporcionTamaño(opcionTamaños)
	Segun opcionTamaños
		Caso 1: tamañoProporcional <- 0.3265
		Caso 2: tamañoProporcional <- 0.51
		Caso 3: tamañoProporcional <- 0.7347
		Caso 4: tamañoProporcional <- 1
		Caso 5: tamañoProporcional <- 1.306	
		Caso 6: tamañoProporcional <- 2.0408
		De Otro Modo: tamañoProporcional <- 0
	FinSegun
FinFuncion

Funcion tipoTamaño <- nombreTamaño (opcionTamaños)
	Segun opcionTamaños 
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
	cantidadP <- leerEntero(1,999)
FinFuncion

Funcion opcionPizzas <- menuSaborPizza
	Mostrar "Sabores de Pizza:"
	Mostrar "1. Pepperoni"
	Mostrar "2. Hawaiana"
	Mostrar "3. Al pastor"
	Mostrar "4. Cuatro quesos"
	Mostrar "5. Mexicana"
	Mostrar "6. BBQ Chicken"
	Mostrar "7. Especial de la Casa"
	Mostrar "Seleccione el sabor de la pizza:"
	opcionPizzas <- leerEntero(1, 7)
FinFuncion

Funcion precioSabor <- saborPrecio (opcionPizzas)
	Segun opcionPizzas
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

Funcion sabor <- nombreSabor (opcionPizzas)
	Segun opcionPizzas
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

Funcion opcionBebida <- menuBebida
	Mostrar "Bebidas:"
	Mostrar "1. De sabor"
	Mostrar "2. Coca Cola"
	Mostrar "3. Agua"
	Mostrar "Seleccione una bebida:"
	opcionBebida <- leerEntero(1, 3)
FinFuncion

Funcion saborBebida <- nombreBebida(opcionBebida)
	Segun opcionBebida
		Caso 1: saborBebida <- "De sabor"
		Caso 2: saborBebida <- "Coca Cola"
		Caso 3: saborBebida <- "Agua"
		De Otro Modo: saborBebida <- "No disponible"
	FinSegun
FinFuncion

Funcion tamañoBebida <- menuTamañoBebida
	Mostrar "Tamaños de bebida:"
	Mostrar "1. 600 ml"
	Mostrar "2. 2 L"
	tamañoBebida <- leerEntero(1,2)
FinFuncion

Funcion precioBebida <- valorBebida (tamañoBebida)
	Segun tamañoBebida
		Caso 1: precioBebida <- 12
		Caso 2: precioBebida <- 40
		De Otro Modo: precioBebida <- 0
	FinSegun
FinFuncion

Funcion tipoBebida <- tipodeBebida(tamañoBebida)
	Segun tamañoBebida
		Caso 1: tipoBebida <- "600ml"
		Caso 2: tipoBebida <- "2L"
		De Otro Modo: tipoBebida <- "N/A"
	FinSegun
FinFuncion

Funcion cantidadB <- pedirCantidadBebida
	Mostrar "¿Cuantas bebidas?"
	cantidadB<- leerEntero(1, 999)
FinFuncion

Funcion opcionExtras <- menuExtras
	Mostrar "Extras:"
	Mostrar "1. Pan de ajo"
	Mostrar "2. Dedos de queso"
	Mostrar "Seleccione un extra:"
	opcionExtras <- leerEntero(1,2)
FinFuncion

Funcion saborExtras <- nombreExtras(opcionExtras)
	Segun opcionExtras
		Caso 1: saborExtras <- "Pan de ajo"
		Caso 2: saborExtras <- "Dedos de queso"
		De Otro Modo: saborExtras <- "No disponible"
	FinSegun
FinFuncion

Funcion precioExtras <- valorExtra(opcionExtras)
	Segun opcionExtras
		Caso 1: precioExtras <- 31
		Caso 2: precioExtras <- 39
		De Otro Modo: precioExtras <- 0
	FinSegun
FinFuncion

Funcion cantidadE <- pedirCantidadExtras
	Mostrar "¿Cuantos extras?"
	cantidadE <- leerEntero(1,999)
FinFuncion

Funcion precioP <- calcularPrecioPizza(precioSabor, tamañoProporcional)
	precioP <- precioSabor * tamañoProporcional
FinFuncion

Funcion sub <- calcularSubtotal (cantidadP, precioP, cantidadB, precioBebida, cantidadE, precioExtras)
	sub <- (cantidadP * precioP) + (cantidadB * precioBebida) + (cantidadE * precioExtras)
FinFuncion

SubProceso Ticket(nombre, sabor, tipoTamano, precioP, cantidadP, agregarBebida, saborBebida, tipoBebida, precioBebida, cantidadB, agregarExtras, saborExtras, precioExtras, cantidadE, sub, montoDescuento, ivaMonto, total)
    Escribir ""
    Escribir "=================================================="
    Escribir "  ____  _              ____         __ _   "
    Escribir " |  _ \(_)__________ _/ ___|  ___  / _| |_ "
    Escribir " | |_) | |_  /_  / _` \___ \ / _ \| |_| __|"
    Escribir " |  __/| |/ / / / (_| |___) | (_) |  _| |_ "
    Escribir " |_|   |_/__/___\__,_|____/ \___/|_|  \__| "
    Escribir "         S I S T E M A  D E  V E N T A S    "
    Escribir "=================================================="
    
    Si nombre = "" Entonces
        Escribir " Cliente: Mostrador"
    SiNo
        Escribir " Cliente: ", nombre
    FinSi
    
    Escribir "--------------------------------------------------"
    Escribir " DETALLE DE CONSUMO:"
    
    // Detalle de la Pizza (redondeado a 2 decimales)
    Escribir " - Pizza: ", sabor, " ", tipoTamano
    Escribir "   Cant: ", cantidadP, " | P.Unit: $", redon(precioP * 100) / 100
    
    // Detalle de Bebida
    Si agregarBebida = 1 Entonces
        Escribir "- Bebida: ", saborBebida, " (", tipoBebida, ")"
        Escribir "   Cant: ", cantidadB, " | P.Unit: $", redon(precioBebida * 100) / 100
    FinSi
    
    // Detalle de Extras
    Si agregarExtras = 1 Entonces
        Escribir " - Extra: ", saborExtras
        Escribir "   Cant: ", cantidadE, " | P.Unit: $", redon(precioExtras * 100) / 100
    FinSi
    
    Escribir "--------------------------------------------------"
    Escribir " Subtotal:          $", redon(sub * 100) / 100
    Escribir " Descuento:        -$", redon(montoDescuento * 100) / 100
    Escribir " IVA (16%):         $", redon(ivaMonto * 100) / 100
    Escribir "=================================================="
    Escribir " TOTAL A PAGAR:     $", redon(total * 100) / 100
    Escribir "=================================================="
    Escribir "       ¡Gracias por su compra en Pizza Soft!      "
    Escribir "=================================================="
    Escribir ""
FinSubProceso

SubProceso tomarPedido(nombre)
	Definir opcionTamaños, cantidadPizza, opcionPizzas, i, agregarBebida, opcionBebida, tamañoBebida, cantidadBebida, agregarExtras, opcionExtras, cantidadExtras Como Entero
	Definir tipoTamaño, sabor, detallePizzas, saborBebida, tipoBebida, saborExtras Como Cadena
	Definir tamañoProporcional, precioSabor, precioP, subtotalPizzas, precioPromedioP, precioBebida, precioExtras, sub, descuento, montoDescuento, ivaMonto, total Como Real

	tipoTamaño <- ""
	sabor <- ""
	detallePizzas <- ""
	subtotalPizzas <- 0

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
		opcionTamaños <- menuTamaños
		tamañoProporcional <- proporcionTamaño(opcionTamaños)
		tipoTamaño <- nombreTamaño(opcionTamaños)

		opcionPizzas <- menuSaborPizza
		precioSabor <- saborPrecio(opcionPizzas)
		sabor <- nombreSabor(opcionPizzas)

		precioP <- calcularPrecioPizza(precioSabor, tamañoProporcional)
		subtotalPizzas <- subtotalPizzas + precioP
		Mostrar "Pizza #", i, " agregada: ", sabor, " ", tipoTamaño, " ($", redon(precioP * 100) / 100, ")"

		Si cantidadPizza = 1 Entonces
			detallePizzas <- sabor
		SiNo
			Si i > 1 Entonces
				detallePizzas <- detallePizzas + ", "
			FinSi
			detallePizzas <- detallePizzas + sabor + " " + tipoTamaño
		FinSi
	FinPara

	Mostrar "¿Desea agregar bebidas? (1 para Sí, 2 para No):"
	agregarBebida <- leerEntero(1, 2)
	Si agregarBebida = 1 Entonces
		opcionBebida <- menuBebida
		saborBebida <- nombreBebida(opcionBebida)
		tamañoBebida <- menuTamañoBebida
		precioBebida <- valorBebida(tamañoBebida)
		tipoBebida <- tipodeBebida(tamañoBebida)
		cantidadBebida <- pedirCantidadBebida
	FinSi

	Mostrar "¿Desea agregar extras? (1 para Sí, 2 para No):"
	agregarExtras <- leerEntero(1, 2)
	Si agregarExtras = 1 Entonces
		opcionExtras <- menuExtras
		saborExtras <- nombreExtras(opcionExtras)
		precioExtras <- valorExtra(opcionExtras)
		cantidadExtras <- pedirCantidadExtras
	FinSi

	sub <- calcularSubtotal(1, subtotalPizzas, cantidadBebida, precioBebida, cantidadExtras, precioExtras)
	descuento <- 0.20

	Si cantidadPizza >= 2 Entonces
		montoDescuento <- sub * descuento
	SiNo
		montoDescuento <- 0
	FinSi

	ivaMonto <- (sub - montoDescuento) * 0.16
	total <- (sub - montoDescuento) + ivaMonto

	Si cantidadPizza > 1 Entonces
		tipoTamaño <- ""
		precioPromedioP <- subtotalPizzas / cantidadPizza
	SiNo
		precioPromedioP <- subtotalPizzas
	FinSi

	Ticket(nombre, detallePizzas, tipoTamaño, precioPromedioP, cantidadPizza, agregarBebida, saborBebida, tipoBebida, precioBebida, cantidadBebida, agregarExtras, saborExtras, precioExtras, cantidadExtras, sub, montoDescuento, ivaMonto, total)
FinSubProceso

// =========================================================================
// PROCESO PRINCIPAL (MAIN)
// =========================================================================
Algoritmo Pizzeria
	Definir opcionMenu, iniciar Como Entero
	Definir nombre Como Cadena

	mostrarBienvenida
	iniciar <- iniciarSistema

	Si iniciar = 1 Entonces
		nombre <- "Mostrador"

		Repetir
			opcionMenu <- menuPrincipal
			Segun opcionMenu
				Caso 1:
					nombre <- registrarCliente
				Caso 2:
					tomarPedido(nombre)
					nombre <- "Mostrador"
				Caso 3:
					Mostrar "¡Gracias por usar el sistema de Pizza Soft!"
			FinSegun
		Hasta Que opcionMenu = 3
	SiNo
		Mostrar "¡Gracias por usar el sistema de Pizza Soft!"
	FinSi
FinAlgoritmo

