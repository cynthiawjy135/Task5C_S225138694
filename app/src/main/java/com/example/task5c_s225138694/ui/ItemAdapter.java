package com.example.task5c_s225138694.ui;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.task5c_s225138694.R;
import com.example.task5c_s225138694.data.Story;

import java.util.ArrayList;

public class ItemAdapter  extends RecyclerView.Adapter<ItemAdapter.ItemViewHolder>{

    ArrayList<Story> news;
    ArrayList<Story> newsBackUp;

    OnItemClickListener listener;
    public interface OnItemClickListener {
        void onClick(Story story);
    }

    public ItemAdapter(ArrayList<Story> listnews, OnItemClickListener listener) {
        this.news = listnews;
        this.newsBackUp = new ArrayList<Story>(listnews);
        this.listener = listener;
    }

    @NonNull
    @Override
    public ItemAdapter.ItemViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_story, parent, false);
        return new ItemViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ItemAdapter.ItemViewHolder holder, int position) {
        Story story = news.get(position);

        holder.title.setText(story.getTitle());
        holder.desc.setText(story.getDescription());

        int imageResId = holder.itemView.getContext().getResources()
                .getIdentifier(story.getImage(), "drawable", holder.itemView.getContext().getPackageName());

        holder.imgNews.setImageResource(imageResId);

        holder.itemView.setOnClickListener(v -> {
            listener.onClick(story);
        });
    }

    @Override
    public int getItemCount() {
        return news.size();
    }

    static class ItemViewHolder extends RecyclerView.ViewHolder {
        TextView title, desc;
        ImageView imgNews;
        public ItemViewHolder(@NonNull View itemView) {
            super(itemView);
            imgNews = itemView.findViewById(R.id.imgItem);
            title = itemView.findViewById(R.id.textViewItemTitle);
            desc = itemView.findViewById(R.id.textViewItemDesc);
        }
    }

    public void searchFilter(String words){
        news.clear();

        if(words.isEmpty()){
            news.addAll(newsBackUp);
        }
        else{
            String q = words.toLowerCase();

            for(Story story : newsBackUp) {
                if(story.getTitle().toLowerCase().contains(q)){
                    news.add(story);
                }
            }
        }

        notifyDataSetChanged();
    }
}
