package com.mf.hotel.reservation.intf;


import java.io.IOException;

//API Service Interface
public interface ApiSvcI {

    String callPost(String jsonParam, String uuid) throws IOException;

}
