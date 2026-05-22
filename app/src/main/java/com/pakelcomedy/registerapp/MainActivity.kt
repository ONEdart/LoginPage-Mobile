package com.pakelcomedy.registerapp // Pastikan ini sesuai dengan nama paket Anda

import android.app.DatePickerDialog
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import java.util.*

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main) // Pastikan activity_main.xml ada dan tidak ada kesalahan

        // Inisialisasi tampilan
        val etFullName = findViewById<EditText>(R.id.etFullName)
        val etUsername = findViewById<EditText>(R.id.etUsername)
        val etEmail = findViewById<EditText>(R.id.etEmail)
        val etDob = findViewById<EditText>(R.id.etDob)
        val spinnerGender = findViewById<Spinner>(R.id.spinnerGender)
        val etPhoneNumber = findViewById<EditText>(R.id.etPhoneNumber)
        val etAddress = findViewById<EditText>(R.id.etAddress)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val btnRegister = findViewById<MaterialButton>(R.id.btnRegister)

        // Set up spinner dengan opsi gender
        val genderAdapter = ArrayAdapter.createFromResource(
            this,
            R.array.gender_array,
            android.R.layout.simple_spinner_item
        )
        genderAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerGender.adapter = genderAdapter

        // Set up DatePickerDialog untuk EditText etDob
        etDob.setOnClickListener {
            // Dapatkan tanggal saat ini
            val calendar = Calendar.getInstance()
            val year = calendar.get(Calendar.YEAR)
            val month = calendar.get(Calendar.MONTH)
            val day = calendar.get(Calendar.DAY_OF_MONTH)

            // Buat DatePickerDialog
            val datePickerDialog = DatePickerDialog(
                this,
                { _, selectedYear, selectedMonth, selectedDay ->
                    // Format tanggal yang dipilih
                    val date = "$selectedDay/${selectedMonth + 1}/$selectedYear"
                    etDob.setText(date)
                },
                year, month, day
            )
            datePickerDialog.show()
        }

        // Tambahkan listener untuk tombol Register
        btnRegister.setOnClickListener {
            // Mengumpulkan input pengguna
            val fullName = etFullName.text.toString()
            val username = etUsername.text.toString()
            val email = etEmail.text.toString()
            val dob = etDob.text.toString()
            val gender = spinnerGender.selectedItem.toString()
            val phoneNumber = etPhoneNumber.text.toString()
            val address = etAddress.text.toString()
            val password = etPassword.text.toString()

            // Menampilkan data yang dikumpulkan
            Toast.makeText(
                this,
                "Full Name: $fullName\nUsername: $username\nEmail: $email\nDOB: $dob\nGender: $gender\nPhone: $phoneNumber\nAddress: $address",
                Toast.LENGTH_LONG
            ).show()
        }
    }
}
