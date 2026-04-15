package com.example.miperfil.viewmodel

import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.example.miperfil.R
import com.example.miperfil.model.ProfileModel

class ProfileViewModel : ViewModel() {

    private val _showExtra = mutableStateOf(false)
    val showExtra: State<Boolean> = _showExtra

    val profile = ProfileModel(
        nombre = "Juan Medina",
        programa = "Ingeniería de Sistemas",
        semestre = 6,
        descripcion = "Apasionado por crear experiencias digitales excepcionales que combinan diseño elegante y tecnología innovadora.",
        edad = 21,
        ciudad = "Cajicá",
        correo = "juan.medina@ucundinamarca.edu.co",
        foto = R.drawable.ic_no_image,
        hobbies = listOf(
            "Gaming competitivo",
            "Producción musical",
            "Lectura técnica",
            "Fotografía urbana"
        ),
        pasatiempos = listOf(
            "Ver series y análisis de tramas",
            "Programar proyectos personales",
            "Jugar videojuegos indie",
            "Explorar nuevas tecnologías"
        ),
        deportes = listOf(
            "Fútbol",
            "Running",
            "Ciclismo"
        ),
        intereses = listOf(
            "Inteligencia Artificial",
            "Desarrollo de Apps móviles",
            "Diseño UX/UI",
            "Arquitectura de software",
            "Startups tecnológicas"
        )
    )

    fun toggleExtra() {
        _showExtra.value = !_showExtra.value
    }
}