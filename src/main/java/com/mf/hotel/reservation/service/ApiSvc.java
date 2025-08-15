package com.mf.hotel.reservation.service;


import com.mf.hotel.reservation.YamlAppProperties;
import com.mf.hotel.reservation.auth.TokenInterceptor;
import com.mf.hotel.reservation.intf.ApiSvcI;
import okhttp3.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.IOException;

@Service
public class ApiSvc implements ApiSvcI {

    @Autowired
    private YamlAppProperties yamlAppProperties;

    @Override
    public String callPost(String jsonParam, String uuid) throws IOException{

        String responseString = null;

        RequestBody requestBody = RequestBody
                .create(MediaType.parse("application/json"),jsonParam);


        Request request = new Request.Builder()
                .url(yamlAppProperties.getReserveApi())
                .post(requestBody)
                .build();

        OkHttpClient client = new OkHttpClient.Builder()
                .addInterceptor(new TokenInterceptor(uuid))
                .build();

        try (Response response = client.newCall(request).execute()){
            System.out.println("http status code: "+response.code());

            if(response.code() == 200){
                responseString = response.body().string();
            }

             if(response.code() == 400){
                 responseString = "400 (Bad Request)";
             }

            if(response.code() == 404){
                responseString = "404 (Not Found)";
            }

            if(response.code() == 409){
                responseString = "409 (Conflict)";
            }

        }catch (IOException e){
            e.printStackTrace();
        }

        return responseString;
    }
}
