package id.nusawander.app.core.util

import java.text.NumberFormat
import java.util.Locale

private val idrFormat: NumberFormat by lazy {
    NumberFormat.getNumberInstance(Locale("id", "ID"))
}

/** Format angka ke Rupiah: 50000 -> "Rp50.000". */
fun formatRupiah(amount: Int): String = "Rp${idrFormat.format(amount)}"

/** Format angka ke Rupiah tanpa simbol: 50000 -> "50.000". */
fun formatNumber(amount: Int): String = idrFormat.format(amount)
