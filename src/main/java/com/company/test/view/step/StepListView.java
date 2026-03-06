package com.company.test.view.step;

import com.company.test.entity.Step;
import com.company.test.view.main.MainView;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.router.Route;
import io.jmix.flowui.model.CollectionLoader;
import com.vaadin.flow.component.ClickEvent;
import io.jmix.flowui.view.*;

@Route(value = "steps", layout = MainView.class)
@ViewController(id = "Step.list")
@ViewDescriptor(path = "step-list-view.xml")
@LookupComponent("stepsDataGrid")
@DialogMode(width = "64em")
public class StepListView extends StandardListView<Step> {

    @ViewComponent
    private TextField searchField;

    @ViewComponent
    private CollectionLoader<Step> stepsDl;


    @Subscribe
    public void onInit(InitEvent event) {
        stepsDl.setParameter("name", "");
        stepsDl.load();
    }

    @Subscribe("searchBtn")
    public void onSearchBtnClick(ClickEvent<Button> event) {
        String key = searchField.getValue();
        stepsDl.setParameter("name", key);
        stepsDl.load();
    }
}