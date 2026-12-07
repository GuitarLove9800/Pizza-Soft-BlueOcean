import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

public class pizzeria {
    static Scanner sc = new Scanner(System.in);
    
    // Códigos ANSI para dar color en la terminal
    public static final String RESET = "\u001B[0m";
    public static final String ROJO = "\u001B[31m";
    public static final String NARANJA = "\u001B[38;5;208m";
    public static final String AMARILLO = "\u001B[33m";
    public static final String CYAN = "\u001B[36m";
    public static final String VERDE = "\u001B[32m";
    public static final String BOLD = "\u001B[1m";
    public static final String PURPLE = "\u001B[35m";
    public static final String WHITE = "\u001B[37m";

    // Constantes financieras
    public static final double PORCENTAJE_DESCUENTO = 0.20;
    public static final double PORCENTAJE_IVA = 0.16;

    // Arreglos paralelos globales
    public static final int MAX_REGISTROS = 50;
    static String[] clientes = new String[MAX_REGISTROS];
    static String[] telefonos = new String[MAX_REGISTROS];
    static String[] resumenPedidos = new String[MAX_REGISTROS];
    static double[] totalesPedidos = new double[MAX_REGISTROS];
    static int totalRegistros = 0;

    // Mostrar bienvenida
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

    static int leerEntero(int minimo, int maximo) {
        int valor;
        while (true) {
            if (!sc.hasNextInt()) {
                System.out.print(ROJO + "Entrada inválida. Ingrese un número entero entre " + minimo + " y " + maximo + ": " + RESET);
                sc.nextLine();
                continue;
            }
            valor = sc.nextInt();
            sc.nextLine();
            if (valor < minimo || valor > maximo) {
                System.out.print(ROJO + "Valor fuera de rango. Ingrese un número entre " + minimo + " y " + maximo + ": " + RESET);
            } else {
                return valor;
            }
        }
    }

    static int iniciarSistema() {
        System.out.print("¿Desea iniciar el sistema de ventas? (1 para Sí, 2 para No): ");
        return leerEntero(1, 2);
    }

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

    static String regisrtrarTelefono() {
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

    static void mostrarTamanios() {
        System.out.println("===== MENU DE PIZZAS =====");
        System.out.println("Tamaños:");
        for (int i = 1; i <= 6; i++) {
            System.out.println(i + ". " + nombreTamanio(i) + " (factor x" + proporcionTamanio(i) + ")");
        }
    }

    static int pedirCantidadPizza() {
        System.out.print("¿Cuántas pizzas?: ");
        return leerEntero(1, 999);
    }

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

    static void mostrarSabor() {
        System.out.println("Sabores de Pizza (precio base Mediana):");
        for (int i = 1; i <= 7; i++) {
            System.out.println(i + ". " + nombreSabor(i) + " - $" + saborPrecio(i));
        }
    }

    static String nombreBebida(int opcionB) {
        switch (opcionB) {
            case 1: return "De sabor";
            case 2: return "Coca Cola";
            case 3: return "Agua";
            default: return "";
        }
    }

    static void mostrarBebidas() {
        System.out.println("Bebidas:");
        for (int i = 1; i <= 3; i++) {
            System.out.println(i + ". " + nombreBebida(i));
        }
    }

    static double valorBebida(int tamañoBebida) {
        switch (tamañoBebida) {
            case 1: return 12;
            case 2: return 40;
            default: return 0;
        }
    }

    static String tipodeBebida(int tamañoBebida) {
        switch (tamañoBebida) {
            case 1: return "600ml";
            case 2: return "2L";
            default: return "";
        }
    }

    static void mostrarTamanioBebida() {
        System.out.println("Tamaños de bebida:");
        for (int i = 1; i <= 2; i++) {
            System.out.println(i + ". " + tipodeBebida(i) + " - $" + valorBebida(i));
        }
    }

    static int pedirCantidadBebida() {
        System.out.print("¿Cuántas bebidas?: ");
        return leerEntero(1, 999);
    }

    public static String nombreExtras(int opcionE) {
        switch (opcionE) {
            case 1: return "Pan de ajo";
            case 2: return "Dedos de queso";
            default: return "";
        }
    }

    static double valorExtra(int opcionE) {
        switch (opcionE) {
            case 1: return 31;
            case 2: return 39;
            default: return 0;
        }
    }

    static void mostrarExtras() {
        System.out.println("Extras:");
        for (int i = 1; i <= 2; i++) {
            System.out.println(i + ". " + nombreExtras(i) + " - $" + valorExtra(i));
        }
    }

    static int pedirCantidadExtras() {
        System.out.print("¿Cuántos extras?: ");
        return leerEntero(1, 999);
    }

    // ===== Módulo Financiero y Ticket Modularizado (Bloque 3) =====

    static double calcularPrecioPizza(double precioSabor, double tamañoProporcional) {
        return precioSabor * tamañoProporcional;
    }

    static double calcularSubtotalPizzas(int cantidadPizzas, double precioPizza) {
        return cantidadPizzas * precioPizza;
    }

    static double calcularSubtotalExtrasBebidas(int cantidadBebidas, double precioBebida, int cantidadExtras, double precioExtra) {
        return (cantidadBebidas * precioBebida) + (cantidadExtras * precioExtra);
    }

    static double calcularSubtotal(double subtotalPizzas, double subtotalExtrasBebidas) {
        return subtotalPizzas + subtotalExtrasBebidas;
    }

    static double calcularDescuento(int cantidadPizzas, double subtotalPizzas) {
        if (cantidadPizzas >= 2) {
            return subtotalPizzas * PORCENTAJE_DESCUENTO;
        }
        return 0.0;
    }

    static double calcularIVA(double subtotalGeneral, double descuento) {
        return (subtotalGeneral - descuento) * PORCENTAJE_IVA;
    }

    static double calcularTotal(double subtotalGeneral, double descuento, double iva) {
        return (subtotalGeneral - descuento) + iva;
    }

    // --- TICKET MODULARIZADO EN 3 FUNCIONES ---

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

    static void imprimirDetalle(int cantidad, String descripcion, double precioUnitario) {
        if (cantidad > 0) {
            double importe = cantidad * precioUnitario;
            System.out.println(" • " + descripcion);
            System.out.printf("   Cant: %d | P.Unit: $%.2f | Importe: $%.2f%n", cantidad, precioUnitario, importe);
        }
    }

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

    // Declaración de archivo
    static final String ARCHIVO = "ticketPizza.txt";

    static void guardarPedido(String nombre, String tel, String resumen, double total) {
        if (totalRegistros >= MAX_REGISTROS) {
            System.out.println(ROJO + "Memoria llena. No se pudo guardar el registro." + RESET);
            return;
        }
        String clienteFinal = (nombre == null || nombre.trim().isEmpty()) ? "Mostrador" : nombre.trim();
        String telFinal = (tel == null || tel.trim().isEmpty()) ? "N/A" : tel.trim();
        
        // Guarda en memoria
        clientes[totalRegistros] = clienteFinal;
        telefonos[totalRegistros] = telFinal;
        resumenPedidos[totalRegistros] = resumen;
        totalesPedidos[totalRegistros] = total;
        totalRegistros++;

        // Crea la carpeta C:/java automáticamente si no existe
        File archivo = new File(ARCHIVO);
        if (archivo.getParentFile() != null) {
            archivo.getParentFile().mkdirs();
        }

        // Guardar en el archivo (usando Locale.US para evitar problemas con comas decimales)
        try (FileWriter fw = new FileWriter(archivo, true);
            PrintWriter pw = new PrintWriter(fw)) {
            pw.printf(java.util.Locale.US, "%d;%s;%s;%s;%.2f%n", totalRegistros, clienteFinal, telFinal, resumen, total);
            System.out.println(VERDE + "Pedido guardado en memoria y en " + ARCHIVO + RESET);
        } catch (IOException e) {
            System.out.println(ROJO + "Error al escribir en el archivo: " + e.getMessage() + RESET);
        }
    }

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

    //lee linea por linea, busca todas los pedidos realizados por el cliente
    static void ejecutarBusqueda() {
        System.out.print("Nombre del cliente a buscar: ");
        String buscado = sc.nextLine();

        if (buscado == null || buscado.trim().isEmpty()) {
            System.out.println(ROJO + "Ingresa un nombre de cliente válido." + RESET);
            return;
        }
        String objetivo = buscado.trim().toLowerCase();
        File archivo = new File(ARCHIVO);

        if (!archivo.exists() || archivo.length() == 0) {
            System.out.println("No hay pedidos registrados en " + ARCHIVO);
            return;
        }

        boolean encontrado = false;
        System.out.println("\n===== RESULTADOS DE BÚSQUEDA =====");
        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                if (linea.trim().isEmpty()) {
                    continue;
                }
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

            if (!encontrado) {
                System.out.println(AMARILLO + "No se encontraron pedidos para el cliente: " + buscado.trim() + RESET);
            }
        } catch (IOException e) {
            System.out.println(ROJO + "Error al leer el archivo: " + e.getMessage() + RESET);
        }
    }

    static void ordenarPedidosPorTotal() {
        if (totalRegistros == 0) {
            System.out.println(AMARILLO + "No hay pedidos en memoria para ordenar." + RESET);
            return;
        }

        // 1. Ordenamiento Bubble Sort
        for (int i = 0; i < totalRegistros - 1; i++) {
            for (int j = 0; j < totalRegistros - i - 1; j++) {
                if (totalesPedidos[j] > totalesPedidos[j + 1]) {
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

        // 2. Mostrar los pedidos ya ordenados en la consola
        System.out.println(VERDE + "\n===== PEDIDOS ORDENADOS POR TOTAL (MENOR A MAYOR) =====" + RESET);
        for (int i = 0; i < totalRegistros; i++) {
            System.out.printf("Pedido #%d | Cliente: %s | Tel: %s | Resumen: %s | Total: $%.2f%n",
                    (i + 1), clientes[i], telefonos[i], resumenPedidos[i], totalesPedidos[i]);
        }

        // 3. Sobrescribir el archivo .txt (el 'false' en FileWriter reemplaza el contenido anterior)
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

    static void tomarPedido(String nombre, String telefono) {
        int cantidadPizza;
        int agregarBebida = 0, cantidadBebida = 0;
        int agregarExtras = 0, cantidadExtras = 0;

        String tipoTamaño = "", sabor = "", detallePizzas = "";
        String saborBebida = "Ninguna", tipoBebida = "Ninguno", saborExtras = "Ninguno";

        double tamañoProporcional = 0, precioSabor = 0, precioP = 0;
        double subPizzas = 0, precioBebida = 0, precioExtras = 0;
        double subExtrasBebidas = 0, sub = 0, montoDescuento = 0, ivaMonto = 0, total = 0;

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

            precioP = calcularPrecioPizza(precioSabor, tamañoProporcional);
            subPizzas += calcularSubtotalPizzas(1, precioP);
            System.out.printf("Pizza #%d agregada: %s %s ($%.2f)%n", i, sabor, tipoTamaño, precioP);

            if (cantidadPizza > 1) {
                detallePizzas += String.format(" • Pizza #%d: %s %s%n   Cant: 1 | P.Unit: $%.2f | Importe: $%.2f%n",
                        i, sabor, tipoTamaño, precioP, precioP);
            }
        }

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

        String resumen = cantidadPizza + " pizza(s) | Bebidas: " + cantidadBebida + " | Extras: " + cantidadExtras;
        guardarPedido(nombre, telefono, resumen, total);
    }

    // ===== Main =====
    public static void main(String[] args)throws IOException {
        mostrarBienvenida();

        if (iniciarSistema() == 1) {
            int opcionMenu;
            String nombre = "";
            String telefono = "";

            do {
                opcionMenu = menuPrincipal();
                switch (opcionMenu) {
                    case 1:
                        nombre = registrarCliente();
                        telefono = regisrtrarTelefono();
                        break;
                    case 2:
                        tomarPedido(nombre, telefono);
                        nombre = "";
                        telefono = "";
                        break;
                    case 3:
                        consultarPedidos();
                        break;
                    case 4:
                        ejecutarBusqueda();
                        break;
                    case 5:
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

        sc.close();
    }
}
