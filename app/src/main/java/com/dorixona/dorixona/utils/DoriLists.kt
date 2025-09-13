package com.dorixona.dorixona.utils

import androidx.lifecycle.MutableLiveData
import com.dorixona.dorixona.R
import com.dorixona.dorixona.data.Dori

object DoriLists {
    var doriList = mutableListOf(
        Dori("Paracetamol", "Tamiflu", "Isitmani tushiradi, bosh og'rig'ini kamaytiradi", "500mg", "Bosh aylanishi, uyqusizlik", "Isitma tushuruvchi", "5000",R.drawable.parasetamol,0),
        Dori("Ibuprofen", "Janssen", "Shamollash, gripp, mushak og'rig'ini davolaydi", "200mg", "Hazm tizimi buzilishi, peshob miqdorining kamayishi", "Og'riqni kamaytiruvchi", "3500", R.drawable.ibuprofen, 0),
        Dori("Aspirin", "Bayer", "Qon tomirlarini kengaytirish, bosimni kamaytirish", "500mg", "Yurak-qon tomir kasalliklari bilan bog'liq muammolar", "Yurakni himoya qilish", "6000", R.drawable.aspirin,0),
        Dori("Amoxicillin", "GlaxoSmithKline", "Bakteriyalarni yo'q qiladi, respirator kasalliklar uchun", "250mg", "Bosh aylanishi, oshqozon og'rig'i", "Antibiotik", "7500",R.drawable.amoxicillin, 0),
        Dori("Loratadine", "Claritine", "Allergiya va burun qisilishini davolash", "10mg", "Uyqusizlik, bosh og'rig'i", "Allergik dorilar", "4500", R.drawable.loratadinee, 0),
        Dori("Cetirizine", "Zyrtec", "Allergiyaga qarshi va gripp kasalliklari uchun", "10mg", "Uyqusizlik, bosh aylanishi", "Antihistamin", "7000", R.drawable.cetirizine, 0),
        Dori("Ranitidine", "Zantac", "Oshqozon kislotalarini kamaytirish", "150mg", "Oshqozon og'rig'i, darcha ishlov berish", "Antacid", "4000", R.drawable.ranitidine, 0),
        Dori("Omeprazole", "Prilosec", "Oshqozon kislotasi bilan bog'liq kasalliklarni davolash", "20mg", "Bosh og'rig'i, uyqusizlik", "Proton pompasini inhibisiya qiluvchi", "12000", R.drawable.omeprazole, 0),
        Dori("Metformin", "Glucophage", "Shakarni pasaytirish, diabetni davolash", "500mg", "Ochlik, qorinda og'riq", "Diabetga qarshi", "3500", R.drawable.metformin,0),
        Dori("Prednisone", "Corteid", "Yallig'lanishni kamaytirish", "20mg", "Ushbu doridan foydalanishda suvsizlanish paydo bo'lishi mumkin", "Kortikosteroid", "15000", R.drawable.prednisone, 0),
        Dori("Levothyroxine", "Synthroid", "Gipotiroidizmni davolash", "100mcg", "Yurak urishining tezligi, bosh aylanishi", "Tiroid dorisi", "9000", R.drawable.levothyroxine, 0),
        Dori("Metoprolol", "Lopressor", "Yurak urishini sekinlashtirish", "50mg", "Yurakning sekin urishi, uyqu muammolari", "Yurak dorisi", "8000", R.drawable.metoprolol, 0),
        Dori("Pantoprazole", "Protonix", "Oshqozon kislotalarini kamaytirish", "40mg", "Bosh og'rig'i, qorinda og'riq", "Proton pompasini inhibisiya qiluvchi", "11000", R.drawable.pantoprazole, 0),
        Dori("Furosemide", "Lasix", "Suyakdagi ortiqcha suyuqlikni olib tashlash", "40mg", "Quyoshga sezgirlik, bosh aylanishi", "Diuretik", "8000", R.drawable.furosemide, 0),
        Dori("Ciprofloxacin", "Cipro", "Infektsiyalarga qarshi davolash", "500mg", "Boshsislik, hayajon", "Antibiotik", "10000", R.drawable.ciprofloxacin, 0),
        Dori("Simvastatin", "Zocor", "Qon lipidlarini kamaytirish", "20mg", "Bosh og'rig'i, mushak og'rig'i", "Xolesterin kamaytiruvchi", "9500", R.drawable.simvastatin, 0),
        Dori("Lisinopril", "Prinivil", "Yuqumli bosimni kamaytirish", "10mg", "Bosh aylanishi, to‘sqinliklar", "ACE inhibitor", "5500", R.drawable.lisinopril, 0),
        Dori("Sildenafil", "Viagra", "Yurakning kuchini oshirish va jinsiy faoliyatni kuchaytirish", "50mg", "Qon bosimini kamaytirish", "Erektsiya uchun", "9500", R.drawable.sildenafil, 0),
        Dori("Tamsulosin", "Flomax", "Qon tomirlarini kengaytirish", "0.4mg", "Bosh aylanishi, bosh og'rig'i", "Adenoma dorisi", "6000", R.drawable.tamsulosin, 0),
        Dori("Hydrochlorothiazide", "Hydrodiuril", "Yurak-qon tomirlarni qo'llab-quvvatlash", "12.5mg", "Qorinda og'riq, yuklangich orqalig'i", "Diuretik", "4500", R.drawable.hydrochlorothiazide, 0),
        Dori("Clopidogrel", "Plavix", "Qonning yoyilishini oldini olish", "75mg", "Bosh og'rig'i, yumshatilgan yurak", "Antikoagulyant", "11000", R.drawable.clopidogrel, 0),
        Dori("Rivaroxaban", "Xarelto", "Qon ivishiga qarshi kurashish", "20mg", "Bosh aylanishi, qanlarning asta-sekin bo‘lishi", "Antikoagulyant", "13000", R.drawable.rivaroxaban, 0),
        Dori("Losartan", "Cozaar", "Yuqumli bosimni kamaytirish", "50mg", "Bosh og'rig'i, to‘sqinliklar", "Angiotensinning II antagonisti", "6000", R.drawable.losartan, 0),
        Dori("Azithromycin", "Zithromax", "Bakteriyalarni yo'q qiladi", "250mg", "G‘arg‘ish, bosh og‘rig‘i", "Antibiotik", "9500", R.drawable.azithromycin, 0),
        Dori("Fexofenadine", "Allegra", "Allergiyaga qarshi dorilar", "180mg", "Yorug'lik sezgirligi, boshi aylanishi", "Antihistamin", "7500", R.drawable.fexofenadine, 0),
        Dori("Rosuvastatin", "Crestor", "Xolesteringa qarshi kurashish", "10mg", "Mushak og'rig'i, bosh og'rig'i", "Xolesterin kamaytiruvchi", "8500", R.drawable.rosuvastatin, 0),
        Dori("Valaciclovir", "Valtrex", "Qon viruslarini davolash", "500mg", "Ushbu dorini yuqori dozada olish bosh og'rig'i va ko'krakni ochish bilan bog'liq bo'lishi mumkin", "Antiviral", "10000", R.drawable.valaciclovir, 0),
        Dori("Acetaminophen", "Tylenol", "Bosh og'rig'ini davolash, isitma tushurish", "500mg", "Uyqusizlik, teskari ta'sirlar", "Isitma tushuruvchi", "4500", R.drawable.acetaminophen, 0),
        Dori("Loperamide", "Imodium", "Ich ketishini davolash", "2mg", "Oshqozon og'rig'i, bosh aylanishi", "Antidiarrhea", "4000", R.drawable.loperamide, 0),
        Dori("Doxycycline", "Vibramycin", "Bakteriyalarga qarshi kurashish", "100mg", "Yuzdagi toshmalar, kuchli bosh og'rig'lari", "Antibiotik", "6500", R.drawable.doxycycline, 0),
        Dori("Codeine", "Tylenol 3", "Og'riqlarni engillashtirish", "15mg", "Hazm tizimi buzilishi, uyqu", "Og'riqni kamaytiruvchi", "8500", R.drawable.codeine, 0),
        Dori("Clindamycin", "Cleocin", "Bakteriyalarga qarshi davolash", "300mg", "Qichish, bosh aylanishi", "Antibiotik", "9500", R.drawable.clindamycin, 0),
        Dori("Tetracycline", "Sumycin", "Bakterial infektsiyalarga qarshi", "500mg", "Oshqozon og'rig'i, bosh aylanishi", "Antibiotik", "9200", R.drawable.tetracycline, 0),
        Dori("Fluconazole", "Diflucan", "Gribga qarshi dori", "150mg", "Qorinda og'riq, bosh aylanishi", "Antifungal", "11000", R.drawable.fluconazole, 0),
        Dori("Mirtazapine", "Remeron", "Depressiyani davolash", "15mg", "Uyqusizlik, ozish", "Antidepressant", "7600", R.drawable.mirtazapine, 0),
        Dori("Lorazepam", "Ativan", "Anksiyete va qo'rquv holatlarini davolash", "1mg", "Uyqusizlik, bosh aylanishi", "Benzodiazepin", "12000", R.drawable.lorazepam, 0),
        Dori("Venlafaxine", "Effexor", "Depressiya, tashvish va ansiyete holatlari", "75mg", "Nafas olishda qiyinchilik, yo'tal", "Antidepressant", "8000", R.drawable.venlafaxine, 0),
        Dori("Escitalopram", "Lexapro", "Depressiya va ansiyete uchun", "10mg", "Bosh aylanishi, o'zini yomon his qilish", "Antidepressant", "7500", R.drawable.escitalopram, 0)
    )

}