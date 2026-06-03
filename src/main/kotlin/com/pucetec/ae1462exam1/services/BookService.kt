package com.pucetec.ae1462exam1.services

import com.pucetec.ae1462exam1.dto.BookRequest
import com.pucetec.ae1462exam1.dto.BookResponse
import com.pucetec.ae1462exam1.entities.Book
import com.pucetec.ae1462exam1.repositories.BookRepository
import org.slf4j.LoggerFactory
import org.springframework.stereotype.Service

@Service
class BookService(
    private val bookRepository: BookRepository
) {
    private val logger = LoggerFactory.getLogger(BookService::class.java)

    fun createBook(request: BookRequest): BookResponse {
        logger.info("Creating book: ${request.title}")

        val normalizedTitle = capitalize(request.title.trim())
        val normalizedAuthor = capitalize(request.author.trim())

        val bookToSave = Book(
            title = normalizedTitle,
            author = normalizedAuthor,
            priceUsd = request.priceUsd
        )

        val savedBook = bookRepository.save(bookToSave)
        logger.info("Book saved with id: ${savedBook.id}")

        return toResponse(savedBook)
    }

    fun getAllBooks(): List<BookResponse> {
        logger.info("Getting all books")

        return bookRepository.findAll()
            .map { toResponse(it) }
            .sortedBy { it.title }
    }

    private fun capitalize(text: String): String =
        text.split(" ")
            .filter { it.isNotEmpty() }
            .joinToString(" ") { word ->
                word.replaceFirstChar { it.uppercase() }
            }

    private fun toResponse(book: Book): BookResponse =
        BookResponse(
            id = book.id,
            title = book.title,
            author = book.author,
            slug = book.title.lowercase().replace(" ", "-"),
            priceUsd = book.priceUsd,
            finalPrice = book.priceUsd * 1.12
        )
}
