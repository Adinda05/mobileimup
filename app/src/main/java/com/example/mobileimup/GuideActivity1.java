package com.example.mobileimup;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class GuideActivity extends AppCompatActivity {

    TextView tabOrganik, tabAnorganik, tabB3, tabElektronik, tabCampuran;
    ImageView backBtn;

    LinearLayout navHome, navGuide, navAbout, navProfile;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_guide);

        backBtn = findViewById(R.id.backBtn);

        tabOrganik     = findViewById(R.id.tabOrganik);
        tabAnorganik   = findViewById(R.id.tabAnorganik);
        tabB3          = findViewById(R.id.tabB3);
        tabElektronik  = findViewById(R.id.tabElektronik);
        tabCampuran    = findViewById(R.id.tabCampuran);

        navHome   = findViewById(R.id.navHome);
        navGuide  = findViewById(R.id.navGuide);
        navAbout  = findViewById(R.id.navAbout);
        navProfile= findViewById(R.id.navProfile);


        // BACK TO PREVIOUS
        backBtn.setOnClickListener(v -> finish());


        // TAB SELECTION
        setTabListeners();


        // BOTTOM NAVIGATION
        navHome.setOnClickListener(v ->
                startActivity(new Intent(GuideActivity.this, HomeActivity.class)));

        navGuide.setOnClickListener(v ->
                startActivity(new Intent(GuideActivity.this, GuideActivity.class)));

        navAbout.setOnClickListener(v ->
                startActivity(new Intent(GuideActivity.this, AboutActivity.class)));

        navProfile.setOnClickListener(v ->
                startActivity(new Intent(GuideActivity.this, ProfileActivity.class)));
    }


    // ---------------------------
    //      TAB LOGIC
    // ---------------------------
    private void resetTabs() {
        int normalColor = getResources().getColor(R.color.ecoGreen);

        tabOrganik.setTextColor(normalColor);
        tabAnorganik.setTextColor(normalColor);
        tabB3.setTextColor(normalColor);
        tabElektronik.setTextColor(normalColor);
        tabCampuran.setTextColor(normalColor);

        tabOrganik.setBackground(null);
        tabAnorganik.setBackground(null);
        tabB3.setBackground(null);
        tabElektronik.setBackground(null);
        tabCampuran.setBackground(null);
    }

    private void setTabListeners() {

        tabOrganik.setOnClickListener(v -> {
            resetTabs();
            selectTab(tabOrganik);
        });

        tabAnorganik.setOnClickListener(v -> {
            resetTabs();
            selectTab(tabAnorganik);
        });

        tabB3.setOnClickListener(v -> {
            resetTabs();
            selectTab(tabB3);
        });

        tabElektronik.setOnClickListener(v -> {
            resetTabs();
            selectTab(tabElektronik);
        });

        tabCampuran.setOnClickListener(v -> {
            resetTabs();
            selectTab(tabCampuran);
        });
    }

    private void selectTab(TextView tab) {
        int activeColor = getResources().getColor(R.color.ecoGreen);
        tab.setTextColor(activeColor);
        tab.setBackgroundResource(R.drawable.tab_active_underline);
    }
}
