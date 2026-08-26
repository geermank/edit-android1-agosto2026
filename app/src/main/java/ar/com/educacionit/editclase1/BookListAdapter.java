package ar.com.educacionit.editclase1;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class BookListAdapter extends RecyclerView.Adapter<BookListAdapter.MainListViewHolder> {

    public enum Filter {
        NONE,
        FAVORITE;
    }

    public interface OnBookListener {
        void onBookClicked(Book book);
        void onBookDelete(Book book);
        void onBookFiltered(Filter filter);
    }

    private static final int BOOK_ITEM_TYPE = 100;
    private static final int FILTERS_ITEM_TYPE = 101;

    private final List<Book> backupList;
    private final List<Book> bookList;
    private final OnBookListener listener;

    public BookListAdapter(List<Book> bookList, OnBookListener listener) {
        this.bookList = bookList;
        this.backupList = new ArrayList<>(bookList);
        this.listener = listener;
    }

    public void deleteBook(Book book) {
        int indexOfBookToDelete = bookList.indexOf(book);
        if (indexOfBookToDelete < 0) {
            return;
        }
        bookList.remove(indexOfBookToDelete);
        backupList.remove(book);
        notifyItemRemoved(indexOfBookToDelete);
    }

    public int addBook(Book book) {
        backupList.add(book);
        // recycler view -> recycler view anidados
        if (book.isFavorite() && appliedFilter == Filter.FAVORITE) {
            int indexOfNewBook = bookList.size();
            bookList.add(book);
            notifyItemInserted(indexOfNewBook);
            return indexOfNewBook;
        }
        return -1;
    }

    public void replaceBooks(List<Book> books) {
        backupList.clear();
        bookList.clear();
        backupList.addAll(books);
        bookList.addAll(books);
        notifyDataSetChanged();
    }

    private Filter appliedFilter = Filter.NONE;

    public void filter(Filter filter) {
        if (filter == appliedFilter) {
            return;
        }
        if (filter == Filter.NONE) {
            // bookList -> 13 libros, es decir solo aquellos que marqué como favoritos
            bookList.clear();
            bookList.addAll(backupList);
        } else if (filter == Filter.FAVORITE) {
            bookList.clear();
            for (Book b : backupList) {
                if (b.isFavorite()) {
                    bookList.add(b);
                }
            }
            // backupList -> 25 libros
            // bookList -> 13 libros, es decir solo aquellos que marqué como favoritos
        }
        appliedFilter = filter;
        notifyDataSetChanged();
    }

    @Override
    public int getItemViewType(int position) {
        if (position == 0) {
            return FILTERS_ITEM_TYPE;
        } else {
            return BOOK_ITEM_TYPE;
        }
    }

    @NonNull
    @Override
    public BookListAdapter.MainListViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        if (viewType == FILTERS_ITEM_TYPE) {
            View filtersView = LayoutInflater
                    .from(parent.getContext())
                    .inflate(R.layout.layout_book_list_filter, parent, false);
            return new FiltersViewHolder(filtersView);
        }
        View view = LayoutInflater
                .from(parent.getContext())
                .inflate(R.layout.layout_book_list_item, parent, false);
        return new BookViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull BookListAdapter.MainListViewHolder holder, int position) {
        if (holder instanceof FiltersViewHolder) {
            holder.bind(null, listener);
        }
        if (holder instanceof BookViewHolder) {
            holder.bind(bookList.get(position - 1), listener);
        }
    }

    @Override
    public int getItemCount() {
        return bookList.size() + 1;
    }

    public abstract static class MainListViewHolder extends RecyclerView.ViewHolder {
        public MainListViewHolder(@NonNull View itemView) {
            super(itemView);
        }
        public abstract void bind(Book b, OnBookListener listener);
    }

    public static class BookViewHolder extends MainListViewHolder {

        private final TextView bookTitle;
        private final TextView bookAuthor;
        private final Button btnDeleteBook;

        public BookViewHolder(@NonNull View itemView) {
            super(itemView);
            bookTitle = itemView.findViewById(R.id.tv_book_title);
            bookAuthor = itemView.findViewById(R.id.tv_book_author);
            btnDeleteBook = itemView.findViewById(R.id.btn_delete_book);
        }

        @Override
        public void bind(Book b, OnBookListener listener) {
            bookTitle.setText(b.getTitle());
            bookAuthor.setText(b.getAuthor());
            btnDeleteBook.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    listener.onBookDelete(b);
                }
            });
            itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    listener.onBookClicked(b);
                }
            });
        }
    }

    public static class FiltersViewHolder extends MainListViewHolder {

        private final Button btnFilterFavorites, btnClearFilters;

        public FiltersViewHolder(@NonNull View itemView) {
            super(itemView);
            btnFilterFavorites = itemView.findViewById(R.id.btn_filter_favorite);
            btnClearFilters = itemView.findViewById(R.id.btn_clear_filter);
        }

        @Override
        public void bind(Book b, OnBookListener listener) {
            btnFilterFavorites.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    listener.onBookFiltered(Filter.FAVORITE);
                }
            });
            btnClearFilters.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    listener.onBookFiltered(Filter.NONE);
                }
            });
        }
    }
}
