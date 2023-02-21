package bstu.khartanovich.locationlogger.service

import android.app.Service
import android.content.Intent
import android.os.Handler
import android.os.IBinder
import android.widget.Toast
import android.widget.Toast.LENGTH_SHORT
import kotlin.math.acos
import kotlin.math.cos
import kotlin.math.sin

class LocationService : Service() {

    private lateinit var mHandler: Handler
    private lateinit var mRunnable: Runnable

    override fun onBind(intent: Intent): IBinder? {
        throw UnsupportedOperationException("Not yet implemented")
    }

    override fun onStartCommand(intent: Intent, flags: Int, startId: Int): Int {
        // Send a notification that service is started
        val toast = Toast.makeText(applicationContext, "Service started.", LENGTH_SHORT)

        // Do a periodic task
        mHandler = Handler()
        mRunnable = Runnable {  }
        mHandler.postDelayed(mRunnable, 5000)

        return START_STICKY
    }

    override fun onDestroy() {
        super.onDestroy()
        val toast = Toast.makeText(applicationContext, "Service destroyed.", LENGTH_SHORT).show()
        mHandler.removeCallbacks(mRunnable)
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

    private fun showSpeed(lat1: Double, lon1: Double, lat2: Double, lon2: Double, timeStamp1: Long, timeStamp2: Long ): Double {

        val dist = distance_on_geoid(lat1, lon1, lat2, lon2)
        val time_s = (timeStamp2 - timeStamp1) / 1000.0
        val speed_mps: Double = dist / time_s
        return (speed_mps * 3600.0) / 1000.0
        // simplify haversine:
        //return 2 * R * 1000 * Math.asin(Math.sqrt(a));
    }
}