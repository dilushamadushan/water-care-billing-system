package com.wcb.models;

import com.wcb.view.ViewsFactory;

public class ViewsModel {
    private static ViewsModel viewsModel;
    private final ViewsFactory viewsFactory;

    private ViewsModel() {
        this.viewsFactory = new ViewsFactory();
    }

    public static synchronized ViewsModel getInstance() {
        if (viewsModel == null) {
            viewsModel = new ViewsModel();
        }
        return viewsModel;
    }

    public ViewsFactory getViewsFactory() {
        return viewsFactory;
    }
}
