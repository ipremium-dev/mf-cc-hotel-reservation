package com.mf.hotel.reservation;

import com.google.gson.Gson;
import com.mf.hotel.reservation.intf.ApiSvcI;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class CliRunner implements CommandLineRunner {

    @Autowired
    ApiSvcI apiSvc;

    @Override
    public void run(String... args) throws Exception {
        if(args.length < 2){
            System.out.println("Unable to proceed");
            System.exit(0);
        }

        String strUUID = args[0].trim();
        String jsonParam = args[1].trim();

        String responseString = apiSvc.callPost(jsonParam,strUUID);

        System.out.println(responseString);

    }
}
