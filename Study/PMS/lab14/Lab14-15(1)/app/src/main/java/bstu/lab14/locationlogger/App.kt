package bstu.lab14.locationlogger

import android.app.Application
import androidx.appcompat.app.AppCompatDelegate
import com.google.android.gms.location.LocationServices
import bstu.lab14.locationlogger.model.LocationLoggerDataBase
import bstu.lab14.locationlogger.repo.LocationRepository
import bstu.lab14.locationlogger.repo.UserStatusRepository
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