package com.db.registerloginsqlite;

import android.content.Intent;
import android.os.Bundle;

import com.google.android.material.snackbar.Snackbar;

import androidx.appcompat.app.AppCompatActivity;

import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;

import com.db.registerloginsqlite.databinding.ActivityLoginBinding;

public class Login_Activity extends AppCompatActivity {
    EditText edname;
    EditText edpass;
    Button btnLog;
    dbconn db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);


        //Get All Elements

        edname = findViewById(R.id.name);
        edpass = findViewById(R.id.password);
        btnLog = findViewById(R.id.btnlogin);
        db = new dbconn(getApplicationContext());

        btnLog.setOnClickListener(new View.OnClickListener() {


            @Override
            public void onClick(View v) {
                if(edname.getText().toString().isEmpty()||edpass.getText().toString().isEmpty()){
                    Toast.makeText(getApplicationContext(),"Fill all Fields",Toast.LENGTH_SHORT).show();
                }

                else{
                boolean chk = db.checkuser(edname.getText().toString(), edpass.getText().toString());
                if (chk) {
                    Toast.makeText(getApplicationContext(), "Successfully Logged In", Toast.LENGTH_SHORT).show();
                    Intent intent = new Intent(Login_Activity.this, MainActivity.class);
                    startActivity(intent);

                } else {
                    Toast.makeText(getApplicationContext(), "User Does Not Exists", Toast.LENGTH_SHORT).show();

                }
                }
            }
        });

    }
}
