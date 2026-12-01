
package com.example.campusconnect;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.tabs.TabLayout;
import com.google.android.material.navigation.NavigationView;

public class DashboardActivity extends AppCompatActivity {

    RecyclerView rvProducts;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        // Toolbar Setup
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        // Welcome Message
        String name = getSharedPreferences("CampusConnect", MODE_PRIVATE)
                .getString("name", "Student");

        ((TextView) findViewById(R.id.tvWelcome))
                .setText("Welcome, " + name + "!");

        // Profile Button
        findViewById(R.id.btnProfile).setOnClickListener(v ->
                startActivity(new Intent(this, ProfileActivity.class))
        );

        // Logout Button
        findViewById(R.id.btnLogout).setOnClickListener(v -> logout());

        // RecyclerView Setup
        rvProducts = findViewById(R.id.rvProducts);
        rvProducts.setLayoutManager(new LinearLayoutManager(this));

        ProductAdapter adapter =
                new ProductAdapter(ProductData.getProducts());

        rvProducts.setAdapter(adapter);

        // STEP 20: TAB NAVIGATION

        TabLayout tabLayout = findViewById(R.id.tabLayout);

        View homeContent = findViewById(R.id.homeContent);
        TextView tabContent = findViewById(R.id.tabContent);

        tabLayout.addTab(tabLayout.newTab().setText("Home"));
        tabLayout.addTab(tabLayout.newTab().setText("Categories"));
        tabLayout.addTab(tabLayout.newTab().setText("Favorites"));
        tabLayout.addTab(tabLayout.newTab().setText("Profile"));

        tabLayout.addOnTabSelectedListener(
                new TabLayout.OnTabSelectedListener() {

                    @Override
                    public void onTabSelected(TabLayout.Tab tab) {

                        int position = tab.getPosition();

                        if (position == 0) {
                            homeContent.setVisibility(View.VISIBLE);
                            tabContent.setVisibility(View.GONE);
                        } else {
                            homeContent.setVisibility(View.GONE);
                            tabContent.setVisibility(View.VISIBLE);

                            if (position == 1) {
                                tabContent.setText("Product Categories");
                            } else if (position == 2) {
                                tabContent.setText("Your Favorite Products");
                            } else if (position == 3) {
                                tabContent.setText("My Profile");
                            }
                        }
                    }

                    @Override
                    public void onTabUnselected(TabLayout.Tab tab) {
                    }

                    @Override
                    public void onTabReselected(TabLayout.Tab tab) {
                    }
                });

        // STEP 21: NAVIGATION DRAWER

        DrawerLayout drawerLayout = findViewById(R.id.drawerLayout);
        NavigationView navigationView =
                findViewById(R.id.navigationView);

        // Hamburger Menu Icon
        toolbar.setNavigationIcon(
                android.R.drawable.ic_menu_sort_by_size
        );

        toolbar.setNavigationOnClickListener(v ->
                drawerLayout.openDrawer(GravityCompat.START)
        );

        // Drawer Menu Click Handling
        navigationView.setNavigationItemSelectedListener(item -> {

            int id = item.getItemId();

            if (id == R.id.drawerHome) {

                tabLayout.getTabAt(0).select();

            } else if (id == R.id.drawerCategories) {

                tabLayout.getTabAt(1).select();

            } else if (id == R.id.drawerFavorites) {

                tabLayout.getTabAt(2).select();

            } else if (id == R.id.drawerProfile) {

                startActivity(new Intent(this, ProfileActivity.class));

            } else if (id == R.id.drawerLogout) {

                logout();
            }

            drawerLayout.closeDrawer(GravityCompat.START);
            return true;
        });
    }

    // Create Options Menu
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.options_menu, menu);
        return true;
    }

    // Handle Options Menu Selections
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {

        int id = item.getItemId();

        if (id == R.id.menuHome) {

            tabLayoutSelectHome();
            return true;

        } else if (id == R.id.menuProfile) {

            startActivity(new Intent(this, ProfileActivity.class));
            return true;

        } else if (id == R.id.menuSettings) {

            Toast.makeText(this, "Settings Selected",
                    Toast.LENGTH_SHORT).show();
            return true;

        } else if (id == R.id.menuLogout) {

            logout();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    // Select Home Tab
    private void tabLayoutSelectHome() {
        TabLayout tabLayout = findViewById(R.id.tabLayout);
        tabLayout.getTabAt(0).select();
    }

    // Logout Function
    private void logout() {

        startActivity(new Intent(this, LoginActivity.class)
                .addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP
                        | Intent.FLAG_ACTIVITY_NEW_TASK));

        finish();
    }
}
