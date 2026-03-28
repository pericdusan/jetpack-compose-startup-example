package com.example.androidstartup.util

import android.Manifest

object Constants {
    const val DATASTORE_NAME = "project_preferences"
    const val ExpandAnimation = 300
    const val CollapseAnimation = 300
    const val FadeInAnimation = 300
    const val FadeOutAnimation = 300
    const val PaginationSize = 20

    const val REQUEST_EXTERNAL_STORAGE = 1
    val PERMISSIONS_STORAGE =
        arrayOf<String>(
            Manifest.permission.INTERNET,
            Manifest.permission.READ_EXTERNAL_STORAGE,
            Manifest.permission.CAMERA,
            Manifest.permission.VIBRATE,
            Manifest.permission.NFC,
        )
}
