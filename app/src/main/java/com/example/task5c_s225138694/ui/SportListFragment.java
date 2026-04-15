package com.example.task5c_s225138694.ui;

import static android.content.Context.MODE_PRIVATE;

import android.content.SharedPreferences;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ImageButton;
import android.widget.SearchView;
import android.widget.Toast;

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

public class SportListFragment extends Fragment {
    ItemAdapter adapterNews, adapterTop;

    SharedPreferences prefs;

    SearchView searchbar;

    ImageButton btnGoToBookmark;
    //DUMMY DATA OF TOP STORIES
    ArrayList<Story> topList = new ArrayList<Story>() {{
        add(new Story("Champions League Semi-Final Preview",
                "Top European clubs prepare for a high-stakes semi-final clash this week.",
                "Football", "football2"));
        add(new Story("Lakers Secure Playoff Spot",
                "A solid defensive performance ensures Lakers move into the NBA playoffs comfortably.",
                "Basketball", "basketball2"));
        add(new Story("VAR Controversy Sparks Debate",
                "Controversial VAR decision changes outcome of a major football match.",
                "Football", "football5"));
        add(new Story("Rookie Player Shines in Debut Game",
                "An impressive debut performance surprises fans and analysts alike.",
                "Basketball", "basketball5"));
        add(new Story("Final Seconds Three-Pointer Wins Game",
                "A buzzer-beater three-pointer seals an unforgettable victory.",
                "Basketball", "basketball7"));
    }};

    //DUMMY DATA OF THE NEWS
    ArrayList<Story> newsList = new ArrayList<Story>() {{
        add(new Story("Premier League Thriller Ends 3-3 Draw",
                "A dramatic match between top English clubs ended in a thrilling draw after a last-minute equalizer.",
                "Football", "football1"));

        add(new Story("NBA Finals Game 7 Breaks Records",
                "An intense showdown in Game 7 delivered record-breaking viewership and unforgettable performances.",
                "Basketball", "basketball1"));

        add(new Story("India Dominates Test Series Opener",
                "Strong batting performance puts India ahead in the first Test match of the series.",
                "Cricket", "cricket1"));

        add(new Story("Champions League Semi-Final Preview",
                "Top European clubs prepare for a high-stakes semi-final clash this week.",
                "Football", "football2"));

        add(new Story("Lakers Secure Playoff Spot",
                "A solid defensive performance ensures Lakers move into the NBA playoffs comfortably.",
                "Basketball", "basketball2"));

        add(new Story("Australia Wins T20 Series 2-1",
                "Australia clinches the T20 series after a dominant final match performance.",
                "Cricket", "cricket2"));

        add(new Story("Transfer Window: Big Moves Expected",
                "Top football clubs are preparing major transfers ahead of the summer window.",
                "Football", "football3"));

        add(new Story("Rising Star Leads Team to Victory",
                "A young player shines with a match-winning performance in a close encounter.",
                "Basketball", "basketball3"));

        add(new Story("England vs Pakistan ODI Highlights",
                "A high-scoring ODI match kept fans entertained until the final over.",
                "Cricket", "cricket3"));

        add(new Story("Top Scorer Injured Before Derby",
                "Key striker ruled out after injury ahead of a crucial derby match.",
                "Football", "football4"));

        add(new Story("Historic NBA Comeback Win",
                "A 20-point deficit overturned in one of the season’s most dramatic games.",
                "Basketball", "basketball4"));

        add(new Story("Virat Kohli Scores Match Winning Century",
                "A masterful century secures victory in a high-pressure chase.",
                "Cricket", "cricket4"));

        add(new Story("VAR Controversy Sparks Debate",
                "Controversial VAR decision changes outcome of a major football match.",
                "Football", "football5"));

        add(new Story("Rookie Player Shines in Debut Game",
                "An impressive debut performance surprises fans and analysts alike.",
                "Basketball", "basketball5"));

        add(new Story("Fastest Fifty in T20 History",
                "A record-breaking innings lights up the stadium in a T20 clash.",
                "Cricket", "cricket5"));

        add(new Story("Local Derby Ends in Penalty Shootout",
                "Fans witness a tense finish decided by penalties after extra time.",
                "Football", "football6"));

        add(new Story("NBA Trade Rumors Heat Up",
                "Multiple teams are negotiating blockbuster trades before deadline day.",
                "Basketball", "basketball6"));

        add(new Story("Spin Bowler Destroys Batting Lineup",
                "A stunning bowling spell secures a dominant win in Test cricket.",
                "Cricket", "cricket6"));

        add(new Story("Golden Boot Race Tightens",
                "Top scorers are now separated by just one goal in the league race.",
                "Football", "football7"));

        add(new Story("Final Seconds Three-Pointer Wins Game",
                "A buzzer-beater three-pointer seals an unforgettable victory.",
                "Basketball", "basketball7"));
    }};

    ArrayList<Story> bookmarkStories;
    ArrayList<Story> fullNewsList = new ArrayList<Story>(newsList);

    public SportListFragment() {super(R.layout.sport_list_fragment);}

    @Override
    public void onResume() {
        super.onResume();

        // Clear search UI
        searchbar.setQuery("", false);
        searchbar.clearFocus();

        // Reset Array list
        fullNewsList.clear();
        fullNewsList.addAll(newsList);

        // 3. Refresh adapter
        adapterNews.notifyDataSetChanged();
    }
    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        prefs = getContext().getSharedPreferences("bookmarked", MODE_PRIVATE);
        String json = prefs.getString("bookmarked_list",null);

        if(json != null){
            Gson gson = new Gson();
            Type type = new TypeToken<ArrayList<Story>>(){}.getType();
            bookmarkStories = gson.fromJson(json, type);
        }

        btnGoToBookmark = view.findViewById(R.id.btnGoToBookmark);
        btnGoToBookmark.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Bundle bundle = new Bundle();
                bundle.putParcelableArrayList("related_news",newsList);
                NavController navController = Navigation.findNavController(requireView());

                navController.navigate(R.id.action_sportListFragment_to_BookmarkFragment, bundle);
            }});

        // 1. Get RecycleViewer from XML by id
        RecyclerView recyclerViewNews = view.findViewById(R.id.recyclerViewNews);
        RecyclerView recyclerViewTop = view.findViewById(R.id.recyclerViewTopStories);

        // 2. Set the event list vertically
        recyclerViewNews.setLayoutManager(new GridLayoutManager(getContext(), 2));

        recyclerViewTop.setLayoutManager(
                new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false)
        );

        // 3. initialize adapter and send parameter in bundle
        adapterNews = new ItemAdapter(fullNewsList, story -> {

            Bundle bundle = new Bundle();
            bundle.putString("title", story.getTitle());
            bundle.putString("desc", story.getDescription());
            bundle.putString("image", story.getImage());
            bundle.putParcelableArrayList("related_news",newsList);

            NavController navController = Navigation.findNavController(requireView());

            navController.navigate(R.id.action_sportListFragment_to_detailSportFragment, bundle);
        });

        adapterTop = new ItemAdapter(topList, story -> {
            Bundle bundle = new Bundle();
            bundle.putString("title", story.getTitle());
            bundle.putString("desc", story.getDescription());
            bundle.putString("image", story.getImage());
            bundle.putString("category", story.getCategory());
            bundle.putParcelableArrayList("related_news",newsList);

            NavController navController = Navigation.findNavController(requireView());

            navController.navigate(R.id.action_sportListFragment_to_detailSportFragment, bundle);
        });

        recyclerViewNews.setAdapter(adapterNews);
        recyclerViewTop.setAdapter(adapterTop);

        searchbar = view.findViewById(R.id.searchView);
        searchbar.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                adapterNews.searchFilter(query);

                /*
                if (contained == false) {
                    Toast.makeText(view.getContext(), "No found", Toast.LENGTH_LONG).show();
                }*/
                return false;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                adapterNews.searchFilter(newText);
                /*
                if (contained == false) {
                    Toast.makeText(view.getContext(), "No found", Toast.LENGTH_LONG).show();
                }*/
                return false;
            }
        });
    }
}
