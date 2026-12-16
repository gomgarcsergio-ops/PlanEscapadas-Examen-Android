package com.example.planescapadas

import android.content.Context
import android.content.Intent

object Navegacion {
    fun abrirDetalle(context: Context, plan: Plan) {
        val i = Intent(context, DetalleActivity::class.java)
        i.putExtra("TITULO", plan.titulo)

        // TODO EXAMEN B2: envía también la ciudad.
        //Envía la ciudad del plan al abrir la pantalla de detalle.
        i.putExtra("CIUDAD", plan.ciudad)
        context.startActivity(i)
    }
}
