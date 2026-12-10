package com.marvellous.WithoutDependency;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Laptop
{
    //Composition
    public HardDisk hobj;
    public RAM robj;

    //Constructor
    public Laptop()
    {
        this.hobj = new HardDisk();
        this.robj = new RAM();
    }

    @GetMapping("Laptop")
    public String GetLaptop()
    {
        return "Laptop Caontains "+hobj.GetHardDisk()+" and "+robj.GetRAM();
    }
}
