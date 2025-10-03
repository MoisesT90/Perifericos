package com.example.perifericos

import android.content.Context
import android.hardware.camera2.CameraManager
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import com.example.perifericos.databinding.ActivityLinternaBinding

class LinternaActivity : AppCompatActivity() {
    private lateinit var binding: ActivityLinternaBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_linterna)
        binding = ActivityLinternaBinding.inflate(layoutInflater)
        setContentView(binding.root)
        val cameraManager = getSystemService(Context.CAMERA_SERVICE) as CameraManager
        val cameraId = cameraManager.cameraIdList[0]
        var isFlashOn = false
        binding.btnFlash.setOnClickListener {
            isFlashOn = !isFlashOn
            cameraManager.setTorchMode(cameraId, isFlashOn)
        }
    }
}