package com.example.task5c_s225138694.data;

import android.os.Parcel;
import android.os.Parcelable;

import androidx.annotation.NonNull;

import java.io.Serializable;

public class Story implements Parcelable {
    String title;
    String desc;
    String category;
    String imagesrc;

    public Story(String title, String desc, String cat, String imagesrc) {
        this.title = title;
        this.desc = desc;
        this.category = cat;
        this.imagesrc = imagesrc;
    }

    protected Story(Parcel in) {
        title = in.readString();
        desc = in.readString();
        category = in.readString();
        imagesrc = in.readString();
    }

    public static final Creator<Story> CREATOR = new Creator<Story>() {
        @Override
        public Story createFromParcel(Parcel in) {
            return new Story(in);
        }

        @Override
        public Story[] newArray(int size) {
            return new Story[size];
        }
    };

    public String getTitle() { return title; }
    public String getDescription() { return desc; }
    public String getImage() { return imagesrc; }
    public String getCategory() { return category; }


    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(@NonNull Parcel parcel, int i) {
        parcel.writeString(title);
        parcel.writeString(desc);
        parcel.writeString(category);
        parcel.writeString(imagesrc);
    }
}
