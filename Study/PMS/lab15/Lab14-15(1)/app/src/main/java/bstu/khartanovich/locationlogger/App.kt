package bstu.khartanovich.locationlogger

import android.app.Application
import androidx.appcompat.app.AppCompatDelegate
import com.google.android.gms.location.LocationServices
import bstu.khartanovich.locationlogger.model.LocationLoggerDataBase
import bstu.khartanovich.locationlogger.repo.LocationRepository
import bstu.khartanovich.locationlogger.repo.UserStatusRepository
import org.koin.android.ext.android.startKoin
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module.module

@Suppress("unused")
class App : Application() {

    private val appModule = module {
        factory { UserStatusRepository(LocationLoggerDataBase.getDatabase(androidContext()).userStatusDao()) }
        factory { LocationRepository(LocationServices.getFusedLocationProviderClient(androidContext())) }
    }

    override fun onCreate() {
        super.onCreate()

        startKoin(this, listOf(appModule))
        AppCompatDelegate.setCompatVectorFromResourcesEnabled(true)
    }
}