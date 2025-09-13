package com.dorixona.dorixona.data

import android.os.Parcel
import android.os.Parcelable

data class Dori (
    var nomi: String = "",
    var ishlabChiqaruvchi: String = "",
    var qollanilishi: String = "",
    var dozalash: String = "",
    var yomon_tasirlari: String = "",
    var doriTuri: String = "",
    var narxi: String = "",
    var image: Int = 0,
    var savatdagiSoni: Int = 0
): Parcelable {
    constructor(parcel: Parcel) : this(
        parcel.readString().toString(),
        parcel.readString().toString(),
        parcel.readString().toString(),
        parcel.readString().toString(),
        parcel.readString().toString(),
        parcel.readString().toString(),
        parcel.readString().toString(),
        parcel.readInt(),
        parcel.readInt()
    ) {
    }

    override fun writeToParcel(parcel: Parcel, flags: Int) {
        parcel.writeString(nomi)
        parcel.writeString(ishlabChiqaruvchi)
        parcel.writeString(qollanilishi)
        parcel.writeString(dozalash)
        parcel.writeString(yomon_tasirlari)
        parcel.writeString(doriTuri)
        parcel.writeString(narxi)
        parcel.writeInt(image)
        parcel.writeInt(savatdagiSoni)
    }

    override fun describeContents(): Int {
        return 0
    }

    companion object CREATOR : Parcelable.Creator<Dori> {
        override fun createFromParcel(parcel: Parcel): Dori {
            return Dori(parcel)
        }

        override fun newArray(size: Int): Array<Dori?> {
            return arrayOfNulls(size)
        }
    }
}