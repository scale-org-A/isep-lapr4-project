package shodrone.base.show_generation.application;

import java.util.List;

public class GenerateShowController {

    private final GenerateShowService service;

    public GenerateShowController(){
        this.service=new GenerateShowService();
    }

    public boolean generateShow(List<String> filePath){
        return service.generateShow(filePath);
    }

}
