package project.android.bmicalculator.di

import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import project.android.bmicalculator.data.repository.BMIRepository
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideBmiRepository(): BMIRepository {
        return BMIRepository()
    }
}