package com.facefilter.pro.model;

import com.facefilter.pro.filters.FilterType;

public class FilterItem {
    private final String name;
    private final String emoji;
    private final FilterType filterType;
    private boolean isSelected;

    public FilterItem(String name, String emoji, FilterType filterType) {
        this.name = name;
        this.emoji = emoji;
        this.filterType = filterType;
        this.isSelected = false;
    }

    public String getName() { return name; }
    public String getEmoji() { return emoji; }
    public FilterType getFilterType() { return filterType; }
    public boolean isSelected() { return isSelected; }
    public void setSelected(boolean selected) { isSelected = selected; }
}