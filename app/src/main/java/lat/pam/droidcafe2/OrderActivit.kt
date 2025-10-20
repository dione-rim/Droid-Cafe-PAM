package lat.pam.droidcafe2

import android.os.Bundle
import android.view.View
import android.widget.RadioButton
import android.widget.Toast
import android.widget.ArrayAdapter
import android.widget.Spinner
import androidx.appcompat.app.AppCompatActivity
import android.widget.EditText

class OrderActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_order)

        // ======== SPINNER CITY ========
        val citySpinner: Spinner = findViewById(R.id.city_spinner)

        // Adapter untuk Spinner dari resources/strings.xml
        ArrayAdapter.createFromResource(
            this,
            R.array.city_array, // array kota di strings.xml
            android.R.layout.simple_spinner_item
        ).also { adapter ->
            adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
            citySpinner.adapter = adapter
        }

        // ======== NOTE FIELD (opsional) ========
        val noteEditText: EditText = findViewById(R.id.note_text)
        // kamu bisa ambil nilainya nanti pakai noteEditText.text.toString()
    }

    fun onRadioButtonClicked(view: View) {
        // Is the button now checked?
        val checked = (view as RadioButton).isChecked
        when (view.id) {
            R.id.sameday ->
                if (checked) displayToast(getString(R.string.same_day_messenger_service))
            R.id.nextday ->
                if (checked) displayToast(getString(R.string.next_day_ground_delivery))
            R.id.pickup ->
                if (checked) displayToast(getString(R.string.pick_up))
        }
    }

    private fun displayToast(message: String) {
        Toast.makeText(applicationContext, message, Toast.LENGTH_SHORT).show()
    }
}
