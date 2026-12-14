
package com.example.myapplication;

import android.os.Bundle;
import android.content.Intent;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class DashboardActivity extends AppCompatActivity {

    Button addCustomer, viewCustomers;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        addCustomer = findViewById(R.id.addCustomer);
        viewCustomers = findViewById(R.id.viewCustomers);
        viewCustomers.setOnClickListener(v -> {
            Intent i = new Intent(DashboardActivity.this, ViewCustomersActivity.class);
            startActivity(i);
        });

        addCustomer.setOnClickListener(v -> {
            Intent i = new Intent(DashboardActivity.this, AddCustomerActivity.class);
            startActivity(i);
        });
    }
}
