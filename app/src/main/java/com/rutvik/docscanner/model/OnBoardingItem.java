package com.rutvik.docscanner.model;

import androidx.annotation.DrawableRes;

public class OnBoardingItem {
    @DrawableRes
    private final int imageRes;
    private final String title;
    private final String description;

    public OnBoardingItem(@DrawableRes int imageRes, String title, String description) {
        this.imageRes = imageRes;
        this.title = title;
        this.description = description;
    }

    @DrawableRes
    public int getImageRes() {
        return imageRes;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

}
