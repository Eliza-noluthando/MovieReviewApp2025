<?xml version="1.0" encoding="utf-8"?>
<ScrollView xmlns:android="http://schemas.android.com/apk/res/android"
android:padding="12dp"
android:layout_width="match_parent"
android:layout_height="wrap_content">

<LinearLayout
android:orientation="vertical"
android:layout_width="match_parent"
android:layout_height="wrap_content">

<EditText
android:id="@+id/inputTitle"
android:layout_width="match_parent"
android:layout_height="wrap_content"
android:hint="Title" />

<EditText
android:id="@+id/inputDirector"
android:layout_width="match_parent"
android:layout_height="wrap_content"
android:hint="Director" />

<EditText
android:id="@+id/inputRating"
android:layout_width="match_parent"
android:layout_height="wrap_content"
android:hint="Rating (1-5)"
android:inputType="number" />

<EditText
android:id="@+id/inputComment"
android:layout_width="match_parent"
android:layout_height="wrap_content"
android:hint="Comment (optional)" />
</LinearLayout>
</ScrollView>