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

import com.db.registerloginsqlite.databinding.ActivityRegisterBinding;

public class Register_Activity extends AppCompatActivity {
    EditText edname;
    EditText edpass;
    Button btnReg;
    dbconn db;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);


        //Get All Elements

        edname=findViewById(R.id.name);
        edpass=findViewById(R.id.password);
        btnReg=findViewById(R.id.btnregister);
        db=new dbconn(getApplicationContext());

        btnReg.setOnClickListener(v->{
            if(edname.getText().toString().isEmpty()||edpass.getText().toString().isEmpty()){
                Toast.makeText(getApplicationContext(),"Fill all Fields",Toast.LENGTH_SHORT).show();
            }

            else{
            boolean success=db.insertUSER(edname.getText().toString(),edpass.getText().toString());
            if(success){
                Toast.makeText(getApplicationContext(),"Successfully Registered", Toast.LENGTH_SHORT).show();

                Intent intent=new Intent(Register_Activity.this,Login_Activity.class);
                startActivity(intent);
            }
            else{
                Toast.makeText(getApplicationContext(),"Not Added", Toast.LENGTH_SHORT).show();
            }
            }
        });



    }


}