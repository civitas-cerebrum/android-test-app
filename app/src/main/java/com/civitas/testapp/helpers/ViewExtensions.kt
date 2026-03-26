package com.civitas.testapp.helpers

import android.view.View

fun View.testId(id: String): View {
    contentDescription = id
    return this
}
