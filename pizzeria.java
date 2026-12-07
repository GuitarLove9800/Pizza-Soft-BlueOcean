import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

public class pizzeria {
    // Objeto Scanner global para leer la entrada del usuario desde la consola
    static Scanner sc = new Scanner(System.in);
    
    // Códigos ANSI para dar color y formato al texto en la terminal
    public static final String RESET = "\u001B[0m";
    public static final String ROJO = "\u001B[31m";
    public static final String NARANJA = "\u001B[38;5;208m";
    public static final String AMARILLO = "\u001B[33m";
    public static final String CYAN = "\u001B[36m";
    public static final String VERDE = "\u001B[32m";
    public static final String BOLD = "\u001B[1m";
    public static final String PURPLE = "\u001B[35m";
    public static final String WHITE = "\u001B[37m";

    // Constantes financieras para los cálculos del ticket
    public static final double PORCENTAJE_DESCUENTO = 0.20;
    public static final double PORCENTAJE_IVA = 0.16;

    // Arreglos paralelos globales: almacenan la información de cada pedido en el mismo índice
    public static final int MAX_REGISTROS = 50;
    static String[] clientes = new String[MAX_REGISTROS];
    static String[] telefonos = new String[MAX_REGISTROS];
    static String[] resumenPedidos = new String[MAX_REGISTROS];
    static double[] totalesPedidos = new double[MAX_REGISTROS];
    static int totalRegistros = 0;

    // Imprime el logotipo en arte ASCII y el mensaje de bienvenida al iniciar
    static void mostrarBienvenida() {
        System.out.println(NARANJA + "        .=@@@@@@@:.@@@@@.                                                                                      " + RESET);
        System.out.println(NARANJA + "    :=%@@@%######@@@###@@#                                                                                     " + RESET);
        System.out.println(NARANJA + "  .#@@@*++++++++++*++++%@#            .*=.   :#%@@@@@@##                                                        " + RESET);
        System.out.println(NARANJA + "  :@@*++++++++++++++@@@@@:%@@@@@@@@@@@@@@@@@@@@@@@%*++++#%@@*.                                                 " + RESET);
        System.out.println(NARANJA + "  :@@*+++++++#*++++++*#@@@%###+++*##@##+++++++++*++++++++++#@@-                                                " + RESET);
        System.out.println(NARANJA + "  :@@*+++++%@@%++++++++++++++++++++++++++++++++++++++%#+++++#@%.                                               " + RESET);
        System.out.println(NARANJA + "  :@@*+++++%@%*++++++++++++++++++++++++++#+++++++#@@@@@#++++*@@-                ...                            " + RESET);
        System.out.println(NARANJA + "  :@@*+++++*++++++++++++##@@@++++++@@@@@#+++++#@@@@##++++++++#@@          .=++%@@@@@@@@@@@@@@*++:              " + RESET);
        System.out.println(NARANJA + "  :@@*++++++++++++%+++++@@@#+++++#@@@@@*+++++#@@%++++++++++++#@@        .*%@@%+:::...........::::%@@@%#.       " + RESET);
        System.out.println(NARANJA + "  .*@%+++++++++#@@@+++++@@#+++++#@@@@%*+++++#@@%+++++*@@*+++++%@@     :@@%#:..:=**++++++*********=::..-##@@#-.   " + RESET);
        System.out.println(NARANJA + "   -@@++++++@@@@@@@+++++@++++++%@@@@%++++++%@@@+++++*##*++++++%@@ .+@@=..-=++++=+++=++++++++++++++*++=-..:=#@@+= " + RESET);
        System.out.println(NARANJA + "   -@@++++++@@* *@@+++++++++++@%++++++++++++++++++++++++++++++%@@:@@-.--=++++++++++++++++++=+++++==++++++*=...=@@%:" + RESET);
        System.out.println(NARANJA + "   -@@++++++@@*  #@%++++++++++++++++++++++++++++**+++++*%*+++#@@-@#:.:-----========+++++++++++++++++++++++++*=:.:+%@+:" + RESET);
        System.out.println(NARANJA + "   .*@%++++#@@+  -@@#++##+++++++###@@#######%@@@@@@@@@@@@@@@@@@=@%:.::::::-----====--==========++++++++++++++++*-..=%@#:" + RESET);
        System.out.println(NARANJA + "    +@@@++#@@%     @@@@@@@@@@@@@@@@*@@@@@@@@*.         -:  +@#.:::...........:-====----=======+++++++++++++++=*...+@@" + RESET);
        System.out.println(NARANJA + "      +@@@@#=                                       .*@@+.:-%%############+-::--==---=====++++++++++++++++==:..+@%:" + RESET);
        System.out.println(NARANJA + "                                                    :%@=..:-+#%%%%%##%%%%######+=.:-===---+=======+++++++=++++=...=@#:" + RESET);
        System.out.println(NARANJA + "                                                   :@@-:---:::.=##%%%%%%%%%%%%#####:..--===::======+++++++++++==*..:*@*" + RESET);
        System.out.println(NARANJA + "                                               :%@%=.:-=-::--::-##%##%%%%%%%%%%%%%##*-:.:----:--=====+++++++++==+*:.=@@-" + RESET);
        System.out.println(NARANJA + "                                            .#@@=..:---------::.+%%%%%#-----:#%##%%%%%#+-..-:--.:-=====+++++++++=-==:.@%=" + RESET);
        System.out.println(NARANJA + "                                           .%@*..:--:---=--==-.:.*%#%#=::::::.*%##%%%%%%###+...:::::.-=====+++++++=---..+@=" + RESET);
        System.out.println(NARANJA + "                                          :#@*..:-------------.::+%%%#*+#######%%####%########*=..::::..-====+++=+++=---..=@*" + RESET);
        System.out.println(NARANJA + "                                         :%@-.:-----------:--::.*#%%%%%%%%%%%%%%%####%##%%%#####*=..::::::====+++++++=--=:.+@%" + RESET);
        System.out.println(NARANJA + "                                         :@*:.-----:::-------::.##%%%##%%%#%%%###+.........*##%%###*-.::.:::=====++++++==-=:.*@%" + RESET);
        System.out.println(NARANJA + "                                        -%@#::--:===------:-:::=#%%%%%%%%%%%#=-::---------::::::=#%###=..-:::::===+++++++==--:.+@*" + RESET);
        System.out.println(NARANJA + "                                      -%@+:.=::::-------:::.:*%%%%%%%###%%=::---------------:-:.:.:#%##*+..::::::===+=++++=-:-..#@+" + RESET);
        System.out.println(NARANJA + "                                     =@#::%%%##+:::..:::-*#%%%%%%####%%#+.:--::------=----------:::.#%%%#+..::::::======+++=--:.:@%:" + RESET);
        System.out.println(NARANJA + "                                   :@%-.+%%%%%%%######%#%%##=++-:.-##%%=:--:-----------------:---:::=#####*-.:::::-==========-::.-@-" + RESET);
        System.out.println(NARANJA + "                                  +@@:-%%%##%##%%%%%%%%%%##*:---:::##%::---:=------:::::::--=----.:::###%+##=.:::::-=-=======--:.-%@:" + RESET);
        System.out.println(NARANJA + "                                 =@#.-%%###%#*+....::..=*##.::::*##%##.--------------------------:::=##%%#+###..::---:--::--==-::.+@:" + RESET);
        System.out.println(NARANJA + "                               .*@*.+%###%=-::---------:.+##++#%%%%%##.:--::-----------:----::--:::.#%%##%#*=##-.:::::-::.:===+-:.+@:" + RESET);
        System.out.println(NARANJA + "                              -@@+.#%##%-.----==--------:.*#%%%%%%#%%#.::-:--=-----------------:.:.#%%%%%%%#-*#*-.::..=***######+.=@:" + RESET);
        System.out.println(NARANJA + "                            .%@*.-#%%%+.:-------------:::.*#%%%%%%%%%##+:-------------==----::.::+##%+:=:.##*:*#*-.=*##%#%##%%%*-.*@:" + RESET);
        System.out.println(NARANJA + "                           =@%.:#*+#%*.:-------------::.:.*%%%%##%%%%%%##+:.:-----------:::::..+##%##=..=+%###==+.+*####%%%%%%%=.+@=" + RESET);
        System.out.println(NARANJA + "                         .@@=.:%#=+#%*.:-:+====-:---::::.+%%%##%%%%%##%%%#####*-..........-*#%%%%%#%%%%%%%%%#%.++:+###%##%%##*:.@@+" + RESET);
        System.out.println(NARANJA + "                        -@%=:#%+=##%%#+:::---::-:::.::.=%%%%%%%%##*+*#%##%%%%%%%%%%%%%%%%%%%%%##%%%%%%%%#+-+**#*++-..+++**+=.:+@@=" + RESET);
        System.out.println(NARANJA + "                       =@%.-#%#%%%%%%###+...::::...-+%%%%%%%%%+-:::-::::=#%##%%%#:--:=##%%##%###+=+*-+###*###**::...:......*#@@-" + RESET);
        System.out.println(NARANJA + "                      +@*.-%#####%%%%%%%%########@@%%%%##%%%#-:----:----:=#%%%#+:::..+##%%%%###*+#*=....:==-...-@@@@@@@@@@@%=" + RESET);
        System.out.println(NARANJA + "                    .*@-.+%*-:::#%%%%%######%%%%%%%%%%%%%%%#---=-:------:.+#%%%%#%%%#*+++####*-==.-=%@@@#++#@@@*=" + RESET);
        System.out.println(NARANJA + "                    #@=.%%#*+++#%%#%##%%#%%%%%%#%#=-=--=###*.:-=---:--:-:-*#%%%%%%######**+++*=:.*@#:::::::::." + RESET);
        System.out.println(NARANJA + "                   @@+.#%#%%%%%*:..:::::...*#%%%#+---::-###*.---:------:+#####**+=............-@@%.               *@@@@@@@@=@%:" + RESET);
        System.out.println(NARANJA + "                  %@+.*%##%#*:.::::--===-::::+%%#..:-####%%%*-:-::::--#####*-.:==#@@@@@@@@@@@@#=                .+@@##++++#@@%%@@=" + RESET);
        System.out.println(NARANJA + "                 +@%.=%%##*:::-----::---:-:::.:######%%%##%%%%#*#######*#*-.:@@+:::                         #@@*++++++++++++@@+" + RESET);
        System.out.println(NARANJA + "                =%@.:%%%#.::--=----------::-:::.%%##%%%%##%%%%%%%####*##*-.#@#          .%@@@@@@@@**@@@@*. @@@#+++++++++++++@@#." + RESET);
        System.out.println(NARANJA + "               .*@:.@%%=.:----=------:-----:-.:.#%###%###%%%%###==-:-=--.-#@+          .#@@#*+++++@@@####%@@@@%++++#@#++++++*@@@@@+" + RESET);
        System.out.println(NARANJA + "               -@=.#%%=:--------:----------=-::.###%%%%%%%%%%#==:.:#%##%%@=           .@@#++++++++%++++++++%@@%++++%+++++++++++++%@@" + RESET);
        System.out.println(NARANJA + "              :@*:=%#+.:--:----------------=:...####%%%###%%#=:.:@@#===                 @@#++++++%@+++++++++++*%++++++++++++++++++#@@#" + RESET);
        System.out.println(NARANJA + "             +@#:=%%#=.---:-----------------::.*######%%%%%#=:.*@*                      @@#+++++#@+++++*@%++++++++++++++++++++%@@@@*:" + RESET);
        System.out.println(NARANJA + "            #@#.=%%%#=.-----::-------::---.:.-*####**######==.+@@                       @@@*+++++%+++++%@@%+++++++++++*%*+++++%@%." + RESET);
        System.out.println(NARANJA + "           .#@..+%%%%#=.:-:=-----:::::-=--:::+#*++-+****##**=.=@#.                      .%@@*+++++++++#@@@%++++++++++@@@*+++++%@% " + RESET);
        System.out.println(NARANJA + "          .#@:.%%##%#%#-.:-:-----:--==-:::=#*+=..:++:.--+=-..*@*.                       -%@@+++++++++%@@%++++++++++@@@*++++#@@  " + RESET);
        System.out.println(NARANJA + "          -@=.%%%%%%%%%#*.::-----------=**#+=..#@@@@@@%#-=%%@#                          %@@@@++++++++++%@@%++++%+++++@@@*++++*@@%%%%:" + RESET);
        System.out.println(NARANJA + "         .%@=.%%%%%%%%%%###:::::::--=#####+=.+@#      .****.                            #@@#++++++++*+++++++++++*@*++++@@@*++++++%%%%@@@" + RESET);
        System.out.println(NARANJA + "         .@#:*%%##%%#%%%%%%%%##########=*+-.*@+                                         #@@+++++++*%@@+++++++++#@@%++++@@@@++++++++++#@@" + RESET);
        System.out.println(NARANJA + "         %@+.+%%#%%%%########++=+=:...+++:.@@+                                           @@@@@@@@@@@@@@#+++*@@@@@@@@@@@*+@@@+++++++#@@@" + RESET);
        System.out.println(NARANJA + "        #@+.+#%%%%%######*+-...::....:..:=%@=                                             .******=    *#@@@@@%*. .*****    +*@@@@@@@%*" + RESET);
        System.out.println(NARANJA + "        .%%.-#####%%@#***-.-#@@@@@@@@%%@@@*-                                                                                          " + RESET);
        System.out.println(NARANJA + "        *@%.=##%%%%%##--..%@*                                                                                                          " + RESET);
        System.out.println(NARANJA + "        .@%.:+###%###*.-.#@                                                                                                            " + RESET);
        System.out.println(NARANJA + "         :@%=....:==:.=.+@%                                                                                                            " + RESET);
        System.out.println(NARANJA + "           =%@@@@*.....-%@.                                                                                                            " + RESET);
        System.out.println(NARANJA + "               .*@@%%@@#.                                                                                                              " + RESET);
        System.out.println(NARANJA + "                   .:::                                                                                                                " + RESET);
        System.out.println(AMARILLO + "\n\t\t\t\t\t¡BIENVENIDO A PIZZA SOFT BY BLUEOCEAN!\n" + RESET);
    }

    // ===== Funciones de Entrada y Validación (Bloque 1) =====

    // Valida que el usuario ingrese un número entero dentro de un rango específico [minimo, maximo]
    static int leerEntero(int minimo, int maximo) {
        int valor;
        while (true) {
            // Verifica si la entrada es un entero antes de leerla para evitar errores (InputMismatchException)
            if (!sc.hasNextInt()) {
                System.out.print(ROJO + "Entrada inválida. Ingrese un número entero entre " + minimo + " y " + maximo + ": " + RESET);
                sc.nextLine();
                continue;
            }
            valor = sc.nextInt();
            sc.nextLine();
            // Comprueba que el número esté dentro de los límites permitidos
            if (valor < minimo || valor > maximo) {
                System.out.print(ROJO + "Valor fuera de rango. Ingrese un número entre " + minimo + " y " + maximo + ": " + RESET);
            } else {
                return valor;
            }
        }
    }

    // Pregunta al usuario si desea arrancar el punto de venta (1 = Sí, 2 = No)
    static int iniciarSistema() {
        System.out.print("¿Desea iniciar el sistema de ventas? (1 para Sí, 2 para No): ");
        return leerEntero(1, 2);
    }

    // Despliega las opciones principales del sistema y devuelve la selección validada
    static int menuPrincipal() {
        System.out.println("=====================================");
        System.out.println("═════════════════════════════════════════════");
        System.out.println("Pizza Soft by BlueOcean - Menú");
        System.out.println(" 1 · Registrar Cliente ");
        System.out.println(" 2 · Realizar Pedido");
        System.out.println(" 3 · Consultar Pedidos");
        System.out.println(" 4 · Buscar Pedido por Cliente");
        System.out.println(" 5 · Ordenar Pedidos por Total");
        System.out.println(" 6 · Salir ");
        System.out.print("· Seleccione una Opción · ");
        return leerEntero(1, 6);
    }

    // Solicita el nombre del cliente validando mediante expresión regular que solo contenga letras y espacios
    static String registrarCliente() {
        String nombre;
        System.out.println("===== REGISTRO DE CLIENTE =====");
        while (true) {
            System.out.print("Ingrese nombre: ");
            nombre = sc.nextLine().trim();
            if (!nombre.isEmpty() && nombre.matches("[a-zA-ZáéíóúÁÉÍÓÚñÑ ]+")) {
                return nombre;
            }
            System.out.println(ROJO + "Nombre inválido. Solo se permiten letras y espacios (sin números ni símbolos)." + RESET);
        }
    }

    // Solicita el teléfono validando con expresión regular que sean exactamente 10 dígitos numéricos
    static String registrarTelefono() {
        String telefono;
        while (true) {
            System.out.println("Ingrese número de telefono (10 digitos):");
            telefono = sc.nextLine().trim();
            if (!telefono.isEmpty() && telefono.matches("^\\d{10}$")) {
                return telefono;
            }
            System.out.println(ROJO + "Número de teléfono invalido. Solo se permiten números (sin letras ni símbolos ni espacios)."+ RESET);
        }
    }
    // ===== Menús Dinámicos, Precios y Nombres (Bloque 2 + Limpieza Bloque 1) =====

    // Devuelve el factor multiplicador de precio según el tamaño de pizza elegido (base Mediana = 1.0)
    static double proporcionTamanio(int opcionT) {
        switch (opcionT) {
            case 1: return 0.3265;
            case 2: return 0.51;
            case 3: return 0.7347;
            case 4: return 1.0;
            case 5: return 1.306;
            case 6: return 2.0408;
            default: return 0;
        }
    }

    // Devuelve el nombre descriptivo y diámetro del tamaño de pizza
    static String nombreTamanio(int opcionT) {
        switch (opcionT) {
            case 1: return "Pizzeta (20cm diámetro)";
            case 2: return "Personal (25cm diámetro)";
            case 3: return "Pequeña (30cm diámetro)";
            case 4: return "Mediana (35cm diámetro)";
            case 5: return "Grande (40cm diámetro)";
            case 6: return "Jumbo (50cm diámetro)";
            default: return "";
        }
    }

    // Muestra en consola el catálogo de tamaños disponibles
    static void mostrarTamanios() {
        System.out.println("===== MENU DE PIZZAS =====");
        System.out.println("Tamaños:");
        for (int i = 1; i <= 6; i++) {
            System.out.println(i + ". " + nombreTamanio(i) + " (factor x" + proporcionTamanio(i) + ")");
        }
    }

    // Solicita cuántas pizzas llevará el cliente
    static int pedirCantidadPizza() {
        System.out.print("¿Cuántas pizzas?: ");
        return leerEntero(1, 999);
    }

    // Devuelve el precio base (tamaño Mediano) según el sabor seleccionado
    static double saborPrecio(int opcionS) {
        switch (opcionS) {
            case 1: return 100;
            case 2: return 149;
            case 3: return 133;
            case 4: return 125;
            case 5: return 139;
            case 6: return 146;
            case 7: return 149;
            default: return 0;
        }
    }

    // Devuelve el nombre de la especialidad de pizza según la opción
    static String nombreSabor(int opcionS) {
        switch (opcionS) {
            case 1: return "Pepperoni";
            case 2: return "Hawaiana";
            case 3: return "Al pastor";
            case 4: return "Cuatro quesos";
            case 5: return "Mexicana";
            case 6: return "BBQ Chicken";
            case 7: return "Especial de la Casa";
            default: return "";
        }
    }

    // Imprime la lista de sabores de pizza con su precio base
    static void mostrarSabor() {
        System.out.println("Sabores de Pizza (precio base Mediana):");
        for (int i = 1; i <= 7; i++) {
            System.out.println(i + ". " + nombreSabor(i) + " - $" + saborPrecio(i));
        }
    }

    // Devuelve el tipo de bebida seleccionada
    static String nombreBebida(int opcionB) {
        switch (opcionB) {
            case 1: return "De sabor";
            case 2: return "Coca Cola";
            case 3: return "Agua";
            default: return "";
        }
    }

    // Muestra las opciones de bebidas
    static void mostrarBebidas() {
        System.out.println("Bebidas:");
        for (int i = 1; i <= 3; i++) {
            System.out.println(i + ". " + nombreBebida(i));
        }
    }

    // Devuelve el precio de la bebida según su presentación (600ml o 2L)
    static double valorBebida(int tamañoBebida) {
        switch (tamañoBebida) {
            case 1: return 12;
            case 2: return 40;
            default: return 0;
        }
    }

    // Devuelve la etiqueta de capacidad de la bebida
    static String tipodeBebida(int tamañoBebida) {
        switch (tamañoBebida) {
            case 1: return "600ml";
            case 2: return "2L";
            default: return "";
        }
    }

    // Muestra los tamaños y precios de las bebidas
    static void mostrarTamanioBebida() {
        System.out.println("Tamaños de bebida:");
        for (int i = 1; i <= 2; i++) {
            System.out.println(i + ". " + tipodeBebida(i) + " - $" + valorBebida(i));
        }
    }

    // Solicita la cantidad de bebidas
    static int pedirCantidadBebida() {
        System.out.print("¿Cuántas bebidas?: ");
        return leerEntero(1, 999);
    }

    // Devuelve el nombre del complemento/extra elegido
    public static String nombreExtras(int opcionE) {
        switch (opcionE) {
            case 1: return "Pan de ajo";
            case 2: return "Dedos de queso";
            default: return "";
        }
    }

    // Devuelve el precio unitario del extra seleccionado
    static double valorExtra(int opcionE) {
        switch (opcionE) {
            case 1: return 31;
            case 2: return 39;
            default: return 0;
        }
    }

    // Muestra el catálogo de extras disponibles
    static void mostrarExtras() {
        System.out.println("Extras:");
        for (int i = 1; i <= 2; i++) {
            System.out.println(i + ". " + nombreExtras(i) + " - $" + valorExtra(i));
        }
    }

    // Solicita la cantidad de extras
    static int pedirCantidadExtras() {
        System.out.print("¿Cuántos extras?: ");
        return leerEntero(1, 999);
    }

    // ===== Módulo Financiero y Ticket Modularizado (Bloque 3) =====

    // Calcula el precio individual de una pizza multiplicando su costo base por el factor de tamaño
    static double calcularPrecioPizza(double precioSabor, double tamañoProporcional) {
        return precioSabor * tamañoProporcional;
    }

    // Calcula el importe por cantidad de pizzas
    static double calcularSubtotalPizzas(int cantidadPizzas, double precioPizza) {
        return cantidadPizzas * precioPizza;
    }

    // Suma el costo total de bebidas y extras
    static double calcularSubtotalExtrasBebidas(int cantidadBebidas, double precioBebida, int cantidadExtras, double precioExtra) {
        return (cantidadBebidas * precioBebida) + (cantidadExtras * precioExtra);
    }

    // Suma el subtotal de pizzas con el de bebidas y extras
    static double calcularSubtotal(double subtotalPizzas, double subtotalExtrasBebidas) {
        return subtotalPizzas + subtotalExtrasBebidas;
    }

    // Aplica un 20% de descuento únicamente sobre las pizzas si el cliente compra 2 o más
    static double calcularDescuento(int cantidadPizzas, double subtotalPizzas) {
        if (cantidadPizzas >= 2) {
            return subtotalPizzas * PORCENTAJE_DESCUENTO;
        }
        return 0.0;
    }

    // Calcula el 16% de IVA después de restar el descuento al subtotal general
    static double calcularIVA(double subtotalGeneral, double descuento) {
        return (subtotalGeneral - descuento) * PORCENTAJE_IVA;
    }

    // Calcula el monto neto final a pagar
    static double calcularTotal(double subtotalGeneral, double descuento, double iva) {
        return (subtotalGeneral - descuento) + iva;
    }

    // --- TICKET MODULARIZADO EN 3 FUNCIONES ---

    // Parte 1 del ticket: Imprime el encabezado y los datos del cliente (asigna "Mostrador" si no se registró)
    static void imprimirEncabezado(String nombreCliente, String registrarTelefono) {
        String clienteFinal = (nombreCliente == null || nombreCliente.trim().isEmpty()) ? "Mostrador" : nombreCliente;
        String telefonoFinal = (registrarTelefono == null || registrarTelefono.trim().isEmpty()) ? "Mostrador" : registrarTelefono;
        System.out.println(CYAN + BOLD + "\n==================================================");
        System.out.println("  ____  _              ____         __ _   ");
        System.out.println(" |  _ \\(_)__________ _/ ___|  ___  / _| |_ ");
        System.out.println(" | |_) | |_  /_  / _` \\___ \\ / _ \\| |_| __|");
        System.out.println(" |  __/| |/ / / / (_| |___) | (_) |  _| |_ ");
        System.out.println(" |_|   |_/__/___\\__,_|____/ \\___/|_|  \\__| ");
        System.out.println("         S I S T E M A  D E  V E N T A S    ");
        System.out.println("==================================================" + RESET);
        System.out.println(AMARILLO + " Cliente: " + RESET + clienteFinal);
        System.out.println(AMARILLO + " Teléfono: " + RESET + telefonoFinal);
        System.out.println(CYAN + "--------------------------------------------------" + RESET);
        System.out.println(BOLD + " DETALLE DE CONSUMO:" + RESET);
    }

    // Parte 2 del ticket: Imprime cada línea de producto adquirido con su cantidad, precio unitario e importe
    static void imprimirDetalle(int cantidad, String descripcion, double precioUnitario) {
        if (cantidad > 0) {
            double importe = cantidad * precioUnitario;
            System.out.println(" • " + descripcion);
            System.out.printf("   Cant: %d | P.Unit: $%.2f | Importe: $%.2f%n", cantidad, precioUnitario, importe);
        }
    }

    // Parte 3 del ticket: Imprime el desglose de subtotales, descuento, IVA y total final
    static void imprimirTotales(double subtotalPizzas, double subtotalExtrasBebidas, double descuento, double iva, double total) {
        double subtotalGeneral = subtotalPizzas + subtotalExtrasBebidas;

        System.out.println(CYAN + "--------------------------------------------------" + RESET);
        System.out.printf(WHITE + " Subtotal Pizzas:         $%.2f%n" + RESET, subtotalPizzas);
        System.out.printf(WHITE + " Subtotal Bebidas/Extras: $%.2f%n" + RESET, subtotalExtrasBebidas);
        System.out.printf(WHITE + " Subtotal General:        $%.2f%n" + RESET, subtotalGeneral);
        System.out.printf(PURPLE + " Descuento (20%% Pizzas): -$%.2f%n" + RESET, descuento);
        System.out.printf(WHITE + " IVA (16%%):               $%.2f%n" + RESET, iva);
        System.out.println(CYAN + "==================================================" + RESET);
        System.out.printf(VERDE + BOLD + " TOTAL A PAGAR:           $%.2f%n" + RESET, total);
        System.out.println(CYAN + "==================================================" + RESET);
        System.out.println(AMARILLO + "       ¡Gracias por su compra en Pizza Soft!      " + RESET);
        System.out.println(CYAN + "==================================================\n" + RESET);
    }

    // ===== Gestión de Arreglos, Búsqueda y Ordenamiento =====

    // Ruta relativa del archivo de texto donde se almacenan los pedidos
    static final String ARCHIVO = "ticketPizza.txt";

    // Guarda el pedido tanto en los arreglos paralelos (memoria RAM) como al final del archivo .txt
    static void guardarPedido(String nombre, String tel, String resumen, double total) {
        // Verifica que no se haya alcanzado el límite máximo del arreglo
        if (totalRegistros >= MAX_REGISTROS) {
            System.out.println(ROJO + "Memoria llena. No se pudo guardar el registro." + RESET);
            return;
        }
        // Asigna valores por defecto si el pedido se hizo sin registro previo de cliente
        String clienteFinal = (nombre == null || nombre.trim().isEmpty()) ? "Mostrador" : nombre.trim();
        String telFinal = (tel == null || tel.trim().isEmpty()) ? "N/A" : tel.trim();
        
        // Almacena los datos en la posición actual de los arreglos paralelos e incrementa el contador
        clientes[totalRegistros] = clienteFinal;
        telefonos[totalRegistros] = telFinal;
        resumenPedidos[totalRegistros] = resumen;
        totalesPedidos[totalRegistros] = total;
        totalRegistros++;

        // Verifica si existe una carpeta padre en la ruta; si no existe, la crea automáticamente
        File archivo = new File(ARCHIVO);
        if (archivo.getParentFile() != null) {
            archivo.getParentFile().mkdirs();
        }

        // Abre el archivo en modo 'append' (true) para agregar el registro sin borrar los anteriores
        // Se usa Locale.US para asegurar que los decimales se escriban con punto (.) y no con coma (,)
        try (FileWriter fw = new FileWriter(archivo, true);
            PrintWriter pw = new PrintWriter(fw)) {
            pw.printf(java.util.Locale.US, "%d;%s;%s;%s;%.2f%n", totalRegistros, clienteFinal, telFinal, resumen, total);
            System.out.println(VERDE + "Pedido guardado en memoria y en " + ARCHIVO + RESET);
        } catch (IOException e) {
            System.out.println(ROJO + "Error al escribir en el archivo: " + e.getMessage() + RESET);
        }
    }

    // Lee e imprime todo el contenido registrado en el archivo ticketPizza.txt
    static void consultarPedidos() {
        System.out.println("\n===== LISTA DE PEDIDOS =====");
        File archivo = new File(ARCHIVO);
        // Verifica si el archivo existe antes de intentar abrirlo para lectura
        if (!archivo.exists()) {
            System.out.println("No hay pedidos registrados o aun no existe " + ARCHIVO);
            return;
        }
        //El archivo existe pero no tiene contenido
        if (archivo.length() == 0) {
            System.out.println("El archivo " + ARCHIVO + " esta vacio.");
            return;
        }
        //Abre y cierra BufferedReader
        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;

            // Lee el archivo hasta llegar al final (cuando readLine() devuelve null)
            while ((linea = br.readLine()) != null) {
                System.out.println(linea); // Imprime la línea actual leída del archivo
            }
        } catch (IOException e) {
            // Captura errores de entrada/salida (permisos, archivo bloqueado, fallo de lectura, etc.)
            System.out.println("No se pudo leer el archivo: " + e.getMessage());
        }
    }

    //lee linea por linea, busca todos los pedidos realizados por el cliente
    static void ejecutarBusqueda() {
        System.out.print("Nombre del cliente a buscar: ");
        String buscado = sc.nextLine();

        // Valida que el usuario no haya dejado el campo vacío
        if (buscado == null || buscado.trim().isEmpty()) {
            System.out.println(ROJO + "Ingresa un nombre de cliente válido." + RESET);
            return;
        }
        // Normaliza el texto buscado eliminando espacios extra y convirtiéndolo a minúsculas
        String objetivo = buscado.trim().toLowerCase();
        File archivo = new File(ARCHIVO);

        // Verifica que el archivo exista y tenga datos antes de iniciar la lectura
        if (!archivo.exists() || archivo.length() == 0) {
            System.out.println("No hay pedidos registrados en " + ARCHIVO);
            return;
        }

        boolean encontrado = false;
        System.out.println("\n===== RESULTADOS DE BÚSQUEDA =====");
        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            // Recorre el archivo línea por línea
            String linea;
            while ((linea = br.readLine()) != null) {
                // Ignora líneas en blanco para evitar errores al dividir
                if (linea.trim().isEmpty()) {
                    continue;
                }
                // Divide la línea usando ';' como separador: [0]=ID, [1]=Cliente, [2]=Tel, [3]=Resumen, [4]=Total
                String[] partes = linea.split(";");
                // Ahora busca coincidencias parciales sin importar mayúsculas/minúsculas
                if (partes.length >= 5 && partes[1].trim().toLowerCase().contains(objetivo)) {
                    System.out.printf("Pedido #%s | Cliente: %s | Tel: %s | Resumen: %s | Total: $%s%n",
                            partes[0].trim(),
                            partes[1].trim(),
                            partes[2].trim(),
                            partes[3].trim(),
                            partes[4].trim());
                    encontrado = true;
                }
            }

            // Si terminó de leer todo el archivo y la bandera sigue en false, informa al usuario
            if (!encontrado) {
                System.out.println(AMARILLO + "No se encontraron pedidos para el cliente: " + buscado.trim() + RESET);
            }
        } catch (IOException e) {
            System.out.println(ROJO + "Error al leer el archivo: " + e.getMessage() + RESET);
        }
    }

    // Ordena los pedidos de menor a mayor según el monto total usando el algoritmo Bubble Sort
    static void ordenarPedidosPorTotal() {
        // Si no hay registros en memoria, detiene la ejecución del método
        if (totalRegistros == 0) {
            System.out.println(AMARILLO + "No hay pedidos en memoria para ordenar." + RESET);
            return;
        }

        // 1. Algoritmo Bubble Sort (Ordenamiento Burbuja)
        // Ciclo externo: controla el número de pasadas necesarias (totalRegistros - 1)
        for (int i = 0; i < totalRegistros - 1; i++) {
            // Ciclo interno: compara elementos adyacentes; en cada pasada los mayores "flotan" al final
            for (int j = 0; j < totalRegistros - i - 1; j++) {
                // Si el total actual es mayor que el siguiente, se realiza el intercambio
                if (totalesPedidos[j] > totalesPedidos[j + 1]) {
                    // Intercambio sincronizado de los 4 arreglos paralelos para mantener la integridad de cada pedido
                    String tempC = clientes[j];
                    clientes[j] = clientes[j + 1];
                    clientes[j + 1] = tempC;

                    String tempTel = telefonos[j];
                    telefonos[j] = telefonos[j + 1];
                    telefonos[j + 1] = tempTel;

                    String tempR = resumenPedidos[j];
                    resumenPedidos[j] = resumenPedidos[j + 1];
                    resumenPedidos[j + 1] = tempR;

                    double tempTot = totalesPedidos[j];
                    totalesPedidos[j] = totalesPedidos[j + 1];
                    totalesPedidos[j + 1] = tempTot;
                }
            }
        }

        // 2. Imprime en consola los arreglos ya ordenados
        System.out.println(VERDE + "\n===== PEDIDOS ORDENADOS POR TOTAL (MENOR A MAYOR) =====" + RESET);
        for (int i = 0; i < totalRegistros; i++) {
            System.out.printf("Pedido #%d | Cliente: %s | Tel: %s | Resumen: %s | Total: $%.2f%n",
                    (i + 1), clientes[i], telefonos[i], resumenPedidos[i], totalesPedidos[i]);
        }

        // 3. Sobrescribe el archivo .txt (false = modo sobrescritura) para reflejar el nuevo orden
        try (FileWriter fw = new FileWriter(ARCHIVO, false);
            PrintWriter pw = new PrintWriter(fw)) {
            for (int i = 0; i < totalRegistros; i++) {
                pw.printf(java.util.Locale.US, "%d;%s;%s;%s;%.2f%n",
                        (i + 1), clientes[i], telefonos[i], resumenPedidos[i], totalesPedidos[i]);
            }
            System.out.println(VERDE + "Archivo " + ARCHIVO + " actualizado con el nuevo orden." + RESET);
        } catch (IOException e) {
            System.out.println(ROJO + "Error al actualizar el archivo: " + e.getMessage() + RESET);
        }
    }

    // ===== Flujo de Pedido con Estado Reiniciado (Bloque 1) =====

    // Gestiona la captura completa de un pedido, realiza los cálculos, imprime el ticket y lo guarda
    static void tomarPedido(String nombre, String telefono) {
        // Variables locales reiniciadas en cada nuevo pedido
        int cantidadPizza;
        int agregarBebida = 0, cantidadBebida = 0;
        int agregarExtras = 0, cantidadExtras = 0;

        String tipoTamaño = "", sabor = "", detallePizzas = "";
        String saborBebida = "Ninguna", tipoBebida = "Ninguno", saborExtras = "Ninguno";

        double tamañoProporcional = 0, precioSabor = 0, precioP = 0;
        double subPizzas = 0, precioBebida = 0, precioExtras = 0;
        double subExtrasBebidas = 0, sub = 0, montoDescuento = 0, ivaMonto = 0, total = 0;

        // Solicita la cantidad de pizzas y recorre un ciclo para configurar cada una individualmente
        cantidadPizza = pedirCantidadPizza();

        for (int i = 1; i <= cantidadPizza; i++) {
            System.out.println("\n--- Pizza " + i + " de " + cantidadPizza + " ---");
            mostrarTamanios();
            System.out.print("Seleccione el número de tamaño: ");
            int opcionT = leerEntero(1, 6);
            tamañoProporcional = proporcionTamanio(opcionT);
            tipoTamaño = nombreTamanio(opcionT);

            mostrarSabor();
            System.out.print("Seleccione un sabor: ");
            int opcionS = leerEntero(1, 7);
            precioSabor = saborPrecio(opcionS);
            sabor = nombreSabor(opcionS);

            // Calcula el precio de esta pizza y lo acumula en el subtotal de pizzas
            precioP = calcularPrecioPizza(precioSabor, tamañoProporcional);
            subPizzas += calcularSubtotalPizzas(1, precioP);
            System.out.printf("Pizza #%d agregada: %s %s ($%.2f)%n", i, sabor, tipoTamaño, precioP);

            // Si hay más de una pizza, va concatenando el detalle individual para el ticket
            if (cantidadPizza > 1) {
                detallePizzas += String.format(" • Pizza #%d: %s %s%n   Cant: 1 | P.Unit: $%.2f | Importe: $%.2f%n",
                        i, sabor, tipoTamaño, precioP, precioP);
            }
        }

        // Selección opcional de bebidas
        System.out.print("¿Desea agregar bebidas? (1 para Sí, 2 para No): ");
        agregarBebida = leerEntero(1, 2);

        if (agregarBebida == 1) {
            mostrarBebidas();
            System.out.print("Seleccione un sabor de bebida: ");
            int opcionB = leerEntero(1, 3);
            saborBebida = nombreBebida(opcionB);

            mostrarTamanioBebida();
            System.out.print("Seleccione un tamaño de bebida: ");
            int opcionV = leerEntero(1, 2);
            precioBebida = valorBebida(opcionV);
            tipoBebida = tipodeBebida(opcionV);
            cantidadBebida = pedirCantidadBebida();
        }

        // Selección opcional de extras
        System.out.print("¿Desea agregar extras? (1 para Sí, 2 para No): ");
        agregarExtras = leerEntero(1, 2);

        if (agregarExtras == 1) {
            mostrarExtras();
            System.out.print("Seleccione el número de extra: ");
            int opcionE = leerEntero(1, 2);
            saborExtras = nombreExtras(opcionE);
            precioExtras = valorExtra(opcionE);
            cantidadExtras = pedirCantidadExtras();
        }

        // 1. Cálculos usando las funciones y constantes
        subExtrasBebidas = calcularSubtotalExtrasBebidas(cantidadBebida, precioBebida, cantidadExtras, precioExtras);
        sub = calcularSubtotal(subPizzas, subExtrasBebidas);
        montoDescuento = calcularDescuento(cantidadPizza, subPizzas);
        ivaMonto = calcularIVA(sub, montoDescuento);
        total = calcularTotal(sub, montoDescuento, ivaMonto);

        // 2. Impresión del Ticket dividido en 3 partes
        imprimirEncabezado(nombre, telefono);

        if (cantidadPizza == 1) {
            imprimirDetalle(1, "Pizza " + sabor + " " + tipoTamaño, precioP);
        } else {
            System.out.print(detallePizzas);
        }

        if (agregarBebida == 1) {
            imprimirDetalle(cantidadBebida, "Bebida " + saborBebida + " (" + tipoBebida + ")", precioBebida);
        }
        if (agregarExtras == 1) {
            imprimirDetalle(cantidadExtras, "Extra " + saborExtras, precioExtras);
        }

        imprimirTotales(subPizzas, subExtrasBebidas, montoDescuento, ivaMonto, total);

        // 3. Construcción del resumen y guardado en memoria/archivo
        String resumen = cantidadPizza + " pizza(s) | Bebidas: " + cantidadBebida + " | Extras: " + cantidadExtras;
        guardarPedido(nombre, telefono, resumen, total);
    }

    // ===== Main =====
    public static void main(String[] args)throws IOException {
        mostrarBienvenida();

        // Verifica si el usuario desea iniciar el sistema
        if (iniciarSistema() == 1) {
            int opcionMenu;
            String nombre = "";
            String telefono = "";

            // Ciclo principal del menú que se repite hasta que el usuario elija la opción 6 (Salir)
            do {
                opcionMenu = menuPrincipal();
                switch (opcionMenu) {
                    case 1:
                        // Captura los datos del cliente para el próximo pedido
                        nombre = registrarCliente();
                        telefono = registrarTelefono();
                        break;
                    case 2:
                        // Toma el pedido con los datos capturados y luego los limpia para el siguiente cliente
                        tomarPedido(nombre, telefono);
                        nombre = "";
                        telefono = "";
                        break;
                    case 3:
                        // Muestra todos los pedidos guardados en el archivo .txt
                        consultarPedidos();
                        break;
                    case 4:
                        // Busca pedidos filtrando por nombre de cliente en el archivo .txt
                        ejecutarBusqueda();
                        break;
                    case 5:
                        // Ordena los pedidos de menor a mayor total (Bubble Sort) y actualiza el archivo
                        ordenarPedidosPorTotal();
                        break;
                    case 6:
                        System.out.println("¡Gracias por usar el sistema de Pizza Soft!");
                        break;
                }
            } while (opcionMenu != 6);
        } else {
            System.out.println("¡Gracias por usar el sistema de Pizza Soft!");
        }

        sc.close();// Cierra el Scanner para liberar recursos
    }
}
