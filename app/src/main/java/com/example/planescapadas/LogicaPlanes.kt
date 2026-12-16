package com.example.planescapadas

object LogicaPlanes {
    fun esValido(titulo: String, ciudad: String): Boolean {
        // TODO EXAMEN A1
        //He echo titulo.trim para quitar los espacios de los extremos tanto al principio com al final
        //Después el length >= 3 para comprobar que haya al menos 3 caracteres y el isNotBlank()
        //para comprobar que la ciudad no está vacía ni formada únicamente por espacios
        return titulo.trim().length >= 3 && ciudad.isNotBlank()
    }

    fun filtrar(planes: List<Plan>, consulta: String): List<Plan> {
        // TODO EXAMEN A2
        val texto = consulta.trim()

        if (texto.isEmpty()){
            return planes
        }

        //Para filtrar he creado un return de los planes con junto con filter y dentro una serie de parametros
        //para que devuelva los elementos que cumplen una de las condiciones, por ejemplo contains(texto, ignoreCase = true)
        //busca el texto ignorando las mayusculas y las minusculas
        return planes.filter {
            it.titulo.contains(texto, true) || it.ciudad.contains(texto, ignoreCase = true)
        }
    }
}
