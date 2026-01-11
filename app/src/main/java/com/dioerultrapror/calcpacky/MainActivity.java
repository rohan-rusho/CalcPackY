package com.dioerultrapror.calcpacky;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {

    private BottomNavigationView bottomNav;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        bottomNav = findViewById(R.id.bottomNav);

        // Load default fragment (EMI)
        if (savedInstanceState == null) {
            loadFragment(new LoanEmiFragment());
            bottomNav.setSelectedItemId(R.id.navigation_loan_emi);
        }

        bottomNav.setOnItemSelectedListener(item -> {

            Fragment selectedFragment = null;

            int id = item.getItemId();

            if (id == R.id.navigation_loan_emi) {
                selectedFragment = new LoanEmiFragment();
            } else if (id == R.id.navigation_square_cube) {
                selectedFragment = new SquareCubeFragment();
            } else if (id == R.id.navigation_ratio) {
                selectedFragment = new RatioFragment();
            } else if (id == R.id.navigation_average) {
                selectedFragment = new AverageFragment();
            }

            if (selectedFragment != null) {
                loadFragment(selectedFragment);
                return true;
            }

            return false;
        });
    }

    private void loadFragment(@NonNull Fragment fragment) {
        getSupportFragmentManager()
                .beginTransaction()
                .replace(R.id.fragmentContainer, fragment)
                .commit();
    }
}
