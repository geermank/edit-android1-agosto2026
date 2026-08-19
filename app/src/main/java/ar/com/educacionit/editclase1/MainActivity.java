package ar.com.educacionit.editclase1;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

import ar.com.educacionit.editclase1.data.UserPreferences;

public class MainActivity extends AppCompatActivity implements View.OnClickListener,
        BookListAdapter.OnBookClickListener {

    private RecyclerView rvBooklist;
    private UserPreferences userPreferences;

    private List<Book> bookList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        Toolbar toolbar = findViewById(R.id.main_toolbar);
        setSupportActionBar(toolbar);
        ActionBar actionBar = getSupportActionBar();
        if (actionBar != null) {
            getSupportActionBar().setTitle("Inicio");
        }

        bookList = new ArrayList<>();
        populateBookList();

        rvBooklist = findViewById(R.id.main_rv_booklist);

        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false);
        rvBooklist.setLayoutManager(linearLayoutManager);

        BookListAdapter adapter = new BookListAdapter(bookList, this);
        rvBooklist.setAdapter(adapter);

        rvBooklist.addItemDecoration(new DividerItemDecoration(this, linearLayoutManager.getOrientation()));

        Intent intent = getIntent();
        String email = intent.getStringExtra(LoginConstants.EMAIL_KEY);
        Toast.makeText(this, email, Toast.LENGTH_SHORT).show();

        userPreferences = new UserPreferences(this);
    }

    @Override
    public void onClick(View view) {
        Toast.makeText(this, "Hola!", Toast.LENGTH_SHORT).show();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main_activity, menu);
        return super.onCreateOptionsMenu(menu);
    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == R.id.menu_main_profile) {
            navigateToProfileScreen();
        }
        if (item.getItemId() == R.id.menu_main_logout) {
            logout(); // Claude - Codex
        }
        return super.onOptionsItemSelected(item);
    }

    private void logout() {
        clearUserData();
        navigateToLoginScreen();
    }

    private void clearUserData() {
        userPreferences.deleteUser();
    }

    private void navigateToLoginScreen() {
        startActivity(new Intent(this, LoginActivity.class));
        finish();
    }

    private void navigateToProfileScreen() {
        startActivity(new Intent(this, ProfileActivity.class));
    }

    private void populateBookList() {
        for (int i = 0; i < 25; i++) {
            bookList.add(new Book("Título: " + i, "Autor: " + i));
        }
    }

    @Override
    public void onBookClicked(Book book) {
        Toast.makeText(this, book.getTitle(), Toast.LENGTH_SHORT).show();
    }
}