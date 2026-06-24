package com.cinema.app

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

/**
 * Application class annotated with @HiltAndroidApp to trigger Hilt's code generation.
 * Must be declared in AndroidManifest.xml.
 */
@HiltAndroidApp
class CinemaApplication : Application()
