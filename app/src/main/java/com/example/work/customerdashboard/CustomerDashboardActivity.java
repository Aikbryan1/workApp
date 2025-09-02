package com.example.work.customerdashboard;

import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.example.work.customerdashboard.fragment.CustomerAnnouncementFragment;
import com.example.work.customerdashboard.fragment.CustomerHomeFragment;
import com.example.work.customerdashboard.fragment.CustomerProfileFragment;
import com.example.work.R;
import com.google.android.material.navigation.NavigationView;

public class CustomerDashboardActivity extends AppCompatActivity {
    private View viewHomePurple, viewHomeBlack, viewAnnouncementPurple, viewAnnouncementBlack, viewProfilePurple, viewProfileBlack;
    private TextView homeText, announcementText, profileText, emailText;
    private RelativeLayout homeLayout, announcementLayout, profileLayout;
    private Toolbar myToolBar;
    private NavigationView myNavigationView;
    private DrawerLayout myDrawerLayout;
    FragmentManager myFragmentManager;
    FragmentTransaction myFragmentTransaction;
    private ActionBarDrawerToggle myDrawerToggle;
    private View headerView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_customer_dashboard);

        initView();
        navDrawer();
        initListener();
    }
    private void initView() {
        viewHomePurple = findViewById(R.id.view_home_purple);
        viewHomeBlack = findViewById(R.id.view_home_black);
        viewAnnouncementPurple = findViewById(R.id.view_announcement_purple);
        viewAnnouncementBlack = findViewById(R.id.view_announcement_black);
        viewProfilePurple = findViewById(R.id.view_profile_purple);
        viewProfileBlack = findViewById(R.id.view_profile_black);
        homeText = findViewById(R.id.tv_home);
        announcementText = findViewById(R.id.tv_announcement);
        profileText = findViewById(R.id.tv_profile);
        emailText = findViewById(R.id.tv_email);
        homeLayout = findViewById(R.id.layout_home);
        announcementLayout = findViewById(R.id.layout_announcement);
        profileLayout = findViewById(R.id.layout_profile);
        myToolBar = findViewById(R.id.tool_bar);
        myDrawerLayout = findViewById(R.id.drawer_layout);
        myNavigationView = findViewById(R.id.nav_view);
        startFragment();

        Intent myintent = getIntent();
        String email = myintent.getStringExtra("email");

        emailText.setText(email);
    }


    private void navDrawer() {
        setSupportActionBar(myToolBar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(false);
        myDrawerToggle = new ActionBarDrawerToggle(this, myDrawerLayout, myToolBar, R.string.nav_open, R.string.nav_close);
        myDrawerToggle.syncState();
        myDrawerToggle.getDrawerArrowDrawable().setColor(getResources().getColor(R.color.black));
//        drawerLayout.addDrawerListener(toggle);
        // Set the custom icon
//        myDrawerToggle.setHomeAsUpIndicator(R.drawable.menu_drawer);
//        myDrawerToggle.setDrawerIndicatorEnabled(false); // D
        myDrawerLayout.addDrawerListener(myDrawerToggle);
        myNavigationView.bringToFront();

        headerView();
    }

    @SuppressLint("SetTextI18n")
    private void headerView() {
        headerView = myNavigationView.getHeaderView(0);
        navInitView();
        navInItListener();
    }

    @SuppressLint("SetTextI18n")
    private void navInitView() {

//        profile = headerView.findViewById(R.id.tv_profile);
//        changePin = headerView.findViewById(R.id.tv_change_pin);
//        bankDetails = headerView.findViewById(R.id.tv_bank_details);
//        help = headerView.findViewById(R.id.tv_help);
//        settings = headerView.findViewById(R.id.tv_settings);
//        enrolledCourses = headerView.findViewById(R.id.tv_enrolled_courses);
//        logOut = headerView.findViewById(R.id.tv_log_out);
//        enrolledCourses.setVisibility(View.GONE);
    }

    @SuppressLint("QueryPermissionsNeeded")
    private void navInItListener() {
//        profile.setOnClickListener(view -> {
//            Tools.navigateToPage(MarketerDashboardActivity.this, MarketerProfileActivity.class);
//            getViewBinding().drawerLayout.closeDrawer(GravityCompat.START);
//
//        });
//
//        changePin.setOnClickListener(view -> {
//            Tools.navigateToPage(MarketerDashboardActivity.this, MarketerChangePinActivity.class);
//            getViewBinding().drawerLayout.closeDrawer(GravityCompat.START);
//        });
//
//        bankDetails.setOnClickListener(view -> {
//            Tools.navigateToPage(MarketerDashboardActivity.this, AddMarketerBankDetailsActivity.class);
//            getViewBinding().drawerLayout.closeDrawer(GravityCompat.START);
//        });
//
//        help.setOnClickListener(view -> {
//            Intent intent = new Intent(Intent.ACTION_VIEW);
//            intent.setData(Uri.parse(url));
//            intent.resolveActivity(getPackageManager());
//            startActivity(intent);
//
//            getViewBinding().drawerLayout.closeDrawer(GravityCompat.START);
//        });
//
//        settings.setOnClickListener(view -> {
//            Tools.navigateToPage(MarketerDashboardActivity.this, MarketerSettingsActivity.class);
//            getViewBinding().drawerLayout.closeDrawer(GravityCompat.START);
//        });
//
//        logOut.setOnClickListener(view -> {
//            Dialogs.logOutDialog(MarketerDashboardActivity.this);
//            getViewBinding().drawerLayout.closeDrawer(GravityCompat.START);
//        });
    }

    private void startFragment() {
       myFragmentManager = getSupportFragmentManager();
        myFragmentTransaction = myFragmentManager.beginTransaction();
       CustomerHomeFragment myCustomerHomeFragment  = new CustomerHomeFragment();
       myFragmentTransaction.add(R.id.fragment_container, myCustomerHomeFragment).commit();
    }
    private void initListener() {
        homeLayout();
        announcementLayout();
        profileLayout();
    }
    private void homeLayout() {
        homeLayout.setOnClickListener(view -> {

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                viewHomePurple.setVisibility(View.VISIBLE);
                viewHomeBlack.setVisibility(View.INVISIBLE);
                homeText.setTextColor(getColor(R.color.purple));

                viewAnnouncementPurple.setVisibility(View.INVISIBLE);
                viewAnnouncementBlack.setVisibility(View.VISIBLE);
                announcementText.setTextColor(getColor(R.color.black));

                viewProfilePurple.setVisibility(View.INVISIBLE);
                viewProfileBlack.setVisibility(View.VISIBLE);
                profileText.setTextColor(getColor(R.color.black));

                myFragmentManager = getSupportFragmentManager();
                myFragmentTransaction = myFragmentManager.beginTransaction();
                CustomerHomeFragment myCustomerHomeFragment  = new CustomerHomeFragment();
                myFragmentTransaction.replace(R.id.fragment_container, myCustomerHomeFragment).commit();

            }
        });
    }
    private void announcementLayout() {
        announcementLayout.setOnClickListener(view -> {

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                viewAnnouncementPurple.setVisibility(View.VISIBLE);
                viewAnnouncementBlack.setVisibility(View.INVISIBLE);
                announcementText.setTextColor(getColor(R.color.purple));

                viewHomePurple.setVisibility(View.INVISIBLE);
                viewHomeBlack.setVisibility(View.VISIBLE);
                homeText.setTextColor(getColor(R.color.black));

                viewProfilePurple.setVisibility(View.INVISIBLE);
                viewProfileBlack.setVisibility(View.VISIBLE);
                profileText.setTextColor(getColor(R.color.black));

                myFragmentManager = getSupportFragmentManager();
                myFragmentTransaction = myFragmentManager.beginTransaction();
                CustomerAnnouncementFragment myCustomerAnnouncementFragment  = new CustomerAnnouncementFragment();
                myFragmentTransaction.replace(R.id.fragment_container, myCustomerAnnouncementFragment).commit();

            }
        });
    }
    private void profileLayout() {
        profileLayout.setOnClickListener(view -> {

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                viewProfilePurple.setVisibility(View.VISIBLE);
                viewProfileBlack.setVisibility(View.INVISIBLE);
                profileText.setTextColor(getColor(R.color.purple));

                viewHomePurple.setVisibility(View.INVISIBLE);
                viewHomeBlack.setVisibility(View.VISIBLE);
                homeText.setTextColor(getColor(R.color.black));

                viewAnnouncementPurple.setVisibility(View.INVISIBLE);
                viewAnnouncementBlack.setVisibility(View.VISIBLE);
                announcementText.setTextColor(getColor(R.color.black));

                myFragmentManager = getSupportFragmentManager();
                myFragmentTransaction = myFragmentManager.beginTransaction();
                CustomerProfileFragment myCustomerProfileFragment  = new CustomerProfileFragment();
                myFragmentTransaction.replace(R.id.fragment_container, myCustomerProfileFragment).commit();

            }
        });
    }
}