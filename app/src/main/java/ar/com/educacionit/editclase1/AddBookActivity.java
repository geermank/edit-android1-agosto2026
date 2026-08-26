package ar.com.educacionit.editclase1;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import ar.com.educacionit.editclase1.data.BooksDataStore;

public class AddBookActivity extends AppCompatActivity {

    private EditText etTitle, etAuthor;
    private CheckBox cbMarkAsFavorite;
    private Button btnCreateBook;

    private BooksDataStore store;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add_book);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        store = BooksDataStore.getInstance();

        etTitle = findViewById(R.id.et_book_title);
        etAuthor = findViewById(R.id.et_book_author);
        cbMarkAsFavorite = findViewById(R.id.cb_mark_as_favorite);
        btnCreateBook = findViewById(R.id.btn_create_book);

        btnCreateBook.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                createBook();
            }
        });
    }

    private void createBook() {
        String bookTitle = etTitle.getText().toString();
        String bookAuthor = etAuthor.getText().toString();
        boolean isMarkedAsFavorite = cbMarkAsFavorite.isChecked();

        if (bookTitle.isEmpty() || bookAuthor.isEmpty()) {
            Toast.makeText(this, "Completá el formulario", Toast.LENGTH_SHORT).show();
            return;
        }

        Book b = new Book(bookTitle, bookAuthor, isMarkedAsFavorite);
        store.addBook(b);

        Intent resultData = new Intent();
        resultData.putExtra("book_title", bookTitle);
        setResult(RESULT_OK, resultData);

        finish();
    }
}