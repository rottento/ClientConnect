package com.example.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class EditCustomerActivity extends AppCompatActivity {

    EditText editName, editPhone, editEmail, editAddress;
    Button updateCustomer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_customer);

        editName = findViewById(R.id.editName);
        editPhone = findViewById(R.id.editPhone);
        editEmail = findViewById(R.id.editEmail);
        editAddress = findViewById(R.id.editAddress);

        updateCustomer = findViewById(R.id.updateCustomer);

        updateCustomer.setOnClickListener(v -> {

            String name = editName.getText().toString();

            if (name.isEmpty()) {
                Toast.makeText(this, "Enter customer name", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Customer updated successfully", Toast.LENGTH_SHORT).show();
            }

        });
    }
}