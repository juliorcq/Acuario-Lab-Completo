package acuario

// Clase abstracta
abstract class Pez(val nombre: String) {
    abstract val color: String
    override fun toString(): String = "$nombre ($color)"
}

// Interfaz
interface AccionPez {
    fun comer()
}

// Tiburón implementa Pez y AccionPez
class Tiburon(nombre: String) : Pez(nombre), AccionPez {
    override val color: String = "gris"
    override fun comer() {
        println("$nombre: cazar y comer peces")
    }
}

// Pez Payaso implementa Pez y AccionPez
class PezPayaso(nombre: String) : Pez(nombre), AccionPez {
    override val color: String = "dorado"
    override fun comer() {
        println("$nombre: comer algas")
    }
}

// Clase genérica Acuario
class Acuario<T : Pez> {
    private val peces = mutableListOf<T>()

    fun agregar(pez: T) {
        peces.add(pez)
        println("${pez.nombre} agregado al acuario.")
    }

    fun listar() {
        if (peces.isEmpty()) {
            println("No hay peces en el acuario.")
        } else {
            println("Peces en el acuario:")
            peces.forEach { println("- $it") }
        }
    }

    fun alimentarTodos() {
        if (peces.isEmpty()) {
            println("No hay peces que alimentar.")
        } else {
            println("Alimentando a todos los peces:")
            for (p in peces) {
                if (p is AccionPez) p.comer()
            }
        }
    }
}
