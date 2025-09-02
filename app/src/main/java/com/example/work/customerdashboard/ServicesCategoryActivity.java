package com.example.work.customerdashboard;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;

import com.example.work.R;
import com.example.work.utility.ServiceModel;
import com.example.work.utility.ServicesAdapter;

import java.util.ArrayList;
import java.util.List;

public class ServicesCategoryActivity extends AppCompatActivity {
    private RecyclerView recyclerView;
    private androidx.appcompat.widget.SearchView mySearchView;
    private ArrayList<ServiceModel> myServiceModel = new ArrayList<>();
    private View arrowBack;
    ServicesAdapter myAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_services_category);

        initView();
        recyclerView();
        mySearchView();
        initListener();
    }

    private void initView() {
        recyclerView = findViewById(R.id.recycler_view);
        mySearchView = findViewById(R.id.search_view);
        arrowBack = findViewById(R.id.view_back_button);
    }

    private void recyclerView() {
        recyclerView.setHasFixedSize(false);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(ServicesCategoryActivity.this, LinearLayoutManager.VERTICAL, false);
        recyclerView.setLayoutManager(linearLayoutManager);

        myAdapter = new ServicesAdapter(ServicesCategoryActivity.this, myServiceModel);

        myServiceModel.add(new ServiceModel( "Appliances/Electronics"));
        myServiceModel.add(new ServiceModel( "AUTO-Mechanic/A.C/Rewire/Panel"));
        myServiceModel.add(new ServiceModel( "A.C / Refrigeration Services"));
        myServiceModel.add(new ServiceModel( "Barber"));
        myServiceModel.add(new ServiceModel( "Beautician"));
        myServiceModel.add(new ServiceModel( "Brick Layer / Tiller / POP"));
        myServiceModel.add(new ServiceModel( "Carpentry Services"));
        myServiceModel.add(new ServiceModel( "Catering Services"));
        myServiceModel.add(new ServiceModel( "Cleaning / Laundry / Fumigation"));
        myServiceModel.add(new ServiceModel( "Dispatch Rider"));
        myServiceModel.add(new ServiceModel( "Electrical / Inverter Services"));
        myServiceModel.add(new ServiceModel( "Generator Services"));
        myServiceModel.add(new ServiceModel( "Hair Stylist"));
        myServiceModel.add(new ServiceModel( "Home/Interior Fittings"));
        myServiceModel.add(new ServiceModel( "Painter /Screeder / Wallpaper"));
        myServiceModel.add(new ServiceModel( "Phone / Laptop"));
        myServiceModel.add(new ServiceModel( "Photographer / Video"));
        myServiceModel.add(new ServiceModel( "Plumbing Services"));
        myServiceModel.add(new ServiceModel( "Real Estate Realtor"));
        myServiceModel.add(new ServiceModel( "Vehicle Towing"));
        myServiceModel.add(new ServiceModel( "Welder Service"));

        recyclerView.setAdapter(myAdapter);
           allServiceTypeAdapterClick();
    }
    private void  allServiceTypeAdapterClick() {
      myAdapter.setServiceTypeOnclickListener((position, model) -> {
                   Intent myIntent = new Intent(ServicesCategoryActivity.this, ServicesScreenActivity.class);
                   startActivity(myIntent);
      });
    }
    private void mySearchView() {
        mySearchView.setOnQueryTextListener(new androidx.appcompat.widget.SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                return false;
            }

            @Override
            public boolean onQueryTextChange(String newText) {

                filterJobs(newText);
                return false;
            }
        });
    }
    private void filterJobs(String newText) {

        List<ServiceModel> myFilteredList = new ArrayList<>();
//        run a for loop to compare elements
        try {
            for(ServiceModel items : myServiceModel){
                if(items.getServices().toLowerCase().contains(newText.toLowerCase())){
                    myFilteredList.add(items);
                }
            }
        }
        catch (NullPointerException e){
            Log.d("JobSeekerHomeFragment",  "exception is:" + e);
        }

        if(myFilteredList.isEmpty()){
//            dataContainer.setVisibility(View.GONE);
//            noResult.setVisibility(View.VISIBLE);
//            noData.setVisibility(View.GONE);
        }
        else{
//            dataContainer.setVisibility(View.VISIBLE);
//            noResult.setVisibility(View.GONE);
//            noData.setVisibility(View.GONE);
            myAdapter.filterList(myFilteredList);
        }
    }
    private void initListener() {
        arrowBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent myIntent = new Intent(ServicesCategoryActivity.this, CustomerDashboardActivity.class);
                startActivity(myIntent);
            }
        });
    }

}