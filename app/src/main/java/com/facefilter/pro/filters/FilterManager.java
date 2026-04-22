package com.facefilter.pro.filters;

import com.facefilter.pro.model.FilterItem;
import java.util.ArrayList;
import java.util.List;

public class FilterManager {

    private static FilterManager instance;
    private final List<FilterItem> filters;
    private FilterType currentFilter = FilterType.NONE;

    private FilterManager() {
        filters = new ArrayList<>();
        initFilters();
    }

    public static synchronized FilterManager getInstance() {
        if (instance == null) {
            instance = new FilterManager();
        }
        return instance;
    }

    private void initFilters() {
        filters.add(new FilterItem("No Filter", "❌", FilterType.NONE));
        filters.add(new FilterItem("Big Eyes", "👀", FilterType.BIG_EYES));
        filters.add(new FilterItem("Big Mouth", "👄", FilterType.BIG_MOUTH));
        filters.add(new FilterItem("Big Teeth", "🦷", FilterType.BIG_TEETH));
        filters.add(new FilterItem("Frog", "🐸", FilterType.FROG_FACE));
        filters.add(new FilterItem("Dog", "🐶", FilterType.DOG_FACE));
        filters.add(new FilterItem("Cat", "🐱", FilterType.CAT_FACE));
        filters.add(new FilterItem("Crown", "👑", FilterType.CROWN));
        filters.add(new FilterItem("Glasses", "😎", FilterType.SUNGLASSES));
        filters.add(new FilterItem("Heart", "😍", FilterType.HEART_EYES));
        filters.add(new FilterItem("Alien", "👽", FilterType.ALIEN_FACE));
        filters.add(new FilterItem("Clown", "🤡", FilterType.CLOWN_NOSE));
        filters.add(new FilterItem("Devil", "😈", FilterType.DEVIL_HORNS));
        filters.add(new FilterItem("Angel", "😇", FilterType.ANGEL_HALO));
        filters.add(new FilterItem("Beauty", "✨", FilterType.BEAUTY_FACE));
        filters.add(new FilterItem("Slim", "💎", FilterType.SLIM_FACE));
    }

    public List<FilterItem> getFilters() { return filters; }

    public FilterType getCurrentFilter() { return currentFilter; }

    public void setCurrentFilter(FilterType type) {
        currentFilter = type;
        for (FilterItem item : filters) {
            item.setSelected(item.getFilterType() == type);
        }
    }
}