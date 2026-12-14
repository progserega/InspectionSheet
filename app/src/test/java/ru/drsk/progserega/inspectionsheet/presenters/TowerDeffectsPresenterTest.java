package ru.drsk.progserega.inspectionsheet.presenters;


import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;


import ru.drsk.progserega.inspectionsheet.InspectionSheetApplication;
import ru.drsk.progserega.inspectionsheet.ui.interfaces.TowerDeffectsContract;
import ru.drsk.progserega.inspectionsheet.ui.presenters.TowerDefectsPresenter;

import static org.mockito.ArgumentMatchers.argThat;
import static org.mockito.Mockito.verify;

@RunWith(MockitoJUnitRunner.class)
public class TowerDeffectsPresenterTest {


    @Mock
    TowerDeffectsContract.View view;

    @Mock
    InspectionSheetApplication application;

    @Test
    public void testPresenter() {

        TowerDefectsPresenter presenter = new TowerDefectsPresenter(view, application);

        presenter.onAddDeffectBtnPress();
        verify(view).showSelectDeffectDialog(argThat(types -> types != null && !types.isEmpty()));
    }
}
