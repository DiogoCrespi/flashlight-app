package com.flashlightapp

import android.app.Activity
import android.content.Context
import android.content.SharedPreferences
import android.hardware.camera2.CameraAccessException
import android.hardware.camera2.CameraManager
import android.os.Bundle
import android.util.Log

class MainActivity : Activity() {
    
    private lateinit var cameraManager: CameraManager
    private lateinit var cameraId: String
    private lateinit var sharedPrefs: SharedPreferences
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Não define layout - aplicativo sem interface
        // setContentView(R.layout.activity_main)
        
        cameraManager = getSystemService(Context.CAMERA_SERVICE) as CameraManager
        sharedPrefs = getSharedPreferences("flashlight_state", Context.MODE_PRIVATE)
        
        try {
            // Encontra a câmera traseira (que tem flash)
            cameraId = cameraManager.cameraIdList[0]
            
            // Alterna o estado da lanterna
            toggleFlashlight()
            
        } catch (e: CameraAccessException) {
            Log.e("FlashlightApp", "Erro ao acessar a câmera: ${e.message}")
        } catch (e: Exception) {
            Log.e("FlashlightApp", "Erro geral: ${e.message}")
        } finally {
            // Fecha o aplicativo imediatamente após a ação
            finish()
        }
    }
    
    private fun toggleFlashlight() {
        try {
            // Verifica se o flash está disponível
            val flashAvailable = cameraManager.getCameraCharacteristics(cameraId)
                .get(android.hardware.camera2.CameraCharacteristics.FLASH_INFO_AVAILABLE) == true
            
            if (flashAvailable) {
                // Lê o estado anterior da lanterna
                val wasFlashOn = sharedPrefs.getBoolean("flash_on", false)
                
                // Alterna o estado
                val newState = !wasFlashOn
                
                // Aplica o novo estado
                cameraManager.setTorchMode(cameraId, newState)
                
                // Salva o novo estado
                sharedPrefs.edit().putBoolean("flash_on", newState).apply()
                
                Log.d("FlashlightApp", if (newState) "Lanterna LIGADA" else "Lanterna DESLIGADA")
                
            } else {
                Log.e("FlashlightApp", "Flash não disponível neste dispositivo")
            }
            
        } catch (e: CameraAccessException) {
            Log.e("FlashlightApp", "Erro ao controlar a lanterna: ${e.message}")
        } catch (e: Exception) {
            Log.e("FlashlightApp", "Erro geral na lanterna: ${e.message}")
        }
    }
}
