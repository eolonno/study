package bstu.khartanovich.locationlogger.view

import android.Manifest
import android.app.ActivityManager
import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.Canvas
import android.os.Build
import android.os.Bundle
import android.provider.Settings
import android.widget.Button
import android.widget.Toast
import android.widget.Toast.LENGTH_LONG
import android.widget.Toast.LENGTH_SHORT
import androidx.core.app.ActivityCompat
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProviders
import androidx.vectordrawable.graphics.drawable.VectorDrawableCompat
import bstu.khartanovich.locationlogger.R
import bstu.khartanovich.locationlogger.model.UserStatus
import bstu.khartanovich.locationlogger.util.AppConstants
import bstu.khartanovich.locationlogger.viewmodel.MainViewModel
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.SupportMapFragment
import com.google.android.gms.maps.model.*
import kotlinx.android.synthetic.main.activity_main.*
import java.util.*
import kotlin.math.acos
import kotlin.math.cos
import kotlin.math.sin


class MainActivity : BaseActivity<MainViewModel>(), OnMapReadyCallback {

    companion object {
        private const val REQUEST_CHECK_SETTINGS = 300
    }

    private lateinit var map: GoogleMap
    private val firstLocation = object {
        var latitude :Double = 0.0
        var longitude : Double = 0.0
    }
    private val currentLocation = object {
        var latitude :Double = 0.0
        var longitude : Double = 0.0
    }
    private val previousLocation = object {
        var latitude :Double = 0.0
        var longitude : Double = 0.0
    }
    private val previousUserStatus = object {
        var latitude :Double = firstLocation.latitude
        var longitude :Double = firstLocation.longitude
        var timeStamp: Long = Calendar.getInstance().timeInMillis
    }
    private var isLastMarker: Boolean = false
    val random = Random()

    //region Overridden functions
    override val layoutId: Int
        get() = R.layout.activity_main

    override fun initViewModel(): MainViewModel {
        return ViewModelProviders.of(this).get(MainViewModel::class.java)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        title = getString(R.string.title_activity_main)

        (mapFragment as SupportMapFragment).getMapAsync(this)

        val btn_start = findViewById(R.id.startButton) as Button
        val btn_stop = findViewById(R.id.stopButton) as Button

        val serviceClass = LOCATION_SERVICE::class.java
        val intent = Intent(this, serviceClass)

        btn_start.setOnClickListener {
            isLastMarker = false
            viewModel.startLocationUpdates()
            if (!isServiceRunning(serviceClass)) {
                startService(intent)
            } else {
                Toast.makeText(applicationContext, "Service already running", LENGTH_SHORT).show()
            }
        }
        btn_stop.setOnClickListener{
            viewModel.stopLocationUpdates()
            if (isServiceRunning(serviceClass)) {
                stopService(intent)
            } else {
                Toast.makeText(applicationContext, "Service already stopped", LENGTH_SHORT).show()
            }
            isLastMarker = true
            addMarker(UserStatus(random.nextInt(100-20)+20, currentLocation.latitude, currentLocation.longitude, Calendar.getInstance().timeInMillis ))
        }
    }

    private fun isServiceRunning(serviceClass: Class<*>): Boolean {
        val activityManager = getSystemService(Context.ACTIVITY_SERVICE) as ActivityManager

        // Loop through the running services
        for (service in activityManager.getRunningServices(Integer.MAX_VALUE)) {
            if (serviceClass.name == service.service.className) {
                // If the service is running then return true
                return true
            }
        }
        return false
    }

    fun distance_on_geoid(lat1: Double, lon1: Double, lat2: Double, lon2: Double): Double {
        // Convert degrees to radians
        var lat1 = lat1
        var lon1 = lon1
        var lat2 = lat2
        var lon2 = lon2
        lat1 = lat1 * 3.14 / 180.0
        lon1 = lon1 * 3.14 / 180.0
        lat2 = lat2 * 3.14 / 180.0
        lon2 = lon2 * 3.14 / 180.0
        // radius of earth in metres
        val r = 6378100.0
        // P
        val rho1: Double = r * cos(lat1)
        val z1: Double = r * sin(lat1)
        val x1: Double = rho1 * cos(lon1)
        val y1: Double = rho1 * sin(lon1)
        // Q
        val rho2: Double = r * cos(lat2)
        val z2: Double = r * sin(lat2)
        val x2: Double = rho2 * cos(lon2)
        val y2: Double = rho2 * sin(lon2)
        // Dot product
        val dot = x1 * x2 + y1 * y2 + z1 * z2
        val cos_theta = dot / (r * r)
        val theta: Double = acos(cos_theta)
        // Distance in Metres
        return r * theta
    }

    private fun getDistance(lat1: Double, lon1: Double, lat2: Double, lon2: Double, timeStamp1: Long, timeStamp2: Long ): Double {

        val dist = distance_on_geoid(lat1, lon1, lat2, lon2)
        val time_s = (timeStamp2 - timeStamp1) / 1000.0
        val speed_mps: Double = dist / time_s
        return (speed_mps * 3600.0) / 1000.0
        // simplify haversine:
        //return 2 * R * 1000 * Math.asin(Math.sqrt(a));
    }

    override fun setupObservers() {
        super.setupObservers()

        viewModel.location.observe(this, Observer { location ->
            location?.let {
                viewModel.logStatus(UserStatus(0, it.latitude, it.longitude, Calendar.getInstance().timeInMillis))

                val toast = Toast.makeText(applicationContext, getDistance(previousUserStatus.latitude,
                    previousUserStatus.longitude, it.latitude, it.longitude, previousUserStatus.timeStamp, Calendar.getInstance().timeInMillis).toString(), LENGTH_LONG)
                toast.show()

                previousUserStatus.latitude = it.latitude
                previousUserStatus.longitude = it.longitude
                previousUserStatus.timeStamp = Calendar.getInstance().timeInMillis
            }
        })

        viewModel.userStatuses.observe(this, Observer { statuses ->
            statuses?.let {
                if (it.isNotEmpty()) {
                    addMarkers(it)
                    viewModel.incrementPage()
                } else { // end of paging saved data
                    viewModel.isOnColdStart = false
                    viewModel.userStatuses.removeObservers(this)
                }
            }

        })

        viewModel.newlyInsertedStatus.observe(this, Observer<UserStatus> { userStatus ->
            userStatus?.let {
                addMarker(it)
                map.animateCamera(
                    CameraUpdateFactory.newLatLngZoom(LatLng(it.latitude, it.longitude), 15f),
                    1500,
                    null
                )
            }
        })

        viewModel.locationSettingSatisfied.observe(this, Observer { satisfied ->
            satisfied?.let {
                if (!it) {
                    showLocationSetting()
                }
            }
        })

        viewModel.locationPermissionGranted.observe(this, Observer { permissionGranted ->
            permissionGranted?.let {
                if (it){
                    viewModel.getLastKnownLocation()
                } else {
                    requestPermission()
                }
            }
        })
    }

    override fun onResume() {
        super.onResume()
        viewModel.checkLocationSettings()
    }

    override fun onPause() {
        super.onPause()

        viewModel.stopLocationUpdates()
    }

    override fun onMapReady(googleMap: GoogleMap?) {
        googleMap ?: return

        map = googleMap
    }

    override fun onRequestPermissionsResult(requestCode: Int, permissions: Array<out String>, grantResults: IntArray) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)

        viewModel.handlePermissionResult(requestCode, grantResults)
    }
    //endregion

    //region Private functions
    private fun requestPermission() {
        ActivityCompat.requestPermissions(
            this,
            arrayOf(Manifest.permission.ACCESS_FINE_LOCATION),
            AppConstants.LOCATION_PERMISSIONS_REQUEST_CODE
        )
    }

    private fun showLocationSetting() {
        val i = Intent(Settings.ACTION_LOCATION_SOURCE_SETTINGS)
        this.startActivityForResult(i, REQUEST_CHECK_SETTINGS)
    }

    private fun addMarkers(statuses: List<UserStatus>) {
        statuses.forEach {
            addMarker(it)
        }
    }

    private fun addMarker(status: UserStatus) {
        map.addMarker(
            MarkerOptions()
                .title(status.id.toString())
                .snippet(viewModel.getDateCurrentTimeZone(status.timeStamp))
                .icon(getBitmapDescriptor( if (firstLocation.latitude != 0.0 && firstLocation.longitude != 0.0 && !isLastMarker) R.drawable.ic_dot
                                                else if (!isLastMarker) R.drawable.ic_start_dot
                                                else R.drawable.ic_stop_dot))
                .position(LatLng(status.latitude, status.longitude))
        )
        currentLocation.latitude = status.latitude
        currentLocation.longitude = status.longitude
        if (firstLocation.latitude == 0.0 && firstLocation.longitude == 0.0) {
            firstLocation.latitude = status.latitude
            firstLocation.longitude = status.longitude
            previousLocation.latitude = firstLocation.latitude
            previousLocation.longitude = firstLocation.longitude
        }
        else {
            val polyline1 = map.addPolyline(PolylineOptions()
                .add(
                    LatLng(previousLocation.latitude, previousLocation.longitude),
                    LatLng(status.latitude, status.longitude)))
            previousLocation.latitude = status.latitude
            previousLocation.longitude = status.longitude
        }
    }

    private fun getBitmapDescriptor(id: Int): BitmapDescriptor {
        val vectorDrawable = if (android.os.Build.VERSION.SDK_INT < Build.VERSION_CODES.LOLLIPOP) {
            VectorDrawableCompat.create(resources, id, theme)
        } else {
            resources.getDrawable(id, theme)
        }
        val bitmap = vectorDrawable?.intrinsicWidth?.let {
            Bitmap.createBitmap(
                it,
                vectorDrawable.intrinsicHeight, Bitmap.Config.ARGB_8888
            )
        }
        val canvas = Canvas(bitmap!!)
        vectorDrawable.setBounds(0, 0, canvas.width, canvas.height)
        vectorDrawable.draw(canvas)
        return BitmapDescriptorFactory.fromBitmap(bitmap)
    }
    //endregion
}
