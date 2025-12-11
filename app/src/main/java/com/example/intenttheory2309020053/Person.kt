package com.example.intenttheory2309020053

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class Person(
    val name: String,
    val age: Int,
    val email: String
) : Parcelable