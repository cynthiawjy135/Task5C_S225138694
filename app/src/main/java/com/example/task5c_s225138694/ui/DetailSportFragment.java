package com.example.task5c_s225138694.ui;

import static android.content.Context.MODE_PRIVATE;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.NavController;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.task5c_s225138694.R;
import com.example.task5c_s225138694.data.Story;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

import kotlinx.serialization.internal.ObjectSerializer;

public class DetailSportFragment extends Fragment {

    SharedPreferences prefs;

    public DetailSportFragment() {
        super(R.layout.detail_sport_fragment);

    }

    ImageButton btnBack, btnBookmark;
    TextView txtViewTitle, txtViewDesc;
    ImageView imgItem;

    ItemAdapter adapterRelatedNews;

    ArrayList<Story> bookmarkedNews;

    String title;
    String desc;
    String cat;
    String imageName;

    public void checkBookmark(String title){
        //CHECK IF CURRENT STORY IS BOOKMARKED OR NOT
        Gson gsoncheck = new Gson();
        String jsoncheck = prefs.getString("bookmarked_list", null);
        Type type = new TypeToken<ArrayList<Story>>(){}.getType();

        boolean isExist = false;
        if (jsoncheck != null) {
            bookmarkedNews = gsoncheck.fromJson(jsoncheck, type);

            for (Story s : bookmarkedNews) {
                if(s.getTitle().equals(title)){
                    isExist = true;
                    break;
                }
            }

            if(isExist){
                btnBookmark.setEnabled(false);
                btnBookmark.setImageResource(R.drawable.baseline_bookmark_added_24);
            }else{
                btnBookmark.setEnabled(true);
                btnBookmark.setImageResource(R.drawable.baseline_bookmark_border_24);
            }
        } else {
            bookmarkedNews = new ArrayList<>();
        }
        //----------------------------
    }
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        //Shared Preferences
        prefs = getContext().getSharedPreferences("bookmarked", MODE_PRIVATE);

        btnBack = view.findViewById(R.id.btnBack);
        btnBookmark = view.findViewById(R.id.btnBookmark);
        txtViewTitle = view.findViewById(R.id.textViewDetailTitle);
        txtViewDesc = view.findViewById(R.id.textViewDetailDesc);
        imgItem = view.findViewById(R.id.imageViewNews);

        Bundle bundle = getArguments();
        title = bundle.getString("title");
        desc = bundle.getString("desc");
        cat = bundle.getString("category");
        imageName = bundle.getString("image");
        ArrayList<Story> relatedNews = bundle.getParcelableArrayList("related_news");

        int imgresID = getResources().getIdentifier(imageName, "drawable", requireContext().getPackageName());
        imgItem.setImageResource(imgresID);

        txtViewTitle.setText(title);
        txtViewDesc.setText(desc);

       checkBookmark(title);

        // 1. Get RecycleViewer from XML by id
        RecyclerView recyclerViewRelatedNews = view.findViewById(R.id.recyclerViewRelated);

        // 2. Set the event list vertically
        recyclerViewRelatedNews.setLayoutManager(new LinearLayoutManager(getContext()));

        // 3. initialize adapter and send parameter in bundle
        adapterRelatedNews = new ItemAdapter(relatedNews, story -> {
            int newimgresID = getResources().getIdentifier(story.getImage(), "drawable", requireContext().getPackageName());
            imgItem.setImageResource(newimgresID);

            txtViewTitle.setText(story.getTitle());
            txtViewDesc.setText(story.getDescription());

            title = story.getTitle();
            desc = story.getDescription();
            cat = story.getCategory();
            imageName = story.getImage();

            checkBookmark(story.getTitle());
        });

        recyclerViewRelatedNews.setAdapter(adapterRelatedNews);

        btnBack.setOnClickListener(v ->
                requireActivity().getSupportFragmentManager().popBackStack());

        btnBookmark.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Story newBookmarkedStory = new Story(title, desc, cat, imageName);

                Gson gson = new Gson();
                String json = prefs.getString("bookmarked_list", null);
                Type type = new TypeToken<ArrayList<Story>>(){}.getType();

                boolean exist = false;
                if (json != null) {
                    bookmarkedNews = gson.fromJson(json, type);

                    for (Story s : bookmarkedNews) {
                        if(s.getTitle() == title){
                            exist = true;
                            break;
                        }
                    }
                } else {
                    bookmarkedNews = new ArrayList<>();
                }

                if(!exist){
                    SharedPreferences.Editor editor = prefs.edit();
                    bookmarkedNews.add(newBookmarkedStory);
                    //using Gson helper to convert the array to Json and saved in the sharedprefs
                    String newjson = gson.toJson(bookmarkedNews);
                    editor.putString("bookmarked_list", newjson);
                    editor.apply();
                }

                btnBookmark.setEnabled(false);
                btnBookmark.setImageResource(R.drawable.baseline_bookmark_added_24);
            }});
    }

}
