package com.example.apptintuc

import android.os.Parcelable
import androidx.versionedparcelable.VersionedParcelize
import kotlinx.android.parcel.Parcelize

@Parcelize
data class Student(val ma:String, val ten:String, val tuoi:Int,val mk: String) : Parcelable {
    override fun toString(): String {
        return "Ma: $ma, Ten: $ten, Tuoi: $tuoi, MK: $mk"
    }
}