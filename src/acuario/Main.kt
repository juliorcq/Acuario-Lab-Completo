package acuario

fun crearPeces() {
    val tib = Tiburon("Tiburón-Alpha")
    val pay = PezPayaso("Nemo")

    val acuario = Acuario<Pez>()
    acuario.agregar(tib)
    acuario.agregar(pay)

    println("\n--- Colores ---")
    println("El tiburón es de color: ${tib.color}")
    println("El pez payaso es de color: ${pay.color}")

    println("\n--- Comer ---")
    tib.comer()
    pay.comer()

    println("\n--- Listar peces en el acuario ---")
    acuario.listar()

    println("\n--- Alimentar a todos los peces ---")
    acuario.alimentarTodos()
}

fun main() {
    println("=== ACUARIO - Demo Básica ===")
    crearPeces()
}
