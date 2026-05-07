package com.omrbranch.postmanbasicauthlogin;

import com.omrbranch.baseclass.BaseClass;
import com.omrbranch.pojo.postmanbasicauthlogin.PostmanBasic_Output_Pojo;

import io.restassured.response.Response;

public class Login extends BaseClass {
	public  void postmanBasicAuthLogin () {
	initRestAssured();
    addHeader("accept", "application/json");
    addBasicAuth("Nithishclin012@gmail.com", "Nithish@123");
    Response response = sendRequest("POST", "https://omrbranch.com/api/postmanBasicAuthLogin");

    int statusCode = getStatusCode(response);
    System.out.println(statusCode);

    String responseBody = getResponseBody(response);
    System.out.println(responseBody);

    // Retrive
    PostmanBasic_Output_Pojo postmanBasicAuthLogin_Output_Pojo = response
        .as(PostmanBasic_Output_Pojo.class);

    String first_name = postmanBasicAuthLogin_Output_Pojo.getData().getFirst_name();
    System.out.println(first_name);

    String logtoken = postmanBasicAuthLogin_Output_Pojo.getData().getLogtoken();
}

}
