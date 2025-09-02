package com.example.work.login.recoverpassword;

import static android.app.PendingIntent.getActivity;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Patterns;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.work.R;
import com.example.work.login.verifycode.CustomerVerifyCodeActivity;
import com.example.work.login.verifycode.ServiceProviderVerifyCodeActivity;

public class ServiceProviderRecoverPasswordActivity extends AppCompatActivity {
    private EditText emailEditText;
    private TextView errorEmailText;
    private Button getCodeButton;
    private String email;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_service_provider_recover_password);

        intiView();
        initListener();
        enableDisableButton();
        textListener();
    }

    private void intiView() {
        emailEditText = findViewById(R.id.et_email);
        getCodeButton = findViewById(R.id.btn_get_code);
    }

    private void initListener() {
        getCodeButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent myIntent = new Intent(ServiceProviderRecoverPasswordActivity.this, ServiceProviderVerifyCodeActivity.class);
                startActivity(myIntent);
            }
        });
    }

    private void textListener() {
        emailTextListener();
    }

    private void emailTextListener() {
        emailEditText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void afterTextChanged(Editable editable) {
                email = editable.toString();
                validateEmail(email);
                enableDisableButton();
            }
        });
    }

    private void validateEmail(String email) {
        boolean isValid = Patterns.EMAIL_ADDRESS.matcher(email).matches();

        if (email.length() < 8) {
            isValid = false;
        }
        if (isValid) {
            // Email address is valid
            errorEmailText.setText(null);
            enableDisableButton();
        } else {
            // Email address is invalid
            errorEmailText.setText("Please enter the email address you registered with.");
        }
    }
    private void enableDisableButton() {
        if (email != null ) {
            getCodeButton.setEnabled(true);
            getCodeButton.setBackground(getResources().getDrawable(R.drawable.purple_button));
        } else {
            getCodeButton.setEnabled(false);
            getCodeButton.setBackground(getResources().getDrawable(R.drawable.disabled_button));
        }
    }
}
