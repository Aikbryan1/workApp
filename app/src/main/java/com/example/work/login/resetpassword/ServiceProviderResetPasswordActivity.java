package com.example.work.login.resetpassword;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Button;

import com.example.work.R;

public class ServiceProviderResetPasswordActivity extends AppCompatActivity {
    private EditText newPasswordEditText, confirmPasswordEditText;
    private TextView errorNewPasswordText, errorConfirmPasswordText;
    private Button resetButton;
    private String newPassword, confirmPassword;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_service_provider_reset_password);

        initView();
        initListener();
        enableDisableButton();
        textListener();
    }

    private void initView() {
        newPasswordEditText = findViewById(R.id.et_new_password);
        confirmPasswordEditText = findViewById(R.id.et_confirm_password);
        errorNewPasswordText = findViewById(R.id.et_new_password);
        errorConfirmPasswordText = findViewById(R.id.tv_error_confirm_password);
        resetButton = findViewById(R.id.btn_reset);
    }
    private void initListener() {
        resetButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

            }
        });
    }
    private void textListener() {
        newPasswordTextListener();
        confirmPasswordTextListener();
    }
    private void newPasswordTextListener() {
        newPasswordEditText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void afterTextChanged(Editable editable) {
                newPassword = editable.toString();
                validateNewPassword(newPassword);
                enableDisableButton();

            }
        });
    }
    private void confirmPasswordTextListener() {
        confirmPasswordEditText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void afterTextChanged(Editable editable) {
                confirmPassword = editable.toString();
                validateConfirmPassword(confirmPassword);
                enableDisableButton();

            }
        });
    }

    private void validateNewPassword(String newPassword) {
        boolean isValid = true;

        if (newPassword.length() < 8) {
            isValid = false;
        }
        if (isValid) {
            errorNewPasswordText.setText(null);
            enableDisableButton();
        } else {
            errorNewPasswordText.setText("Password must be at least 8 characters long");
        }
    }
    private void validateConfirmPassword(String confirmPassword) {
        boolean isValid = confirmPassword.equals(newPassword);

        if (isValid) {
            errorConfirmPasswordText.setText(null);
        } else {
            errorConfirmPasswordText.setText("Passwords must match");
        }
    }
    private void enableDisableButton() {
        if (newPassword != null && confirmPassword != null) {
            resetButton.setEnabled(true);
            resetButton.setBackground(getResources().getDrawable(R.drawable.purple_button));
        } else {
            resetButton.setEnabled(false);
            resetButton.setBackground(getResources().getDrawable(R.drawable.disabled_button));
        }
    }
}