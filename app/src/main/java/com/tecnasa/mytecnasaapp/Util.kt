package com.tecnasa.mytecnasaapp

import android.util.Patterns

fun String.isValidEmail() = this.isNotEmpty() && Patterns.EMAIL_ADDRESS.matcher(this).matches()
