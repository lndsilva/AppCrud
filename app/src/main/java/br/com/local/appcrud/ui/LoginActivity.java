package br.com.local.appcrud.ui;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.android.volley.Request;
import com.android.volley.toolbox.StringRequest;

import java.util.HashMap;
import java.util.Map;

import br.com.local.appcrud.R;
import br.com.local.appcrud.network.VolleySingleton;

public class LoginActivity extends AppCompatActivity {

    EditText edtEmail, edtSenha;
    Button btnLogin;

    String URL_LOGIN = "http://10.0.2.2/api_android/auth/login.php";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.login_layout);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        edtEmail = findViewById(R.id.edtEmail);
        edtSenha = findViewById(R.id.edtSenha);
        btnLogin = findViewById(R.id.btnLogin);

        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                login();
            }
        });
    }

    private void login() {
        StringRequest request = new StringRequest(Request.Method.POST, URL_LOGIN,
                response -> {
                    if (response.contains("true")) {
                        Toast.makeText(this, "Login OK", Toast.LENGTH_SHORT).show();
                    } else {
                        Toast.makeText(this, "Erro no login", Toast.LENGTH_SHORT).show();
                    }
                },
                error -> Toast.makeText(this, error.toString(), Toast.LENGTH_SHORT).show()
        ) {
            @Override
            protected Map<String, String> getParams() {
                Map<String, String> params = new HashMap<>();
                params.put("email", edtEmail.getText().toString());
                params.put("senha", edtSenha.getText().toString());
                return params;
            }
        };

        VolleySingleton.getInstance(this).getRequestQueue().add(request);
    }
}