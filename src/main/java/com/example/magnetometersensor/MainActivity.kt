package com.example.magnetometersensor

import android.annotation.SuppressLint
import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.media.Image
import android.media.tv.TvContract
import android.os.Bundle
import android.view.animation.Animation
import android.view.animation.RotateAnimation
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.motion.utils.ViewSpline
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import kotlin.math.roundToInt

class MainActivity : AppCompatActivity() , SensorEventListener {

    var sensor: Sensor?= null
    var sensorManager: SensorManager?= null
    lateinit var compassImage: ImageView
    lateinit var rotationTv: TextView
    var currentDegree= 0f

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        sensorManager= getSystemService(Context.SENSOR_SERVICE) as SensorManager
        sensor= sensorManager!!.getDefaultSensor(Sensor.TYPE_ORIENTATION)

        compassImage= findViewById(R.id.imageView2)
        rotationTv= findViewById(R.id.textView)
    }

    override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {

    }

    @SuppressLint("SetTextI18n")
    override fun onSensorChanged(event: SensorEvent?) {
        //important
        val degree= event?.values?.get(0)!!.roundToInt()
        rotationTv.text= degree.toString() + "degrees"
        val rotationAnimation= RotateAnimation(currentDegree, (-degree).toFloat(),
            Animation.RELATIVE_TO_SELF, 0.5f, Animation.RELATIVE_TO_SELF, 0.5f)

        rotationAnimation.duration= 250
        rotationAnimation.fillAfter= true

        compassImage.startAnimation(rotationAnimation)
        currentDegree= (-degree).toFloat()

    }

    //Register a listener for the sensor.
    override fun onResume() {
        super.onResume()
        sensorManager?.registerListener(this, sensor, SensorManager.SENSOR_DELAY_NORMAL)
    }

    //Unregister the sensor when the activity pauses.
    override fun onPause() {
        super.onPause()
        sensorManager?.unregisterListener(this)
    }
}