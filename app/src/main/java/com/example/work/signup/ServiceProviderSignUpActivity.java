package com.example.work.signup;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.util.Patterns;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import com.example.work.R;

public class ServiceProviderSignUpActivity extends AppCompatActivity {
    private View backView;
    private EditText firstNameEditText, lastNameEditText, emailEditText, phoneNumberEditText, stateEditText, cityEditText, addressEditText, openHourEditText, closeHourEditText, passwordEditText, confirmPasswordEditText, referralCodeEditText;
    private TextView errorFirstNameText, errorLastNameText, errorEmailText, errorNumberText, errorStateText, errorCityText, errorAddressText, errorOpenHoursText, errorCloseHoursText, errorPasswordText, errorConfirmPasswordText, errorReferralCodeText;
    private Button continueButton;
    private String firstname, lastname, email, number, state, city, address, openhour, closehour, password, confirmpassword, referralcode;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_service_provider_sign_up);

        initView();
        initListener();
        enableDisableButton();
        textListener();
    }

    private void initView() {
        backView = findViewById(R.id.back);
        firstNameEditText = findViewById(R.id.et_first_name);
        lastNameEditText = findViewById(R.id.et_last_name);
        emailEditText = findViewById(R.id.et_email);
        phoneNumberEditText = findViewById(R.id.et_phone_number);
        stateEditText = findViewById(R.id.et_state);
        cityEditText = findViewById(R.id.et_city);
        addressEditText = findViewById(R.id.et_address);
        openHourEditText = findViewById(R.id.et_open_hours);
        closeHourEditText = findViewById(R.id.et_close_hours);
        passwordEditText = findViewById(R.id.et_password);
        confirmPasswordEditText = findViewById(R.id.et_confirm_password);
        referralCodeEditText = findViewById(R.id.et_referral_code);
        errorFirstNameText = findViewById(R.id.tv_error_first_name);
        errorLastNameText = findViewById(R.id.tv_error_last_name);
        errorEmailText = findViewById(R.id.tv_error_email);
        errorNumberText = findViewById(R.id.tv_error_number);
        errorStateText = findViewById(R.id.tv_error_state);
        errorCityText = findViewById(R.id.tv_city);
        errorAddressText = findViewById(R.id.tv_error_address);
        errorOpenHoursText = findViewById(R.id.tv_error_open_hours);
        errorCloseHoursText = findViewById(R.id.tv_error_close_hours);
        errorPasswordText = findViewById(R.id.tv_error_password);
        errorConfirmPasswordText = findViewById(R.id.tv_error_confirm_password);
        errorReferralCodeText = findViewById(R.id.tv_error_referral_code);
        continueButton = findViewById(R.id.btn_continue);
    }

    private void initListener() {
        continueButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

            }
        });
    }

    private void textListener() {
        firstNameTextListener();
        lastNameTextListener();
        emailTextListener();
        phoneNumberTextListener();
        stateTextListener();
        cityTextListener();
        addressTextListener();
        openHoursTextListener();
        closeHoursTextListener();
        passwordTextListener();
        confirmPasswordTextListener();
        referralCodeTextListener();
    }

    private void firstNameTextListener() {
        firstNameEditText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void afterTextChanged(Editable editable) {
                firstname = editable.toString();
                validateFname(firstname);
                enableDisableButton();
            }
        });
    }

    private void lastNameTextListener() {
        lastNameEditText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void afterTextChanged(Editable editable) {
                lastname = editable.toString();
                validateLname(lastname);
                enableDisableButton();
            }
        });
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

    private void phoneNumberTextListener() {
        phoneNumberEditText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void afterTextChanged(Editable editable) {
                number = editable.toString();
                validateNumber(number);
                enableDisableButton();
            }
        });
    }

    private void stateTextListener() {
        stateEditText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void afterTextChanged(Editable editable) {
                state = editable.toString();
                validateState(state);
                enableDisableButton();
            }
        });
    }

    private void cityTextListener() {
        cityEditText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void afterTextChanged(Editable editable) {
                city = editable.toString();
                validateCity(city);
                enableDisableButton();
            }
        });
    }

    private void addressTextListener() {
        addressEditText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void afterTextChanged(Editable editable) {
                address = editable.toString();
                validateAddress(address);
                enableDisableButton();
            }
        });
    }

    private void openHoursTextListener() {
        openHourEditText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void afterTextChanged(Editable editable) {
                openhour = editable.toString();
                validateOpenHour(openhour);
                enableDisableButton();
            }
        });
    }

    private void closeHoursTextListener() {
        closeHourEditText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void afterTextChanged(Editable editable) {
                closehour = editable.toString();
                validateCloseHour(closehour);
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
                confirmpassword = editable.toString();
                validateConfirmPassword(confirmpassword);
                enableDisableButton();
            }
        });
    }

    private void referralCodeTextListener() {
        referralCodeEditText.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void afterTextChanged(Editable editable) {
                referralcode = editable.toString();
                    validateReferralCode(referralcode);
                enableDisableButton();
            }
        });
    }

    private void validateFname(String firstname) {
        boolean isValid = true;

        if (firstname.length() < 3) {
            isValid = false;
        }
        if (isValid) {
            errorFirstNameText.setText(null);
            enableDisableButton();
        } else {
            errorFirstNameText.setText("Pleas enter your first name (at least three letters)");
        }
    }

    private void validateLname(String lastname) {
        boolean isValid = true;

        if (lastname.length() < 3) {
            isValid = false;
        }
        if (isValid) {
            errorLastNameText.setText(null);
            enableDisableButton();
        } else {
            errorLastNameText.setText("Pleas enter your last name (at least three letters)");
        }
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
            errorEmailText.setText("Please enter a valid email address.");
        }
    }

    private void validateNumber(String number) {
        boolean isValid = number.matches("^0\\d{10}$") || number.matches("^+234\\d{10}$");

        if (isValid) {
            errorNumberText.setText(null);
            enableDisableButton();
        } else {
            errorNumberText.setText("Please enter a valid number");
        }
    }

    private void validateState(String state) {
        boolean isValid = true;

        if (state.trim().length() < 3) {
            isValid = false;
        }
        if (!state.matches("^[a-zA-Z]+$")) {
            isValid = false;
        }
        if (isValid) {
            errorStateText.setText(null);
            enableDisableButton();
        } else {
            errorStateText.setText("Please enter your State of Residence");
        }
    }

    private void validateCity(String city) {
        boolean isValid = true;

        if (city.trim().length() < 3) {
            isValid = false;
        }
        if (!city.matches("^[a-zA-Z]+$")) {
            isValid = false;
        }
        if (isValid) {
            errorCityText.setText(null);
            enableDisableButton();
        } else {
            errorCityText.setText("Please enter your City of Residence");
        }
    }

    private void validateAddress(String address) {
        boolean isValid = true;

        if (address.trim().length() < 10) {
            isValid = false;
        }
        if (isValid) {
            errorAddressText.setText(null);
            enableDisableButton();
        } else {
            errorAddressText.setText("Please enter a valid address (more than 9 characters)");
        }
    }

    private void validateOpenHour(String openhour) {
        boolean isValid = openhour.matches("^(?:[01]\\d|[0-3]):[0-5]\\d$");

        if (isValid) {
            errorOpenHoursText.setText(null);
            enableDisableButton();
        } else {
            errorOpenHoursText.setText("Please enter a valid opening hour (HH:mm)");
        }
    }

    private void validateCloseHour(String closehour) {
        boolean isValid = closehour.matches("^(?:[01]\\d|[0-3]):[0-5]\\d$");

        if (isValid) {
            errorCloseHoursText.setText(null);
            enableDisableButton();
        } else {
            errorCloseHoursText.setText("Please enter a valid closing hour (HH:mm)");
        }
    }

    private void validatePassword(String password) {
        boolean isValid = true;

        if (password.length() < 8) {
            isValid = false;
        }
        if (isValid) {
            errorPasswordText.setText(null);
            enableDisableButton();
        } else {
            errorPasswordText.setText("Password must be at least 8 characters long");
        }
    }

    private void validateConfirmPassword(String confirmpassword) {
        boolean isValid = confirmpassword.equals(password);

        if (isValid) {
            errorConfirmPasswordText.setText(null);
        } else {
            errorConfirmPasswordText.setText("Passwords must match");
        }
    }
    private void validateReferralCode(String referralcode) {
        boolean isVaild = true;

        if (isVaild) {
            errorReferralCodeText.setText(null);
        } else {
            errorReferralCodeText.setText("Enter a valid code");
        }
    }

    private void enableDisableButton() {
        if (firstname != null && lastname != null && email != null && number != null && state != null && city != null && address != null && openhour != null && closehour != null &&
                password != null && confirmpassword != null && referralcode != null) {
            continueButton.setEnabled(true);
            continueButton.setBackground(getResources().getDrawable(R.drawable.purple_button));
        } else {
            continueButton.setEnabled(false);
            continueButton.setBackground(getResources().getDrawable(R.drawable.disabled_button));
        }
    }
}