import java.util.Scanner;
public class pizzeria {
    static Scanner sc = new Scanner(System.in);// declare Scanner como variable global ---- 

    // * Estilos de Comentarios
    // Comentario Normal
    // ! Este método quedará obsoleto en la próxima versión
    // ! ERROR / ALERTA: No modificar este bloque sin autorización del equipo
    // ? ¿Deberíamos cachear esta respuesta aquí?
    // TODO: implementar validación de token 
    // // const valorViejo = 10;

     // Códigos ANSI para dar color en la terminal
    public static final String RESET = "\u001B[0m";
    public static final String ROJO = "\u001B[31m";
    public static final String NARANJA = "\u001B[38;5;208m"; // Naranja brillante
    public static final String AMARILLO = "\u001B[33m";
    public static final String CYAN = "\u001B[36m";
    public static final String VERDE = "\u001B[32m";
    public static final String BOLD = "\u001B[1m";
    public static final String PURPLE = "\u001B[35m";
    public static final String WHITE = "\u001B[37m";

    // Constantes financieras
    public static final double PORCENTAJE_DESCUENTO = 0.20;
    public static final double PORCENTAJE_IVA = 0.16;

    //? Mostrar Bienvenida-----
    static void mostrarBienvenida(){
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


// ? ---------------------Funciones---------------------------------------------------------------------------------------------------

            //Menu principal
            static int menuPrincipal(){
                    System.out.println("=====================================");
                    System.out.println("═════════════════════════════════════════════");
                    System.out.println("Pizza Soft by BlueOcean - Menú");
                    System.out.println(" 1 · Registrar CLiente ");
                    System.out.println(" 2 · Realizar Pedido");
                    System.out.println(" 3 · Salir ");
                    System.out.println("· Seleccione un Opción · ");
                    while (!sc.hasNextInt()) { //! while(!sc.hasNextInt()) sirve para validar que el usuario solo ingrese numeros enteros
                        System.out.print("Entrada inválida. Ingrese un número: ");
                        sc.next();
                    }
                    int opcion = sc.nextInt();
                    sc.nextLine(); // Limpiar buffer
                    return opcion;
                }
            
            //Registrar cliente
            static String registrarCliente() {
                System.out.println("===== REGISTRO DE CLIENTE =====");
                System.out.print("Ingrese nombre: ");
                return sc.nextLine();
            }

        //El precio de cada tamaño
        static double proporcionTamanio(int opcionT) {
        switch (opcionT) {
            case 1: return 0.3265;
            case 2: return 0.51;
            case 3: return 0.7347;
            case 4: return 1.0;
            case 5: return 1.306;
            case 6: return 2.0408;
            default:
                System.out.println("Opcion no valida. Se asigna Mediana por defecto.");
                return 1.0;
            }
        }

        //El nombre para que aparesca en el ticket
        static String nombreTamanio(int opcionT) {
            switch (opcionT) {
                case 1: return "Pizzeta (20cm diámetro)";
                case 2: return "Personal (25cm diámetro)";
                case 3: return "Pequeña (30cm diámetro)";
                case 4: return "Mediana (35cm diámetro)";
                case 5: return "Grande (40cm diámetro)";
                case 6: return "Jumbo (50cm diámetro)";
                default: return "Mediana (35cm diámetro)";
            }
        }
        //menu tamaños
        static void mostrarTamanios(){
            System.out.println("===== MENU DE PIZZAS =====");
            System.out.println("Tamaños:");
            for (int i = 1; i <= 6; i++){
                System.out.println(i + ". " + nombreTamanio(i) + " $" + proporcionTamanio(i));
            }
        }

        //la cantidad de pizza
        static int pedirCantidadPizza() {
            System.out.print("¿Cuántas pizzas?: ");
            while (!sc.hasNextInt()) {
                System.out.print("Ingrese un número válido: ");
                sc.next();
            }
            int cantidad = sc.nextInt();
            sc.nextLine();
            while (cantidad <= 0) {
                System.out.print("Debe ser al menos 1. Intenta de nuevo: ");
                cantidad = sc.nextInt();
                sc.nextLine();
            }
            return cantidad;
        }

        //el precio de cada sabor de pizza
        static double saborPrecio(int opcionS) {
        switch (opcionS) {
            case 1: return 100;
            case 2: return 149;
            case 3: return 133;
            case 4: return 125;
            case 5: return 139;
            case 6: return 146;
            case 7: return 149;
            default:
                System.out.println("Sabor no encontrado. Se asigna Pepperoni por defecto.");
                return 100;
        }
    }

        //el nombre de la pizza en el ticket
        static String nombreSabor(int opcionS) {
            switch (opcionS) {
                case 1: return "Pepperoni";
                case 2: return "Hawaiana";
                case 3: return "Al pastor";
                case 4: return "Cuatro quesos";
                case 5: return "Mexicana";
                case 6: return "BBQ Chicken";
                case 7: return "Especial de la Casa";
                default: return "Pepperoni";
            }
        }
        //menu de los sabores
        static void mostrarSabor(){
            System.out.println("Sabores de Pizza:");
            for (int i = 1; i <= 7; i++){
                System.out.println(i + ". " + nombreSabor(i) + " $" + saborPrecio(i));
            }
        }

    //el nombre que aparece en el ticket
    static String nombreBebida(int opcionB) {
        switch (opcionB) {
            case 1: return "De sabor";
            case 2: return "Coca Cola";
            case 3: return "Agua";
            default: return "No disponible";
        }
    }
    //menu bebidas
    static void mostrarBebidas(){
        System.out.println("Bebidas:");
        for(int i=1; i<=3; i++){
            System.out.println(i + ". "+ nombreBebida(i));
        }
    }

    //el precio de la bebida
    static double valorBebida(int tamañoBebida) {
        switch (tamañoBebida) {
            case 1: return 12;
            case 2: return 40;
            default: return 0;
        }
    }

    //el tamaño que se ve en el ticket
    static String tipodeBebida(int tamañoBebida) {
        switch (tamañoBebida) {
            case 1: return "600ml";
            case 2: return "2L";
            default: return "N/A";
        }
    }
    //menu de tamaños de bebida
    static void mostrarTamanioBebida(){
        System.out.println("Tamaños de bebida:");
        for(int i=1; i<= 2; i++){
            System.out.println(i+ ". "+ tipodeBebida(i)+ " $"+ valorBebida(i));
        }
    }

    //cantidad de bebidas
    static int pedirCantidadBebida() {
        System.out.print("¿Cuantas bebidas?: ");
        while (!sc.hasNextInt()) {
            System.out.print("Ingrese número válido: ");
            sc.next();
        }
        int cantidad = sc.nextInt();
        sc.nextLine();
        return cantidad;
    }

    //el nombre que se muestra en el titulo
        public static String nombreExtras(int opcionE) {
        switch (opcionE) {
            case 1: return "Pan de ajo";
            case 2: return "Dedos de queso";
            default: return "No disponible";
        }
    }

    //precio de los extras
    static double valorExtra(int opcionE) {
        switch (opcionE) {
            case 1: return 31;
            case 2: return 39;
            default: return 0;
        }
    }
    //menu de extras
    static void mostrarExtras(){
        System.out.println("Extras:");
        for(int i=1; i<= 2; i++){
            System.out.println(i+ ". "+ nombreExtras(i) + " $"+ valorExtra(i));
        }
    }

    //cantidad de extras
    static int pedirCantidadExtras() {
        System.out.print("¿Cuantos extras?: ");
        while (!sc.hasNextInt()) {
            System.out.print("Ingrese número válido: ");
            sc.next();
        }
        int cantidad = sc.nextInt();
        sc.nextLine();
        return cantidad;
    }


//Funciones de Pablo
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

    static void imprimirEncabezado(String nombreCliente) {
        String clienteFinal = (nombreCliente == null || nombreCliente.trim().isEmpty()) ? "Mostrador" : nombreCliente;

        System.out.println(CYAN + BOLD + "\n==================================================");
        System.out.println("  ____  _              ____         __ _   ");
        System.out.println(" |  _ \\(_)__________ _/ ___|  ___  / _| |_ ");
        System.out.println(" | |_) | |_  /_  / _` \\___ \\ / _ \\| |_| __|");
        System.out.println(" |  __/| |/ / / / (_| |___) | (_) |  _| |_ ");
        System.out.println(" |_|   |_/__/___\\__,_|____/ \\___/|_|  \\__| ");
        System.out.println("         S I S T E M A  D E  V E N T A S    ");
        System.out.println("==================================================" + RESET);
        System.out.println(AMARILLO + " Cliente: " + RESET + clienteFinal);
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
// ! -----------------------------------Main----------------------------------------------------------------------------------------
    public static void  main(String[]args){
        //ADVERTENCIA: NO METER FUNCIONES DENTRO DEL MAIN//
        mostrarBienvenida();
        int opcionMenu, cantidadPizza, agregarBebida, tamañoBebida, cantidadBebida, agregarExtras, cantidadExtras;
        String nombre, tipoTamaño, sabor, saborBebida, tipoBebida, saborExtras;
        double tamañoProporcional, precioSabor, precioP, precioBebida, precioExtras, sub, subPizzas, subExtrasBebidas, montoDescuento, ivaMonto, total;
        
        nombre = "";
        agregarBebida = 0;
        cantidadBebida = 0;
        precioBebida = 0;
        saborBebida = "Ninguna";
        tipoBebida = "Ninguno";
        
        agregarExtras = 0;
        cantidadExtras = 0;
        precioExtras = 0;
        saborExtras = "Ninguno";

        do {
            opcionMenu = menuPrincipal();
            switch (opcionMenu){
                case 1: 
                    nombre = registrarCliente() ;
                    break;
                case 2 : 
                    mostrarTamanios();
                    System.out.println("Seleccione el número de tamaño:");
                    int opcionT = sc.nextInt();
                    tamañoProporcional = proporcionTamanio(opcionT);
                    tipoTamaño = nombreTamanio(opcionT);
                    cantidadPizza = pedirCantidadPizza();
                    
                    mostrarSabor();
                    System.out.println("Seleccione un sabor");
                    int opcionS = sc.nextInt();
                    precioSabor = saborPrecio(opcionS);
                    sabor = nombreSabor(opcionS);
                    
                    System.out.print("¿Desea agregar bebidas? (Escriba 1 para Sí, otro número para No): ");
                    while (!sc.hasNextInt()) {
                        sc.next();
                    }
                    agregarBebida = sc.nextInt();
                    sc.nextLine();

                    if (agregarBebida == 1) {
                        mostrarBebidas();
                        System.out.println("Seleccione un sabor de bebida");
                        int opcionB = sc.nextInt();
                        saborBebida = nombreBebida(opcionB);
                        mostrarTamanioBebida();
                        System.out.println("Seleccione un tamaño de bebida");
                        int opcionV = sc.nextInt();
                        precioBebida = valorBebida(opcionV);
                        tipoBebida = tipodeBebida(opcionV);
                        cantidadBebida = pedirCantidadBebida();
                    }
                    
                    System.out.print("¿Desea agregar extras? (Escriba 1 para Sí, otro número para No): ");
                    while (!sc.hasNextInt()) {
                        sc.next();
                    }
                    agregarExtras = sc.nextInt();
                    sc.nextLine();

                    if (agregarExtras == 1) {
                        mostrarExtras();
                        System.out.println("Seleccione el numero de Extra");
                        int opcionE = sc.nextInt();
                        saborExtras = nombreExtras(opcionE);
                        precioExtras = valorExtra(opcionE);
                        cantidadExtras = pedirCantidadExtras();
                    }
                    
                    // 1. Cálculos usando las funciones y constantes
                    precioP = calcularPrecioPizza(precioSabor, tamañoProporcional);
                    subPizzas = calcularSubtotalPizzas(cantidadPizza, precioP);
                    subExtrasBebidas = calcularSubtotalExtrasBebidas(cantidadBebida, precioBebida, cantidadExtras, precioExtras);
                    sub = calcularSubtotal(subPizzas, subExtrasBebidas);

                    montoDescuento = calcularDescuento(cantidadPizza, subPizzas);
                    ivaMonto = calcularIVA(sub, montoDescuento);
                    total = calcularTotal(sub, montoDescuento, ivaMonto);

                    // 2. Impresión del Ticket dividido en 3 partes
                    imprimirEncabezado(nombre);
                    imprimirDetalle(cantidadPizza, "Pizza " + sabor + " " + tipoTamaño, precioP);
                    
                    if (agregarBebida == 1) {
                        imprimirDetalle(cantidadBebida, "Bebida " + saborBebida + " (" + tipoBebida + ")", precioBebida);
                    }
                    if (agregarExtras == 1) {
                        imprimirDetalle(cantidadExtras, "Extra " + saborExtras, precioExtras);
                    }
                    
                    imprimirTotales(subPizzas, subExtrasBebidas, montoDescuento, ivaMonto, total);
                    break;
                
                case 3 : 
                    System.out.println("¡Gracias por usar el sistema de Pizza Soft!");
                    break;
                default : 
                    System.out.println("Opción no válida, intente de nuevo.");
                    break;
            }
        }while (opcionMenu != 3);



    //no borrar esto
        sc.close() ;
        }

   //Configurando rama de PcEmma
}