package com.activitytracker.core.utils

import android.content.Context
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import android.net.wifi.WifiManager
import android.os.Build

object ConnectivityHelper {

    fun getConnectivitySnapshot(context: Context): Map<String, String> {
        val connectivityManager = context.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
        val activeNetwork = connectivityManager.activeNetwork
        val capabilities = connectivityManager.getNetworkCapabilities(activeNetwork)
        
        val snapshot = mutableMapOf<String, String>()

        if (capabilities != null) {
            when {
                capabilities.hasTransport(NetworkCapabilities.TRANSPORT_WIFI) -> {
                    snapshot["type"] = "WIFI"
                    val wifiManager = context.applicationContext.getSystemService(Context.WIFI_SERVICE) as WifiManager
                    val info = wifiManager.connectionInfo
                    snapshot["ssid"] = info.ssid ?: "Unknown"
                }
                capabilities.hasTransport(NetworkCapabilities.TRANSPORT_CELLULAR) -> {
                    snapshot["type"] = "CELLULAR"
                }
                capabilities.hasTransport(NetworkCapabilities.TRANSPORT_BLUETOOTH) -> {
                    snapshot["type"] = "BLUETOOTH"
                }
                else -> {
                    snapshot["type"] = "OTHER"
                }
            }
        } else {
            snapshot["type"] = "NONE"
        }

        return snapshot
    }
}
