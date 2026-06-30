package com.example.tugas13_ui_design

import android.os.Bundle
import android.util.Patterns
import androidx.appcompat.app.AppCompatActivity
import com.example.tugas13_ui_design.databinding.ActivityMainBinding
import com.google.android.material.snackbar.Snackbar

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnSave.setOnClickListener { trySaveProfile() }
        binding.fabSave.setOnClickListener { trySaveProfile() }

        binding.bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    showSection(binding.containerHome)
                    true
                }
                R.id.nav_favorites -> {
                    showSection(binding.containerFavorites)
                    true
                }
                R.id.nav_profile -> {
                    showSection(binding.containerProfile)
                    true
                }
                else -> false
            }
        }
    }

    private fun showSection(view: android.view.View) {
        binding.containerHome.visibility = android.view.View.GONE
        binding.containerFavorites.visibility = android.view.View.GONE
        binding.containerProfile.visibility = android.view.View.GONE
        
        view.visibility = android.view.View.VISIBLE

        // Sembunyikan FAB jika bukan di halaman Profile
        if (view == binding.containerProfile) {
            binding.fabSave.show()
        } else {
            binding.fabSave.hide()
        }
    }

    /**
     * Validasi sederhana untuk TextInputLayout: nama wajib diisi,
     * email harus mengikuti format yang valid. Pesan error ditampilkan
     * langsung di bawah masing-masing TextInputLayout (error helper text).
     */
    private fun trySaveProfile() {
        val name = binding.editFullName.text?.toString()?.trim().orEmpty()
        val email = binding.editEmail.text?.toString()?.trim().orEmpty()

        var isValid = true

        if (name.isEmpty()) {
            binding.layoutFullName.error = getString(R.string.error_full_name_required)
            isValid = false
        } else {
            binding.layoutFullName.error = null
        }

        if (email.isEmpty() || !Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            binding.layoutEmail.error = getString(R.string.error_email_invalid)
            isValid = false
        } else {
            binding.layoutEmail.error = null
        }

        if (!isValid) {
            Snackbar.make(
                binding.coordinatorRoot,
                getString(R.string.snackbar_validation_error),
                Snackbar.LENGTH_SHORT
            ).show()
            return
        }

        binding.textCardSummary.text = getString(R.string.card_summary_filled, name, email)

        Snackbar.make(
            binding.coordinatorRoot,
            getString(R.string.snackbar_saved),
            Snackbar.LENGTH_SHORT
        ).show()
    }
}
