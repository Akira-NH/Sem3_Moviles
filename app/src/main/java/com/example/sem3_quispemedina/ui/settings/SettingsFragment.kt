package com.example.sem3_quispemedina.ui.settings

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.example.sem3_quispemedina.databinding.FragmentSettingsBinding
import android.os.Build
import android.app.NotificationChannel
import android.app.NotificationManager
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
class SettingsFragment : Fragment() {

    private var _binding: FragmentSettingsBinding? = null

    // This property is only valid between onCreateView and
    // onDestroyView.
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val settingsViewModel =
            ViewModelProvider(this).get(SettingsViewModel::class.java)

        _binding = FragmentSettingsBinding.inflate(inflater, container, false)
        val root: View = binding.root

        val textView: TextView = binding.textSettings
        settingsViewModel.text.observe(viewLifecycleOwner) {
            textView.text = it
        }
        binding.btnNotificacionToast.setOnClickListener {
            Toast.makeText(requireContext(), "Notificación en pantalla!", Toast.LENGTH_SHORT).show()
        }

        binding.btnNotificacionSystem.setOnClickListener {

            val channelId = "canal_notificacion"

            // 🔹 Permiso para Android 13+
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                if (requireContext().checkSelfPermission(android.Manifest.permission.POST_NOTIFICATIONS)
                    != android.content.pm.PackageManager.PERMISSION_GRANTED
                ) {
                    requestPermissions(arrayOf(android.Manifest.permission.POST_NOTIFICATIONS), 1001)
                    return@setOnClickListener
                }
            }

            // 🔹 Crear canal (Android 8+)
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                val channel = NotificationChannel(
                    channelId,
                    "Notificación Simple",
                    NotificationManager.IMPORTANCE_DEFAULT
                )

                val manager = requireContext().getSystemService(NotificationManager::class.java)
                manager.createNotificationChannel(channel)
            }

            // 🔹 Construir notificación
            val builder = NotificationCompat.Builder(requireContext(), channelId)
                .setSmallIcon(android.R.drawable.ic_dialog_info)
                .setContentTitle("Notificación")
                .setContentText("Este es un mensaje desde SettingsFragment")
                .setPriority(NotificationCompat.PRIORITY_DEFAULT)

            // 🔹 Mostrar notificación
            with(NotificationManagerCompat.from(requireContext())) {
                notify(1, builder.build())
            }
        }
        return root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}