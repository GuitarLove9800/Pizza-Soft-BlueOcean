import java.util.Scanner;

public class pizzeria {
    static Scanner sc = new Scanner(System.in);

    // Códigos ANSI para dar color en la terminal
    public static final String RESET = "\u001B[0m";
    public static final String ROJO = "\u001B[31m";
    public static final String NARANJA = "\u001B[38;5;208m";
    public static final String AMARILLO = "\u001B[33m";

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


    // ===== Funciones =====

    // Función universal de validación de enteros dentro de [minimo, maximo]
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

    // Menú principal
    static int menuPrincipal() {
        System.out.println("=====================================");
        System.out.println("═════════════════════════════════════════════");
        System.out.println("Pizza Soft by BlueOcean - Menú");
        System.out.println(" 1 · Registrar Cliente ");
        System.out.println(" 2 · Realizar Pedido");
        System.out.println(" 3 · Salir ");
        System.out.print("· Seleccione una Opción · ");
        return leerEntero(1, 3);
    }

    // Registrar cliente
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

    // Menú tamaños de pizza
    static int menuTamaños() {
        System.out.println("===== MENU DE PIZZAS =====");
        System.out.println("Tamaños:");
        System.out.println("1. Pizzeta (20cm diámetro)");
        System.out.println("2. Personal (25cm diámetro)");
        System.out.println("3. Pequeña (30cm diámetro)");
        System.out.println("4. Mediana (35cm diámetro)");
        System.out.println("5. Grande (40cm diámetro)");
        System.out.println("6. Jumbo (50cm diámetro)");
        System.out.print("Seleccione el número de tamaño: ");
        return leerEntero(1, 6);
    }

    // El precio proporcional de cada tamaño
    static double proporcionTamaño(int opcionTamaños) {
        switch (opcionTamaños) {
            case 1: return 0.3265;
            case 2: return 0.51;
            case 3: return 0.7347;
            case 4: return 1.0;
            case 5: return 1.306;
            case 6: return 2.0408;
            default: return 0;
        }
    }

    // El nombre para que aparezca en el ticket
    static String nombreTamaño(int opcionTamaños) {
        switch (opcionTamaños) {
            case 1: return "Pizzeta (20cm diámetro)";
            case 2: return "Personal (25cm diámetro)";
            case 3: return "Pequeña (30cm diámetro)";
            case 4: return "Mediana (35cm diámetro)";
            case 5: return "Grande (40cm diámetro)";
            case 6: return "Jumbo (50cm diámetro)";
            default: return "";
        }
    }

    // La cantidad de pizzas
    static int pedirCantidadPizza() {
        System.out.print("¿Cuántas pizzas?: ");
        return leerEntero(1, 999);
    }

    // Menú de sabores de pizza
    static int menuSaborPizza() {
        System.out.println("Sabores de Pizza:");
        System.out.println("1. Pepperoni");
        System.out.println("2. Hawaiana");
        System.out.println("3. Al pastor");
        System.out.println("4. Cuatro quesos");
        System.out.println("5. Mexicana");
        System.out.println("6. BBQ Chicken");
        System.out.println("7. Especial de la Casa");
        System.out.print("Seleccione el sabor de la pizza: ");
        return leerEntero(1, 7);
    }

    // El precio de cada sabor de pizza
    static double saborPrecio(int opcionPizzas) {
        switch (opcionPizzas) {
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

    // El nombre de la pizza en el ticket
    static String nombreSabor(int opcionPizzas) {
        switch (opcionPizzas) {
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

    // Menú de bebidas
    static int menuBebida() {
        System.out.println("Bebidas:");
        System.out.println("1. De sabor");
        System.out.println("2. Coca Cola");
        System.out.println("3. Agua");
        System.out.print("Seleccione una bebida: ");
        return leerEntero(1, 3);
    }

    // El nombre que aparece en el ticket
    static String nombreBebida(int opcionBebida) {
        switch (opcionBebida) {
            case 1: return "De sabor";
            case 2: return "Coca Cola";
            case 3: return "Agua";
            default: return "";
        }
    }

    // Menú de tamaños de bebida
    static int menuTamañoBebida() {
        System.out.println("Tamaños de bebida:");
        System.out.println("1. 600 ml");
        System.out.println("2. 2 L");
        System.out.print("Seleccione tamaño: ");
        return leerEntero(1, 2);
    }

    // El precio de la bebida
    static double valorBebida(int tamañoBebida) {
        switch (tamañoBebida) {
            case 1: return 12;
            case 2: return 40;
            default: return 0;
        }
    }

    // El tamaño que se ve en el ticket
    static String tipodeBebida(int tamañoBebida) {
        switch (tamañoBebida) {
            case 1: return "600ml";
            case 2: return "2L";
            default: return "";
        }
    }

    // Cantidad de bebidas
    static int pedirCantidadBebida() {
        System.out.print("¿Cuántas bebidas?: ");
        return leerEntero(1, 999);
    }

    // Menú de extras
    static int menuExtras() {
        System.out.println("Extras:");
        System.out.println("1. Pan de ajo");
        System.out.println("2. Dedos de queso");
        System.out.print("Seleccione un extra: ");
        return leerEntero(1, 2);
    }

    // El nombre que se muestra en el ticket
    public static String nombreExtras(int opcionExtras) {
        switch (opcionExtras) {
            case 1: return "Pan de ajo";
            case 2: return "Dedos de queso";
            default: return "";
        }
    }

    // Precio de los extras
    static double valorExtra(int opcionExtras) {
        switch (opcionExtras) {
            case 1: return 31;
            case 2: return 39;
            default: return 0;
        }
    }

    // Cantidad de extras
    static int pedirCantidadExtras() {
        System.out.print("¿Cuántos extras?: ");
        return leerEntero(1, 999);
    }


//Funciones de Pablo
    static double calcularPrecioPizza(double precioSabor, double tamañoProporcional) {
    return precioSabor * tamañoProporcional;
    }
    
    static double calcularSubtotal(double cantidadP, double precioP, double cantidadB, double precioBebida, double cantidadE, double precioExtras) {
    return (cantidadP * precioP) + (cantidadB * precioBebida) + (cantidadE * precioExtras);
    }

    static void Ticket(String nombre, String sabor, String tipoTamaño, double precioP, int cantidadP, int agregarBebida, String saborBebida, String tipoBebida, double precioBebida, int cantidadB, int agregarExtras, String saborExtras, double precioExtras, int cantidadE, double sub, double montoDescuento, double ivaMonto, double total) { 
        // Códigos ANSI para dar color y estilo en la consola
        final String RESET = "\u001B[0m";
        final String BOLD = "\u001B[1m";
        final String CYAN = "\u001B[36m";
        final String GREEN = "\u001B[32m";
        final String YELLOW = "\u001B[33m";
        final String PURPLE = "\u001B[35m";
        final String WHITE = "\u001B[37m";
        System.out.println(CYAN + BOLD + "\n==================================================");
        System.out.println("  ____  _              ____         __ _   ");
        System.out.println(" |  _ \\(_)__________ _/ ___|  ___  / _| |_ ");
        System.out.println(" | |_) | |_  /_  / _` \\___ \\ / _ \\| |_| __|");
        System.out.println(" |  __/| |/ / / / (_| |___) | (_) |  _| |_ ");
        System.out.println(" |_|   |_/__/___\\__,_|____/ \\___/|_|  \\__| ");
        System.out.println("         S I S T E M A  D E  V E N T A S    ");
        System.out.println("==================================================" + RESET);
        
        System.out.println(YELLOW + " Cliente: " + RESET + (nombre.isEmpty() ? "Mostrador" : nombre));
        System.out.println(CYAN + "--------------------------------------------------" + RESET);
        System.out.println(BOLD + " DETALLE DE CONSUMO:" + RESET);
        
        // Detalle de la Pizza
        System.out.println(" • Pizza: " + sabor + " " + tipoTamaño);
        System.out.println("   Cant: " + cantidadP + " | P.Unit: $" + String.format("%.2f", precioP));
        
        // Detalle de Bebida (Si se agregó)
        if (agregarBebida == 1) {
            System.out.println(" • Bebida: " + saborBebida + " (" + tipoBebida + ")");
            System.out.println("   Cant: " + cantidadB + " | P.Unit: $" + String.format("%.2f", precioBebida));
        }
        
        // Detalle de Extras (Si se agregó)
        if (agregarExtras == 1) {
            System.out.println(" • Extra: " + saborExtras);
            System.out.println("   Cant: " + cantidadE + " | P.Unit: $" + String.format("%.2f", precioExtras));
        }
        
        System.out.println(CYAN + "--------------------------------------------------" + RESET);
        System.out.println(WHITE + " Subtotal:          $" + String.format("%.2f", sub) + RESET);
        System.out.println(PURPLE + " Descuento:        -$" + String.format("%.2f", montoDescuento) + RESET);
        System.out.println(WHITE + " IVA (16%):         $" + String.format("%.2f", ivaMonto) + RESET);
        System.out.println(CYAN + "==================================================" + RESET);
        System.out.println(GREEN + BOLD + " TOTAL A PAGAR:     $" + String.format("%.2f", total) + RESET);
        System.out.println(CYAN + "==================================================" + RESET);
        System.out.println(YELLOW + "       ¡Gracias por su compra en Pizza Soft!      " + RESET);
        System.out.println(CYAN + "==================================================\n" + RESET);
    }

    static int iniciarSistema() {
        System.out.print("¿Desea iniciar el sistema de ventas? (1 para Sí, 2 para No): ");
        return leerEntero(1, 2);
    }

    // Flujo completo de un pedido con estado reiniciado
    static void tomarPedido(String nombre) {
        int opcionTamaños, cantidadPizza, opcionPizzas;
        int agregarBebida = 0, opcionBebida = 0, tamañoBebida = 0, cantidadBebida = 0;
        int agregarExtras = 0, opcionExtras = 0, cantidadExtras = 0;

        String tipoTamaño = "", sabor = "", detallePizzas = "";
        String saborBebida = "Ninguna", tipoBebida = "Ninguno", saborExtras = "Ninguno";

        double tamañoProporcional = 0, precioSabor = 0, precioP = 0, subtotalPizzas = 0;
        double precioBebida = 0, precioExtras = 0, sub = 0, descuento = 0.20, montoDescuento = 0, ivaMonto = 0, total = 0;

        cantidadPizza = pedirCantidadPizza();

        for (int i = 1; i <= cantidadPizza; i++) {
            System.out.println("\n--- Pizza " + i + " de " + cantidadPizza + " ---");
            opcionTamaños = menuTamaños();
            tamañoProporcional = proporcionTamaño(opcionTamaños);
            tipoTamaño = nombreTamaño(opcionTamaños);

            opcionPizzas = menuSaborPizza();
            precioSabor = saborPrecio(opcionPizzas);
            sabor = nombreSabor(opcionPizzas);

            precioP = calcularPrecioPizza(precioSabor, tamañoProporcional);
            subtotalPizzas += precioP;
            System.out.println("Pizza #" + i + " agregada: " + sabor + " " + tipoTamaño + " ($" + String.format("%.2f", precioP) + ")");

            if (cantidadPizza == 1) {
                detallePizzas = sabor;
            } else {
                if (i > 1) {
                    detallePizzas += ", ";
                }
                detallePizzas += sabor + " " + tipoTamaño + " ($" + String.format("%.2f", precioP) + ")";
            }
        }

        System.out.print("¿Desea agregar bebidas? (1 para Sí, 2 para No): ");
        agregarBebida = leerEntero(1, 2);

        if (agregarBebida == 1) {
            opcionBebida = menuBebida();
            saborBebida = nombreBebida(opcionBebida);
            tamañoBebida = menuTamañoBebida();
            precioBebida = valorBebida(tamañoBebida);
            tipoBebida = tipodeBebida(tamañoBebida);
            cantidadBebida = pedirCantidadBebida();
        }

        System.out.print("¿Desea agregar extras? (1 para Sí, 2 para No): ");
        agregarExtras = leerEntero(1, 2);

        if (agregarExtras == 1) {
            opcionExtras = menuExtras();
            saborExtras = nombreExtras(opcionExtras);
            precioExtras = valorExtra(opcionExtras);
            cantidadExtras = pedirCantidadExtras();
        }

        sub = calcularSubtotal(1, subtotalPizzas, cantidadBebida, precioBebida, cantidadExtras, precioExtras);

        if (cantidadPizza >= 2) {
            montoDescuento = sub * descuento;
        } else {
            montoDescuento = 0;
        }

        ivaMonto = (sub - montoDescuento) * 0.16;
        total = (sub - montoDescuento) + ivaMonto;

        double precioTicketP = (cantidadPizza > 1) ? (subtotalPizzas / cantidadPizza) : subtotalPizzas;
        String tamanoTicket = (cantidadPizza > 1) ? "" : tipoTamaño;

        Ticket(nombre, detallePizzas, tamanoTicket, precioTicketP, cantidadPizza, agregarBebida, saborBebida, tipoBebida, precioBebida, cantidadBebida, agregarExtras, saborExtras, precioExtras, cantidadExtras, sub, montoDescuento, ivaMonto, total);
    }

    // ===== Main =====
    public static void main(String[] args) {
        mostrarBienvenida();

        if (iniciarSistema() == 1) {
            int opcionMenu;
            String nombre = "Mostrador";

            do {
                opcionMenu = menuPrincipal();
                switch (opcionMenu) {
                    case 1:
                        nombre = registrarCliente();
                        break;
                    case 2:
                        tomarPedido(nombre);
                        nombre = "Mostrador";
                        break;
                    case 3:
                        System.out.println("¡Gracias por usar el sistema de Pizza Soft!");
                        break;
                }
            } while (opcionMenu != 3);
        } else {
            System.out.println("¡Gracias por usar el sistema de Pizza Soft!");
        }

        sc.close();
    }
}