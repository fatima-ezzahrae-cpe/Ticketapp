package com.example.app

import android.graphics.Bitmap
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import com.example.test2.R
import com.example.test2.databinding.InfosBinding
import com.google.zxing.BarcodeFormat
import com.journeyapps.barcodescanner.BarcodeEncoder

class TicketActivity : AppCompatActivity() {

    private lateinit var binding: InfosBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        try {
            binding = InfosBinding.inflate(layoutInflater)
            setContentView(binding.root)
        } catch (e: Exception) {
            e.printStackTrace()
        }

        // === Récupérer les infos passées depuis l'Adapter ===
        val airline = intent.getStringExtra("airline") ?: "IndiGo"
        val fromTo = intent.getStringExtra("fromTo") ?: "DEL → BLR"
        val duration = intent.getStringExtra("duration") ?: "04h 30m"

        // === Remplir les TextViews ===
        binding.apply {
            tvAirline.text = airline

            fromTo.split(" → ").let {
                tvDEL.text = it.getOrNull(0) ?: "DEL"
                tvBLR.text = it.getOrNull(1) ?: "BLR"
            }

            tvDuration.text = duration
            tvSeatValue.text = "12A"

            tvDate.text = "20 December 2022"
            tvFromAirport.text = "Delhi International Airport"
            tvToAirport.text = "Bengaluru Airport India"
            tvPassengerName.text = "Khadija"
            tvFlightType.text = "Economy"
            tvFlightCode.text = "IG-2105"
            tvBoardingTime.text = "06:15 AM"
            tvGate.text = "A5"
            tvTerminal.text = "T2"

            btnBack.setOnClickListener { finish() }

            // ✅ Bouton Download → Affiche boîte de dialogue
            btnDownload.setOnClickListener {
                val dialogView = layoutInflater.inflate(R.layout.dialog_success, null)

                val alertDialog = androidx.appcompat.app.AlertDialog.Builder(this@TicketActivity)
                    .setView(dialogView)
                    .create()

                val okButton = dialogView.findViewById<Button>(R.id.btnOk)
                okButton.setOnClickListener {
                    alertDialog.dismiss()
                }

                alertDialog.show()
            }
        }

        // === Génération du QR code ===
        try {
            val ticketInfo = """
                Nom: Khadija
                Vol: Indigo 6E-101
                Siège: 12A
                Heure: 10:45
                Date: 20 Dec 2022
            """.trimIndent()

            val barcodeEncoder = BarcodeEncoder()
            val bitmap: Bitmap =
                barcodeEncoder.encodeBitmap(ticketInfo, BarcodeFormat.QR_CODE, 400, 400)
            binding.qrCodeImage.setImageBitmap(bitmap)
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}
