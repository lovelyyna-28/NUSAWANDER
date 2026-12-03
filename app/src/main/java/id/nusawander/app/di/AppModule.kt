package id.nusawander.app.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import id.nusawander.app.data.repository.InMemoryDestinationRepository
import id.nusawander.app.data.repository.InMemoryTripRepository
import id.nusawander.app.domain.repository.DestinationRepository
import id.nusawander.app.domain.repository.TripRepository
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class AppModule {

    @Binds
    @Singleton
    abstract fun bindDestinationRepository(impl: InMemoryDestinationRepository): DestinationRepository

    @Binds
    @Singleton
    abstract fun bindTripRepository(impl: InMemoryTripRepository): TripRepository
}
