package com.example.vehicletrackingprototype

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.database.FirebaseDatabase

class StudentFormActivity : AppCompatActivity() {

    private lateinit var edtName: EditText
    private lateinit var edtFather: EditText
    private lateinit var edtAddress: EditText
    private lateinit var edtGender: EditText
    private lateinit var edtContact: EditText
    private lateinit var edtNIC: EditText
    private lateinit var btnSubmit: Button
    private lateinit var btnReset: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_student_form)


        edtName = findViewById(R.id.edtName)
        edtFather = findViewById(R.id.edtFather)
        edtAddress = findViewById(R.id.edtAddress)
        edtGender = findViewById(R.id.edtGender)
        edtContact = findViewById(R.id.edtContact)
        edtNIC = findViewById(R.id.edtNIC)
        btnSubmit = findViewById(R.id.btnSubmit)
        btnReset = findViewById(R.id.btnReset)


        val dbRef = FirebaseDatabase.getInstance(
            "https://vehicletrackingprototype-d8b88-default-rtdb.asia-southeast1.firebasedatabase.app/"
        ).getReference("students")

        // Submit Button
        btnSubmit.setOnClickListener {
            val id = dbRef.push().key ?: return@setOnClickListener

            val student = mapOf(
                "id" to id,
                "name" to edtName.text.toString().trim(),
                "father" to edtFather.text.toString().trim(),
                "address" to edtAddress.text.toString().trim(),
                "gender" to edtGender.text.toString().trim(),
                "contact" to edtContact.text.toString().trim(),
                "nic" to edtNIC.text.toString().trim()
            )

            dbRef.child(id).setValue(student)
                .addOnSuccessListener {
                    Toast.makeText(this, "Record Submitted", Toast.LENGTH_SHORT).show()
                }
                .addOnFailureListener {
                    Toast.makeText(this, "Failed: ${it.message}", Toast.LENGTH_LONG).show()
                }
        }

        // Reset Button
        btnReset.setOnClickListener {
            clearForm()
        }
    }

    // Clear form fields
    private fun clearForm() {
        edtName.setText("")
        edtFather.setText("")
        edtAddress.setText("")
        edtGender.setText("")
        edtContact.setText("")
        edtNIC.setText("")
    }
}

