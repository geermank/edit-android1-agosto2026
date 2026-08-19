package ar.com.educacionit.editclase1.data;

import android.content.Context;
import android.content.SharedPreferences;

public class UserPreferences {

    private static final String PREFS_FILE_NAME = "UserPreferences.user_prefs_file_name";
    private static final String PREFS_USER_EMAIL = "UserPreferences.user_email";

    private SharedPreferences prefs;

    public UserPreferences(Context context) {
        prefs = context.getSharedPreferences(PREFS_FILE_NAME, Context.MODE_PRIVATE);
    }

    public String getUserEmail() {
        return prefs.getString(PREFS_USER_EMAIL, null);
    }

    public boolean isUserLoggedIn() {
        return getUserEmail() != null;
    }

    public void saveUser(String email) {
        prefs.edit().putString(PREFS_USER_EMAIL, email).apply();
    }

    public void deleteUser() {
        prefs.edit().clear().apply();
    }
}
