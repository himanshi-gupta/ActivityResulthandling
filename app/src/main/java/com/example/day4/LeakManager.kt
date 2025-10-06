package com.example.day4

import android.app.Activity
import android.widget.TextView
import java.lang.ref.WeakReference

object LeakManager {
    var leakedActivity: Activity? = null
}
