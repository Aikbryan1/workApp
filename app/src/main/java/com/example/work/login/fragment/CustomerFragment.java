package com.example.work.login.fragment;

import android.content.Intent;
import android.os.Bundle;

import androidx.fragment.app.Fragment;

import android.text.Editable;
import android.text.TextWatcher;
import android.util.Patterns;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import com.example.work.customerdashboard.CustomerDashboardActivity;
import com.example.work.login.recoverpassword.CustomerRecoverPasswordActivity;
import com.example.work.R;
import com.example.work.signup.ServiceProviderSignUpActivity;

public class CustomerFragment extends Fragment {
    private View myView;
    private EditText emailEditText, passwordEditText;
    private TextView forgotPasswordText, signUpText, errorEmailText, errorPasswordText;
    private Button loginButton;
    private String email, password;

    public CustomerFragment() {
        // Required empty public constructor
    }

    @Override
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        myView = inflater.inflate(R.layout.fragment_customer, container, false);

        initComponent();
        return myView;
    }

    private void initComponent() {
        initView();
        initListener();
        enableDisableButton();
        textListener();

    }
    private void initView() {
        emailEditText = myView.findViewById(R.id.et_email);
        passwordEditText = myView.findViewById(R.id.et_password);
        forgotPasswordText = myView.findViewById(R.id.tv_forgot_password);
        errorEmailText = myView.findViewById(R.id.tv_error_email_password);
        errorPasswordText = myView.findViewById(R.id.tv_error_message_password);
        loginButton = myView.findViewById(R.id.btn_login);
        signUpText = myView.findViewById(R.id.tv_sign_up);
    }
    private void initListener() {
        forgotPasswordText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent myIntent = new Intent(getActivity(), CustomerRecoverPasswordActivity.class);
                startActivity(myIntent);
            }
        });

        signUpText.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                Intent myIntent = new Intent(getActivity(), ServiceProviderSignUpActivity.class);
                startActivity(myIntent);

            }
        });

        loginButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent myIntent = new Intent(getActivity(), CustomerDashboardActivity.class);
                myIntent.putExtra("email", email);
                startActivity(myIntent);
            }
        });
    }
    private void textListener() {
        emailTextListener();
        passwordTextListener();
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
    private void passwordTextListener() {
        passwordEditText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void afterTextChanged(Editable editable) {
                password = editable.toString();
                validatePassword(password);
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
        }
        else{
            // Email address is invalid
            errorEmailText.setText("Please enter a valid email address.");
        }
    }
    private void validatePassword(String password) {
        boolean isValid = true;

        // Check length
        if (password.length() < 8) {
            isValid = false;
        }

        if (isValid) {
            errorPasswordText.setText(null);
            enableDisableButton();
            // Password is valid
        } else {
            // Password is invalid
            errorPasswordText.setText("Password must be at least 8 characters long");
        }
      }
        private void enableDisableButton() {
            if (email != null && email.length() > 7 && password != null && password.length() > 7){
                loginButton.setEnabled(true);
                loginButton.setBackground(getResources().getDrawable(R.drawable.purple_button));
            } else {
                loginButton.setEnabled(false);
                loginButton.setBackground(getResources().getDrawable(R.drawable.disabled_button));
            }
    }
}