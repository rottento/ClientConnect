
package com.example.myapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class AddCustomerActivity extends AppCompatActivity {

    EditText customerName, customerPhone, customerEmail, customerAddress;
    Button saveCustomer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_customer);

        customerName = findViewById(R.id.customerName);
        customerPhone = findViewById(R.id.customerPhone);
        customerEmail = findViewById(R.id.customerEmail);
        customerAddress = findViewById(R.id.customerAddress);

        saveCustomer = findViewById(R.id.saveCustomer);

        saveCustomer.setOnClickListener(v -> {

            String name = customerName.getText().toString();

            if (name.isEmpty()) {
                Toast.makeText(this, "Enter customer name", Toast.LENGTH_SHORT).show();
            }
            else {
                Toast.makeText(this, "Customer added successfully", Toast.LENGTH_SHORT).show();
            }

        });
    }
}
