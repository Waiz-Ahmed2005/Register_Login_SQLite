package com.db.registerloginsqlite;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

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
        db=new dbconn(this);

        btnReg.setOnClickListener(v->{
            if(edname.getText().toString().isEmpty()||edpass.getText().toString().isEmpty()){
                Toast.makeText(getApplicationContext(),"Fill all Fields",Toast.LENGTH_SHORT).show();
            }
            else if(db.checkUsername(edname.getText().toString())){
                Toast.makeText(getApplicationContext(),"UserName Already Exists",Toast.LENGTH_SHORT).show();
                edname.setText("");
            }

            else{
            boolean success=db.insertUSER(edname.getText().toString(),edpass.getText().toString());
            if(success){
                Toast.makeText(getApplicationContext(),"Successfully Registered", Toast.LENGTH_SHORT).show();

                Intent intent=new Intent(Register_Activity.this,Login_Activity.class);
                startActivity(intent);
                finish();

            }
            else{
                Toast.makeText(getApplicationContext(),"Not Added", Toast.LENGTH_SHORT).show();
            }
            }
        });

        Button btnlogin=findViewById(R.id.login);
        btnlogin.setOnClickListener(v->{
            startActivity(new Intent(this,Login_Activity.class));
            finish();
        });



    }


}