package net.taptappun.taku.kobayashi.extendfilemanager

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.os.Environment
import android.provider.Settings
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.content.ContextCompat
import net.taptappun.taku.kobayashi.extendfilemanager.databinding.ActivityMainBinding
import net.taptappun.taku.kobayashi.extendfilemanager.databinding.FilelistBinding

class FileListActivity : AppCompatActivity() {

    private lateinit var binding: FilelistBinding

    private val requestPermissionLauncher = registerForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { granted ->
        if(granted[Manifest.permission.READ_EXTERNAL_STORAGE] == true) {
        }
    }

     override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = FilelistBinding.inflate(layoutInflater)
        binding.moveNearbyConnectionButton.setOnClickListener { v ->
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }
        setContentView(binding.root)
    }

    override fun onResume() {
        super.onResume()
        if(Build.VERSION_CODES.R <= Build.VERSION.SDK_INT && !Environment.isExternalStorageManager()){
            val intent = Intent(Settings.ACTION_MANAGE_ALL_FILES_ACCESS_PERMISSION)
            startActivity(intent)
        }
        if (Build.VERSION_CODES.TIRAMISU <= Build.VERSION.SDK_INT) {
            if(ContextCompat.checkSelfPermission(baseContext, Manifest.permission.READ_EXTERNAL_STORAGE) == PackageManager.PERMISSION_GRANTED) {
                requestPermissionLauncher.launch(arrayOf(Manifest.permission.READ_EXTERNAL_STORAGE))
            }
        }
    }
}