package hr.algebra.dnd5e

import android.app.Application
import hr.algebra.dnd5e.repository.RepositoryFactory

class Dnd5eApplication : Application() {
    lateinit var repositoryFactory: RepositoryFactory
        private set

    override fun onCreate() {
        super.onCreate()
        repositoryFactory = RepositoryFactory(this)
    }
}