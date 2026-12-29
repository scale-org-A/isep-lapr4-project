package shodrone.base.maintenancetype.dto;

import shodrone.base.maintenancetype.domain.MaintenanceType;

import java.util.ArrayList;
import java.util.List;

public class MaintenanceTypeMapper {

    public List<MaintenanceTypeDTO> toDTOList(List<MaintenanceType> maintenanceTypeList){
        List<MaintenanceTypeDTO> maintenanceTypeDTOList=new ArrayList<>();

        for(MaintenanceType maintenanceType : maintenanceTypeList){
            maintenanceTypeDTOList.add(toDTO(maintenanceType));
        }

        return maintenanceTypeDTOList;
    }

    public MaintenanceTypeDTO toDTO(MaintenanceType maintenanceType){
        return new MaintenanceTypeDTO(maintenanceType.getMaintenanceTypeName().toString(),
                maintenanceType.getMaintenanceTypeDescription().toString(),
                maintenanceType.getResetUsageTime().isResetUsageTime());
    }

    public String getMaintenanceTypeName(MaintenanceTypeDTO maintenanceTypeDTO){
        return maintenanceTypeDTO.maintenanceTypeName();
    }

    public String getMaintenanceTypeDescription(MaintenanceTypeDTO maintenanceTypeDTO){
        return maintenanceTypeDTO.maintenanceTypeDescription();
    }

    public boolean getMaintenanceTypeUsage(MaintenanceTypeDTO maintenanceTypeDTO){
        return maintenanceTypeDTO.resetUsageTime();
    }
}
