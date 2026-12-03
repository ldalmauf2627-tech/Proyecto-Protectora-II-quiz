package Classes_Proyecto;

import java.util.Random;

/**
 * Repositorio central de preguntas cargadas en arrays estáticos al iniciar el programa.
 */
public class QuestionBank {

    private Question[] preguntas;
    private String[] categorias;
    private Random aleatorio;

    public QuestionBank() {
        this.categorias = new String[] {
                "Cuidados diarios y bienestar",
                "Adopción responsable y convivencia"
        };
        this.preguntas = new Question[40];
        this.aleatorio = new Random();
        cargarPreguntas();
    }

    /**
     * Carga las 40 preguntas (20 por categoría) en el array estático.
     */
    private void cargarPreguntas() {
        String cat1 = categorias[0];
        String cat2 = categorias[1];

        // --- CATEGORÍA 1: Cuidados diarios y bienestar (20 preguntas) ---
        preguntas[0] = new Question(
                "1. ¿Qué debe tener siempre disponible un animal de compañía durante todo el día?",
                cat1,
                new Answer[] {
                        new Answer('A', "Agua limpia y fresca en un recipiente accesible.", true),
                        new Answer('B', "Un plato lleno de dulces y galletas.", false),
                        new Answer('C', "Leche de vaca fría.", false)
                }
        );

        preguntas[1] = new Question(
                "2. ¿Cuál de estos alimentos es muy tóxico para perros y gatos?",
                cat1,
                new Answer[] {
                        new Answer('A', "Zanahoria cocida.", false),
                        new Answer('B', "Chocolate.", true),
                        new Answer('C', "Arroz blanco hervido.", false)
                }
        );

        preguntas[2] = new Question(
                "3. ¿Para qué sirve el microchip obligatorio en perros y gatos?",
                cat1,
                new Answer[] {
                        new Answer('A', "Para medir cuántas horas duermen al día.", false),
                        new Answer('B', "Para poder identificarlos y localizar a su familia si se pierden.", true),
                        new Answer('C', "Para que aprendan trucos más rápido.", false)
                }
        );

        preguntas[3] = new Question(
                "4. ¿Con qué frecuencia hay que llevar a una mascota sana al veterinario?",
                cat1,
                new Answer[] {
                        new Answer('A', "Solo cuando ya está muy enferma.", false),
                        new Answer('B', "Nunca, si vive dentro de casa.", false),
                        new Answer('C', "Al menos una vez al año para revisiones y vacunas.", true)
                }
        );

        preguntas[4] = new Question(
                "5. ¿Por qué es importante cepillar regularmente el pelaje de perros y gatos?",
                cat1,
                new Answer[] {
                        new Answer('A', "Elimina pelo muerto, evita nudos y ayuda a detectar parásitos.", true),
                        new Answer('B', "Hace que cambien de color.", false),
                        new Answer('C', "Sustituye por completo los paseos diarios.", false)
                }
        );

        preguntas[5] = new Question(
                "6. ¿Qué necesita un gato dentro de casa para mantener sus uñas sanas sin dañar los muebles?",
                cat1,
                new Answer[] {
                        new Answer('A', "Un rascador adecuado donde afilarlas y estirarse.", true),
                        new Answer('B', "Zapatos pequeños en las patas.", false),
                        new Answer('C', "No necesita nada, los gatos no tienen uñas.", false)
                }
        );

        preguntas[6] = new Question(
                "7. ¿Cuántas veces al día necesita salir a pasear un perro adulto como mínimo?",
                cat1,
                new Answer[] {
                        new Answer('A', "Una vez a la semana.", false),
                        new Answer('B', "Entre 2 y 3 veces al día para hacer sus necesidades y ejercitarse.", true),
                        new Answer('C', "Solo los días que hace sol.", false)
                }
        );

        preguntas[7] = new Question(
                "8. ¿Qué debes hacer si tu perro hace caca en la calle o en el parque?",
                cat1,
                new Answer[] {
                        new Answer('A', "Dejarla ahí porque sirve de abono.", false),
                        new Answer('B', "Taparla con hojas secas.", false),
                        new Answer('C', "Recogerla siempre con una bolsa y tirarla a la papelera.", true)
                }
        );

        preguntas[8] = new Question(
                "9. ¿Cuál es la mejor forma de proteger a un animal contra pulgas y garrapatas?",
                cat1,
                new Answer[] {
                        new Answer('A', "Usar antiparasitarios recomendados por el veterinario.", true),
                        new Answer('B', "Bañarlo con jabón de lavar platos.", false),
                        new Answer('C', "No dejarlo salir nunca al exterior.", false)
                }
        );

        preguntas[9] = new Question(
                "10. ¿Qué ocurre si damos huesos cocidos de pollo a un perro?",
                cat1,
                new Answer[] {
                        new Answer('A', "Le limpian los dientes sin ningún riesgo.", false),
                        new Answer('B', "Pueden astillarse y provocar graves heridas internas o asfixia.", true),
                        new Answer('C', "Le dan mucha energía para correr.", false)
                }
        );

        preguntas[10] = new Question(
                "11. ¿Cómo debe limpiarse el arenero de un gato?",
                cat1,
                new Answer[] {
                        new Answer('A', "Una vez al mes.", false),
                        new Answer('B', "Retirando los desechos a diario y cambiando la arena periódicamente.", true),
                        new Answer('C', "Solo cuando el gato deja de usarlo.", false)
                }
        );

        preguntas[11] = new Question(
                "12. ¿Qué peligro existe al dejar a un perro dentro de un coche cerrado en verano?",
                cat1,
                new Answer[] {
                        new Answer('A', "Ninguno si se deja una rendija de un centímetro.", false),
                        new Answer('B', "Puede sufrir un golpe de calor mortal en pocos minutos.", true),
                        new Answer('C', "Simplemente se quedará dormido.", false)
                }
        );

        preguntas[12] = new Question(
                "13. ¿Por qué es necesario vacunar a los cachorros y gatitos?",
                cat1,
                new Answer[] {
                        new Answer('A', "Para prevenir enfermedades contagiosas muy graves.", true),
                        new Answer('B', "Para que crezcan más grandes.", false),
                        new Answer('C', "Para que no maúllen ni ladren por la noche.", false)
                }
        );

        preguntas[13] = new Question(
                "14. ¿Qué tipo de alimentación es más adecuada para una mascota?",
                cat1,
                new Answer[] {
                        new Answer('A', "Las sobras de nuestra comida con sal y salsas.", false),
                        new Answer('B', "Alimento equilibrado formulado según su especie, edad y tamaño.", true),
                        new Answer('C', "Únicamente pan mojado en agua.", false)
                }
        );

        preguntas[14] = new Question(
                "15. ¿Qué significa que un perro mueva la cola rígida y gruña enseñando los dientes?",
                cat1,
                new Answer[] {
                        new Answer('A', "Que quiere que un desconocido lo abrace fuerte.", false),
                        new Answer('B', "Que está muy contento y quiere jugar.", false),
                        new Answer('C', "Que está incómodo o asustado y pide espacio.", true)
                }
        );

        preguntas[15] = new Question(
                "16. ¿Dónde debe ubicarse la cama de nuestra mascota en casa?",
                cat1,
                new Answer[] {
                        new Answer('A', "En un lugar tranquilo, seco y protegido de corrientes de aire.", true),
                        new Answer('B', "En el balcón a la intemperie todo el año.", false),
                        new Answer('C', "Justo al lado del altavoz de la televisión.", false)
                }
        );

        preguntas[16] = new Question(
                "17. ¿Qué debemos hacer antes de dar un medicamento humano a una mascota?",
                cat1,
                new Answer[] {
                        new Answer('A', "Darle la mitad de una pastilla para niños.", false),
                        new Answer('B', "Consultar siempre al veterinario, ya que muchos son tóxicos para ellos.", true),
                        new Answer('C', "Mezclarlo con su comida sin preguntar.", false)
                }
        );

        preguntas[17] = new Question(
                "18. ¿Por qué los paseos también son importantes para la mente del perro?",
                cat1,
                new Answer[] {
                        new Answer('A', "Porque olfatear y explorar reduce el estrés y el aburrimiento.", true),
                        new Answer('B', "No tienen ningún efecto mental.", false),
                        new Answer('C', "Porque aprenden a leer señales de tráfico.", false)
                }
        );

        preguntas[18] = new Question(
                "19. ¿Cuál de estas frutas es peligrosa para los perros incluso en pequeñas cantidades?",
                cat1,
                new Answer[] {
                        new Answer('A', "Manzana sin semillas.", false),
                        new Answer('B', "Uvas y pasas.", true),
                        new Answer('C', "Plátano maduro.", false)
                }
        );

        preguntas[19] = new Question(
                "20. ¿Qué precaución hay que tener en balcones y ventanas si convives con un gato?",
                cat1,
                new Answer[] {
                        new Answer('A', "Ninguna, los gatos siempre caen de pie sin hacerse daño.", false),
                        new Answer('B', "Colocar redes o mosquiteras seguras para evitar caídas.", true),
                        new Answer('C', "Dejar las ventanas abiertas de par en par.", false)
                }
        );

        // --- CATEGORÍA 2: Adopción responsable y convivencia (20 preguntas) ---
        preguntas[20] = new Question(
                "21. ¿Por qué es mejor adoptar un animal en una protectora que comprarlo?",
                cat2,
                new Answer[] {
                        new Answer('A', "Das una segunda oportunidad a un animal sin hogar y frenas el abandono.", true),
                        new Answer('B', "Porque los animales adoptados no necesitan comida.", false),
                        new Answer('C', "Porque en las protectoras solo hay animales de peluche.", false)
                }
        );

        preguntas[21] = new Question(
                "22. ¿Cuánto tiempo puede vivir un perro o un gato bien cuidado?",
                cat2,
                new Answer[] {
                        new Answer('A', "Entre 1 y 2 años.", false),
                        new Answer('B', "Entre 12 y 18 años o más, por lo que es un compromiso a largo plazo.", true),
                        new Answer('C', "Solo durante las vacaciones de verano.", false)
                }
        );

        preguntas[22] = new Question(
                "23. ¿Es buena idea regalar una mascota por sorpresa en Navidad o un cumpleaños?",
                cat2,
                new Answer[] {
                        new Answer('A', "Sí, siempre hace ilusión aunque no se haya planeado.", false),
                        new Answer('B', "No, incorporar un animal debe ser una decisión meditada por toda la familia.", true),
                        new Answer('C', "Sí, si se envuelve en una caja con lazo.", false)
                }
        );

        preguntas[23] = new Question(
                "24. ¿Qué ayuda a evitar la esterilización en perros y gatos?",
                cat2,
                new Answer[] {
                        new Answer('A', "Camadas no deseadas, abandonos y ciertas enfermedades.", true),
                        new Answer('B', "Que tengan que beber agua.", false),
                        new Answer('C', "Que necesiten cariño.", false)
                }
        );

        preguntas[24] = new Question(
                "25. ¿Cuál es la mejor manera de educar a un perro?",
                cat2,
                new Answer[] {
                        new Answer('A', "Gritándole cuando hace algo mal.", false),
                        new Answer('B', "Mediante el refuerzo positivo, premiando las buenas conductas con paciencia.", true),
                        new Answer('C', "Dejándolo solo todo el día sin hablarle.", false)
                }
        );

        preguntas[25] = new Question(
                "26. ¿Qué debes hacer si te encuentras un perro perdido en la calle?",
                cat2,
                new Answer[] {
                        new Answer('A', "Ignorarlo y seguir caminando.", false),
                        new Answer('B', "Avisar a un adulto para contactar con la policía local o un veterinario y leer su chip.", true),
                        new Answer('C', "Asustarlo para que corra hacia la carretera.", false)
                }
        );

        preguntas[26] = new Question(
                "27. ¿Qué ocurre los primeros días cuando un animal adoptado llega a su nuevo hogar?",
                cat2,
                new Answer[] {
                        new Answer('A', "Necesita tiempo, calma y paciencia para adaptarse a su nueva familia.", true),
                        new Answer('B', "Conoce todas las normas de la casa desde el primer segundo.", false),
                        new Answer('C', "No necesita un espacio propio.", false)
                }
        );

        preguntas[27] = new Question(
                "28. ¿Por qué muchos animales mestizos adoptados son excelentes compañeros?",
                cat2,
                new Answer[] {
                        new Answer('A', "Son únicos, cariñosos y suelen gozar de muy buena salud.", true),
                        new Answer('B', "Porque no necesitan salir a la calle.", false),
                        new Answer('C', "Porque saben hablar.", false)
                }
        );

        preguntas[28] = new Question(
                "29. ¿Qué significa la tenencia responsable de animales?",
                cat2,
                new Answer[] {
                        new Answer('A', "Garantizar su bienestar físico, emocional, sanitario y legal durante toda su vida.", true),
                        new Answer('B', "Tener una mascota solo mientras es cachorra y pequeña.", false),
                        new Answer('C', "Comprar muchos juguetes pero no dedicarle tiempo.", false)
                }
        );

        preguntas[29] = new Question(
                "30. ¿Qué debes hacer antes de acercarte a acariciar a un perro desconocido?",
                cat2,
                new Answer[] {
                        new Answer('A', "Correr hacia él y abrazarlo por el cuello.", false),
                        new Answer('B', "Pedir permiso a su responsable y dejar que el perro huela tu mano despacio.", true),
                        new Answer('C', "Tirarle de las orejas para saludarlo.", false)
                }
        );

        preguntas[30] = new Question(
                "31. ¿Cuál es una de las principales causas de abandono de mascotas en verano?",
                cat2,
                new Answer[] {
                        new Answer('A', "La falta de planificación para las vacaciones.", true),
                        new Answer('B', "Que los animales prefieren vivir en la calle.", false),
                        new Answer('C', "Que los veterinarios cierran todo el año.", false)
                }
        );

        preguntas[31] = new Question(
                "32. ¿Qué papel juegan los refugios y protectoras de animales?",
                cat2,
                new Answer[] {
                        new Answer('A', "Rescatan, cuidan y buscan familias responsables para animales abandonados.", true),
                        new Answer('B', "Venden animales exóticos de contrabando.", false),
                        new Answer('C', "Son tiendas de ropa para mascotas.", false)
                }
        );

        preguntas[32] = new Question(
                "33. ¿Cómo se puede ayudar a una protectora si en casa no podéis adoptar?",
                cat2,
                new Answer[] {
                        new Answer('A', "Donando mantas, pienso, difundiendo adopciones o siendo casa de acogida.", true),
                        new Answer('B', "No existe ninguna forma de colaborar.", false),
                        new Answer('C', "Dejando animales en su puerta por la noche.", false)
                }
        );

        preguntas[33] = new Question(
                "34. ¿Qué gastos debemos tener en cuenta antes de adoptar una mascota?",
                cat2,
                new Answer[] {
                        new Answer('A', "Alimentación, veterinario, vacunas, antiparasitarios y accesorios.", true),
                        new Answer('B', "Ninguno, mantener un animal es completamente gratis.", false),
                        new Answer('C', "Solo el precio del collar inicial.", false)
                }
        );

        preguntas[34] = new Question(
                "35. ¿Por qué es importante socializar a un cachorro con otros perros y personas?",
                cat2,
                new Answer[] {
                        new Answer('A', "Para que crezca seguro, equilibrado y sin miedos innecesarios.", true),
                        new Answer('B', "Para que aprenda a pelear.", false),
                        new Answer('C', "No es necesario que vea a nadie más.", false)
                }
        );

        preguntas[35] = new Question(
                "36. ¿Qué debes hacer cuando tu mascota está durmiendo o comiendo?",
                cat2,
                new Answer[] {
                        new Answer('A', "Respetar su descanso y su comida sin molestarla.", true),
                        new Answer('B', "Quitarle el plato para ver cómo reacciona.", false),
                        new Answer('C', "Despertarla de golpe para jugar.", false)
                }
        );

        preguntas[36] = new Question(
                "37. ¿Qué es una 'casa de acogida'?",
                cat2,
                new Answer[] {
                        new Answer('A', "Una familia que cuida temporalmente a un animal rescatado hasta que es adoptado.", true),
                        new Answer('B', "Un hotel de lujo para humanos.", false),
                        new Answer('C', "Una tienda donde se venden cachorros.", false)
                }
        );

        preguntas[37] = new Question(
                "38. ¿Por qué los animales adultos o senior de las protectoras también son una gran opción?",
                cat2,
                new Answer[] {
                        new Answer('A', "Son más tranquilos, ya tienen su carácter definido y agradecen muchísimo el hogar.", true),
                        new Answer('B', "Porque no sienten emociones.", false),
                        new Answer('C', "Porque nunca necesitan compañía.", false)
                }
        );

        preguntas[38] = new Question(
                "39. ¿Qué indica que un gato ronronea suavemente mientras lo acaricias?",
                cat2,
                new Answer[] {
                        new Answer('A', "Que está relajado y a gusto contigo.", true),
                        new Answer('B', "Que está a punto de morderte.", false),
                        new Answer('C', "Que tiene mucho frío.", false)
                }
        );

        preguntas[39] = new Question(
                "40. ¿Cuál es la regla de oro antes de llevar un animal a casa?",
                cat2,
                new Answer[] {
                        new Answer('A', "Informarse sobre sus necesidades y comprometerse a cuidarlo toda su vida.", true),
                        new Answer('B', "Elegirlo solo porque está de moda en redes sociales.", false),
                        new Answer('C', "Pensar que se cuidará solo.", false)
                }
        );
    }

    public String[] getCategorias() {
        return categorias;
    }

    /**
     * Devuelve un array estático con todas las preguntas pertenecientes a una categoría.
     */
    public Question[] getPreguntasPorCategoria(String categoria) {
        int total = contarPreguntasPorCategoria(categoria);
        Question[] resultado = new Question[total];
        int indice = 0;

        for (Question p : preguntas) {
            if (p != null && p.getCategoria().equalsIgnoreCase(categoria)) {
                resultado[indice] = p;
                indice++;
            }
        }
        return resultado;
    }

    /**
     * Selecciona al azar 'cantidad' preguntas únicas de la categoría indicada.
     */
    public Question[] obtenerPreguntasAleatorias(String categoria, int cantidad) {
        Question[] disponibles = getPreguntasPorCategoria(categoria);

        // Mezcla aleatoria (algoritmo Fisher-Yates) sobre el array de disponibles
        for (int i = disponibles.length - 1; i > 0; i--) {
            int j = aleatorio.nextInt(i + 1);
            Question temp = disponibles[i];
            disponibles[i] = disponibles[j];
            disponibles[j] = temp;
        }

        int limite = Math.min(cantidad, disponibles.length);
        Question[] seleccionadas = new Question[limite];
        for (int i = 0; i < limite; i++) {
            seleccionadas[i] = disponibles[i];
        }
        return seleccionadas;
    }

    /**
     * Cuenta cuántas preguntas existen para una categoría determinada.
     */
    public int contarPreguntasPorCategoria(String categoria) {
        int contador = 0;
        for (Question p : preguntas) {
            if (p != null && p.getCategoria().equalsIgnoreCase(categoria)) {
                contador++;
            }
        }
        return contador;
    }
}