package ar.com.educacionit.editclase1;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class BookListAdapter extends RecyclerView.Adapter<BookListAdapter.BookViewHolder> {

    public interface OnBookClickListener {
        void onBookClicked(Book book);
    }

    private final List<Book> bookList;
    private final OnBookClickListener listener;

    public BookListAdapter(List<Book> bookList, OnBookClickListener listener) {
        this.bookList = bookList;
        this.listener = listener;
    }

    @NonNull
    @Override
    public BookViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater
                .from(parent.getContext())
                .inflate(R.layout.layout_book_list_item, parent, false);
        return new BookViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull BookViewHolder holder, int position) {
        Book book = bookList.get(position);
        holder.bind(book);
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                int holderPosition = holder.getBindingAdapterPosition();
                listener.onBookClicked(bookList.get(holderPosition));
            }
        });
    }

    @Override
    public int getItemCount() {
        return bookList.size();
    }

    public static class BookViewHolder extends RecyclerView.ViewHolder {

        private final TextView bookTitle;
        private final TextView bookAuthor;

        public BookViewHolder(@NonNull View itemView) {
            super(itemView);
            bookTitle = itemView.findViewById(R.id.tv_book_title);
            bookAuthor = itemView.findViewById(R.id.tv_book_author);
        }

        public void bind(Book b) {
            bookTitle.setText(b.getTitle());
            bookAuthor.setText(b.getAuthor());
        }
    }
}
