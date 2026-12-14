package com.example.myapplication;

import android.os.Bundle;
import android.content.Intent;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class CustomerDetailsActivity extends AppCompatActivity {

    TextView detailName, detailPhone, detailEmail, detailAddress;
    Button editCustomer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_customer_details);

        detailName = findViewById(R.id.detailName);
        detailPhone = findViewById(R.id.detailPhone);
        detailEmail = findViewById(R.id.detailEmail);
        detailAddress = findViewById(R.id.detailAddress);

        editCustomer = findViewById(R.id.editCustomer);

        detailName.setText("Name: " + getIntent().getStringExtra("name"));
        detailPhone.setText("Phone: " + getIntent().getStringExtra("phone"));
        detailEmail.setText("Email: " + getIntent().getStringExtra("email"));
        detailAddress.setText("Address: " + getIntent().getStringExtra("address"));

        editCustomer.setOnClickListener(v -> {
            Intent i = new Intent(CustomerDetailsActivity.this, EditCustomerActivity.class);
            startActivity(i);
        });
    }
}