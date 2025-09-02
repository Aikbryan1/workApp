package com.example.work.login.verifycode;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import com.example.work.R;
import com.example.work.login.resetpassword.CustomerResetPasswordActivity;

public class CustomerVerifyCodeActivity extends AppCompatActivity {
    private EditText codeEditText;
    private TextView errorCodeText;
    private Button continueButton;
    private String code;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_customer_verify_code);

        initView();
        initListener();
        enableDisableButton();
        textListener();

    }
    private void initView() {
        codeEditText = findViewById(R.id.et_code);
        errorCodeText = findViewById(R.id.tv_error_code);
        continueButton = findViewById(R.id.btn_continue);
    }

    private void initListener() {
        continueButton.setOnClickListener(view -> {
            Intent myIntent = new Intent(CustomerVerifyCodeActivity.this, CustomerResetPasswordActivity.class);
            startActivity(myIntent);
        });
    }
    private void textListener() {
        errorCodeText();
    }

    private void errorCodeText() {{
            errorCodeText.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

                }

                @Override
                public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {

                }

                @Override
                public void afterTextChanged(Editable editable) {
                    code = editable.toString();
                    validateCode(code);
                    enableDisableButton();
                }
            });
        }
    }

    private void validateCode(String code) {
            boolean isVaild = true;

            if (isVaild) {
                errorCodeText.setText(null);
            } else {
                errorCodeText.setText("Enter the 4 digit code sent to your email");
            }
        }

        private void enableDisableButton() {
            if (code != null) {
                continueButton.setEnabled(true);
                continueButton.setBackground(getResources().getDrawable(R.drawable.purple_button));
            } else {
                continueButton.setEnabled(false);
                continueButton.setBackground(getResources().getDrawable(R.drawable.disabled_button));
            }
        }
    }
