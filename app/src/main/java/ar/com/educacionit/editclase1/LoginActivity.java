package ar.com.educacionit.editclase1;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class LoginActivity extends AppCompatActivity {

    private EditText etEmail, etPassword;
    private Button btnLogin;
    private TextView tvTermsAndConditions;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        tvTermsAndConditions = findViewById(R.id.terms_and_conditions);
        tvTermsAndConditions.setOnClickListener(view -> {
            navigateToTermsAndConditions();
        });

        etEmail = findViewById(R.id.login_email);
        etPassword = findViewById(R.id.login_password);

        btnLogin = findViewById(R.id.btn_login);
        btnLogin.setOnClickListener(view -> login());

        SharedPreferences loginPreferences = getSharedPreferences("login_preferences", MODE_PRIVATE);

    }

    private void navigateToTermsAndConditions() {
        startActivity(new Intent(this, TermsAndConditionsActivity.class));
    }

    private void login() {
        String email = etEmail.getText().toString();
        String password = etPassword.getText().toString();

        if (email.isEmpty()) {
            Toast.makeText(this, "Completá el correo!", Toast.LENGTH_SHORT).show();
            return;
        }

        if (password.isEmpty()) {
            Toast.makeText(this, "Completá la contraseña!", Toast.LENGTH_SHORT).show();
            return;
        }

        navigateToMainActivity(email);
    }

    private void navigateToMainActivity(String email) {
        Intent mainActivityIntent = new Intent(this, MainActivity.class);
        mainActivityIntent.putExtra("id_edad", 32);
        mainActivityIntent.putExtra(LoginConstants.EMAIL_KEY, email);
        startActivity(mainActivityIntent);
        finish();
    }
}