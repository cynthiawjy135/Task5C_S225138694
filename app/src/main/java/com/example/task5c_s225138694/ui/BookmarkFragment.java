package com.example.task5c_s225138694.ui;

import static android.content.Context.MODE_PRIVATE;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.task5c_s225138694.R;
import com.example.task5c_s225138694.data.Story;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.ArrayList;

public class BookmarkFragment extends Fragment {

    ImageButton btnBack;
    SharedPreferences prefs;
    ItemAdapter adapterBookmarkedNews;

    public BookmarkFragment() {
        super(R.layout.bookmark_fragment);

    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        ArrayList<Story> bookmarkedNews = new ArrayList<Story>();

        Bundle bundle = getArguments();
        ArrayList<Story> relatedNews = bundle.getParcelableArrayList("related_news");

        btnBack = view.findViewById(R.id.btnBackFromBookmark);

        btnBack.setOnClickListener(v ->
                requireActivity().getSupportFragmentManager().popBackStack());

        //Shared Preferences
        prefs = getContext().getSharedPreferences("bookmarked", MODE_PRIVATE);

        //CHECK IF CURRENT STORY IS BOOKMARKED OR NOT
        Gson gsoncheck = new Gson();
        String jsoncheck = prefs.getString("bookmarked_list", null);
        Type type = new TypeToken<ArrayList<Story>>(){}.getType();

        if (jsoncheck != null) {
            bookmarkedNews = gsoncheck.fromJson(jsoncheck, type);
        }

        // 1. Get RecycleViewer from XML by id
        RecyclerView recyclerViewBookmarkedNews = view.findViewById(R.id.recyclerViewBookmark);

        // 2. Set the event list vertically
        recyclerViewBookmarkedNews.setLayoutManager(new LinearLayoutManager(getContext()));

        // 3. initialize adapter and send parameter in bundle
        adapterBookmarkedNews = new ItemAdapter(bookmarkedNews, story -> {
            Bundle b = new Bundle();
            b.putString("title", story.getTitle());
            b.putString("desc", story.getDescription());
            b.putString("image", story.getImage());
            b.putParcelableArrayList("related_news",relatedNews);

            NavController navController = Navigation.findNavController(requireView());

            navController.navigate(R.id.action_bookmarkFragment_to_detailSportFragment, b);
        });

        recyclerViewBookmarkedNews.setAdapter(adapterBookmarkedNews);

    }
}
