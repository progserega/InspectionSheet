package ru.drsk.progserega.inspectionsheet;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;

import ru.drsk.progserega.inspectionsheet.entities.Substation;
import ru.drsk.progserega.inspectionsheet.entities.inspections.IStationInspection;
import ru.drsk.progserega.inspectionsheet.services.EquipmentService;
import ru.drsk.progserega.inspectionsheet.services.IStationInspectionService;
import ru.drsk.progserega.inspectionsheet.services.StationInspectionFactory;
import ru.drsk.progserega.inspectionsheet.storages.stub.StationDeffectsTypesStorageStub;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertSame;
import static org.mockito.Mockito.when;

@RunWith(MockitoJUnitRunner.class)
public class StationInspectionFactoryTest {

    @Mock
    EquipmentService equipmentService;

    @Mock
    IStationInspectionService stationInspectionService;

    @Test
    public void New_StationInspection_Should_Have_StationInspectionItems() {

        StationInspectionFactory inspectionFactory = new StationInspectionFactory(equipmentService, stationInspectionService);
        Substation substation = new Substation(1, 1, "Name", null, 0, 0, 0);
        when(equipmentService.getSubstationById(substation.getUniqId())).thenReturn(substation);
        when(stationInspectionService.getStationInspectionItems(substation))
                .thenReturn(new StationDeffectsTypesStorageStub().getDeffectTypes(substation.getType()));

        IStationInspection stationInspection = inspectionFactory.build(substation);
        assertSame(substation, stationInspection.getStation());
        assertFalse(stationInspection.getStationInspectionItems().isEmpty());
    }
}
