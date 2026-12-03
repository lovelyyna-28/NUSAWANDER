package id.nusawander.app.data.repository

import id.nusawander.app.data.local.DestinationCatalog
import id.nusawander.app.domain.model.Destination
import id.nusawander.app.domain.model.DestinationCategory
import id.nusawander.app.domain.repository.DestinationRepository
import java.util.Collections
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Implementasi sementara memakai data statis yang bisa diubah saat runtime.
 * Untuk produksi, ganti dengan Room/Remote API tetapi antarmuka tetap sama.
 */
@Singleton
class InMemoryDestinationRepository @Inject constructor() : DestinationRepository {

    private val items = Collections.synchronizedList(DestinationCatalog.items.toMutableList())

    override suspend fun getFeatured(): List<Destination> = snapshot().take(5)

    override suspend fun getAll(): List<Destination> = snapshot()

    override suspend fun getById(id: String): Destination? =
        snapshot().firstOrNull { it.id == id }

    override suspend fun search(query: String, category: DestinationCategory): List<Destination> {
        val keyword = query.trim()
        return snapshot().filter { destination ->
            val matchCategory = category == DestinationCategory.SEMUA || destination.category == category
            val matchQuery = keyword.isBlank() ||
                destination.name.contains(keyword, ignoreCase = true) ||
                destination.location.contains(keyword, ignoreCase = true) ||
                destination.tagLabel.contains(keyword, ignoreCase = true)
            matchCategory && matchQuery
        }
    }

    override suspend fun upsert(destination: Destination) {
        synchronized(items) {
            items.removeAll { it.id == destination.id }
            items.add(0, destination)
        }
    }

    override suspend fun delete(id: String) {
        synchronized(items) { items.removeAll { it.id == id } }
    }

    private fun snapshot(): List<Destination> = synchronized(items) { items.toList() }
}
