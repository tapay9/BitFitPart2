package com.example.bitfitpart1

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.net.Uri
import android.os.Bundle
import android.os.Environment
import android.provider.MediaStore
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.content.FileProvider
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import java.io.File
import java.text.ParseException
import java.text.SimpleDateFormat
import java.util.*

class AddSleepCycleActivity : AppCompatActivity() {

    private var photoFile: File? = null
    private lateinit var photoPreview: ImageView
    private var photoUri: Uri? = null

    private val takePicture = registerForActivityResult(ActivityResultContracts.TakePicture()) { success ->
        if (success) {
            photoUri?.let {
                photoPreview.setImageURI(it)
            }
        }
    }

    private val requestPermission = registerForActivityResult(ActivityResultContracts.RequestPermission()) { isGranted ->
        if (isGranted) {
            dispatchTakePictureIntent()
        } else {
            Toast.makeText(this, "Camera permission is required to take photos", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_sleep_cycle)

        photoPreview = findViewById(R.id.photoPreview)
        val addPhotoButton = findViewById<Button>(R.id.addPhotoButton)
        val saveButton = findViewById<Button>(R.id.saveButton)
        val dateInput = findViewById<EditText>(R.id.dateInput)
        val hoursSleptInput = findViewById<EditText>(R.id.hoursSleptInput)
        val notesInput = findViewById<EditText>(R.id.notesInput)

        addPhotoButton.setOnClickListener {
            when {
                ContextCompat.checkSelfPermission(
                    this,
                    Manifest.permission.CAMERA
                ) == PackageManager.PERMISSION_GRANTED -> {
                    dispatchTakePictureIntent()
                }
                else -> {
                    requestPermission.launch(Manifest.permission.CAMERA)
                }
            }
        }

        saveButton.setOnClickListener {
            val dateStr = dateInput.text.toString()
            val hoursStr = hoursSleptInput.text.toString()
            val notes = notesInput.text.toString()

            if (dateStr.isBlank() || hoursStr.isBlank()) {
                Toast.makeText(this, "Date and hours cannot be empty.", Toast.LENGTH_LONG).show()
                return@setOnClickListener
            }

            try {
                val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
                val date = sdf.parse(dateStr)
                val hours = hoursStr.toDouble()

                val sleepCycle = SleepCycle(
                    date = date,
                    hoursSlept = hours,
                    notes = notes,
                    imagePath = photoFile?.absolutePath
                )

                lifecycleScope.launch(Dispatchers.IO) {
                    (application as SleepApplication).db.sleepCycleDao().insert(sleepCycle)
                }
                finish()
            } catch (e: ParseException) {
                Toast.makeText(this, "Invalid date format. Please use YYYY-MM-DD.", Toast.LENGTH_LONG).show()
            } catch (e: NumberFormatException) {
                Toast.makeText(this, "Invalid number for hours slept.", Toast.LENGTH_LONG).show()
            }
        }
    }

    private fun dispatchTakePictureIntent() {
        val photoFile: File? = try {
            createImageFile()
        } catch (ex: Exception) {
            null
        }

        photoFile?.also {
            val photoURI: Uri = FileProvider.getUriForFile(
                this,
                "com.example.bitfitpart1.fileprovider",
                it
            )
            this.photoFile = it
            this.photoUri = photoURI
            takePicture.launch(photoURI)
        }
    }

    private fun createImageFile(): File {
        val timeStamp: String = SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(Date())
        val storageDir: File? = getExternalFilesDir(Environment.DIRECTORY_PICTURES)
        return File.createTempFile(
            "JPEG_${timeStamp}_",
            ".jpg",
            storageDir
        )
    }
}