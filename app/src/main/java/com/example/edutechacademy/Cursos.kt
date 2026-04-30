package com.example.edutechacademy

data class Curso(
    val id: Int,
    val titulo: String,
    val instructor: String,
    val nivel: String,
    val categoria: String,
    val descripcion: String,
    val duracion: String

)

val listaCursos = listOf(
    Curso(1, "Kotlin desde cero", "Carlos López", "Básico", "Programación", "Aprende Kotlin desde los fundamentos.", "10 horas"),
    Curso(2, "Diseño UI con Figma", "Ana Torres", "Intermedio", "Diseño", "Crea interfaces modernas con Figma.", "8 horas"),
    Curso(3, "Marketing Digital", "Luis Pérez", "Básico", "Negocios", "Estrategias de marketing online.", "6 horas"),
    Curso(4, "Jetpack Compose", "María García", "Avanzado", "Programación", "Domina Compose para apps Android.", "12 horas"),
    Curso(5, "Branding Personal", "Pedro Ruiz", "Intermedio", "Negocios", "Construye tu marca personal.", "5 horas"),
    Curso(6, "Ilustración Digital", "Sofía Díaz", "Básico", "Diseño", "Aprende a ilustrar desde cero.", "7 horas")
)

val cursosInscritos = mutableListOf<Curso>()