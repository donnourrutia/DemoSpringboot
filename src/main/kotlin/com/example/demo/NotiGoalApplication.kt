package com.example.demo

import jakarta.persistence.*
import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.web.bind.annotation.*
import java.time.LocalDateTime

@SpringBootApplication
class NotiGoalApplication

fun main(args: Array<String>) {
    runApplication<NotiGoalApplication>(*args)
}

// 1. La Tabla de Datos (Feedback)
@Entity
data class Feedback(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long? = null,
    val userName: String,
    val message: String,
    val timestamp: LocalDateTime = LocalDateTime.now()
)

// 2. El Repositorio (Para guardar en la base de datos)
interface FeedbackRepository : JpaRepository<Feedback, Long>

// 3. El Controlador (Para recibir peticiones de la App)
@RestController
@RequestMapping("/api/feedbacks")
class FeedbackController(private val repository: FeedbackRepository) {

    // GET: La app llama aquí para ver la lista
    @GetMapping
    fun getAllFeedbacks(): List<Feedback> {
        return repository.findAll().sortedByDescending { it.timestamp }
    }

    // POST: La app llama aquí para enviar un comentario.
    @PostMapping
    fun createFeedback(@RequestBody feedback: Feedback): Feedback {
        return repository.save(feedback)
    }
}