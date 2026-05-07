package com.omrbranch.address;

import java.util.ArrayList;
import java.util.List;

import com.omrbranch.baseclass.BaseClass;
import com.omrbranch.pojo.adduseraddress.AddUserAddress_Input_Pojo;
import com.omrbranch.pojo.adduseraddress.AddUserAddress_Output_Pojo;
import com.omrbranch.pojo.cityList.CittList_Input_Pojo;
import com.omrbranch.pojo.cityList.CityList_Output_pojo;
import com.omrbranch.pojo.cityList.Datu;
import com.omrbranch.pojo.deleteaddress.DeleteAddress_Input_Pojo;
import com.omrbranch.pojo.deleteaddress.DeleteAddress_Output_Pojo;
import com.omrbranch.pojo.getuseraddress.GetUserAddress_Output_Pojo;
import com.omrbranch.pojo.postmanbasicauthlogin.PostmanBasic_Output_Pojo;
import com.omrbranch.pojo.statList.Dat;
import com.omrbranch.pojo.statList.StateList_Ouput_pojo;
import com.omrbranch.pojo.updateuseraddress.UpdateUserAddress_Input_Pojo;
import com.omrbranch.pojo.updateuseraddress.UpdateUserAddress_Output_Pojo;

import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;

public class Address extends BaseClass {
	String stateIdText;
	String logtoken;
	int cityId;
	int address_id;
	

public void cityList() {
  // 1. init Rest Assured
  initRestAssured();

  // 2. Add Headers
  List<Header> lstHeader = new ArrayList<>();
  Header h1 = new Header("accept", "application/json");
  Header h2 = new Header("Content-Type", "application/json");
  lstHeader.add(h1);
  lstHeader.add(h2);
  Headers headers = new Headers(lstHeader);
  addHeaders(headers);

  // 3. Payload
  CittList_Input_Pojo cityList_Input_Pojo = new CittList_Input_Pojo(stateIdText);
  addPayload(cityList_Input_Pojo);

  // 4. Send Req
  Response response = sendRequest("POST", "https://omrbranch.com/api/cityList");
  int statusCode = getStatusCode(response);
  System.out.println(statusCode);

  CityList_Output_pojo cityList_Output_Pojo = response.as(CityList_Output_pojo.class);

  // Find the city id of Yercaud
  ArrayList<Datu> data = cityList_Output_Pojo.getData();

  for (Datu eachCityList : data) {
    String cityName = eachCityList.getName();

    if (cityName.equals("Yercaud")) {
      cityId = eachCityList.getId();
      System.out.println(cityId);
      break;
    }
  }

}

public void stateList() {
  initRestAssured();
  addHeader("accept", "application/json");
  Response response = sendRequest("GET", "https://omrbranch.com/api/stateList");

  int statusCode = getStatusCode(response);
  System.out.println(statusCode);

  StateList_Ouput_pojo stateList_Output_Pojo = response.as(StateList_Ouput_pojo.class);

  // Find the State id of Tamil Nadu
  ArrayList<Dat> data = stateList_Output_Pojo.getData();
  for (Dat eachStateList : data) {
    String stateName = eachStateList.getName();
    if (stateName.equals("Tamil Nadu")) {
      int stateId = eachStateList.getId();
      stateIdText = String.valueOf(stateId);
      System.out.println(stateId);
      break;
    }
  }

}
public  void postmanBasicAuthLogin () {
	initRestAssured();
    addHeader("accept", "application/json");
    addBasicAuth("Nithishclin012@gmail.com", "Nithish@123");
    Response response = sendRequest("POST", "https://omrbranch.com/api/postmanBasicAuthLogin");

    int statusCode = getStatusCode(response);
    System.out.println(statusCode);

//    String responseBody = getResponseBody(response);
//    System.out.println(responseBody);

    // Retrive
    PostmanBasic_Output_Pojo postmanBasicAuthLogin_Output_Pojo = response
        .as(PostmanBasic_Output_Pojo.class);

    String first_name = postmanBasicAuthLogin_Output_Pojo.getData().getFirst_name();
    System.out.println(first_name);

    logtoken = postmanBasicAuthLogin_Output_Pojo.getData().getLogtoken();
}


public void addUserAddress() {
	
	initRestAssured();

    List<Header> lstAddHeader = new ArrayList<>();
    lstAddHeader.add(new Header("accept", "application/json"));
    lstAddHeader.add(new Header("Authorization", "Bearer " + logtoken));
    lstAddHeader.add(new Header("Content-Type", "application/json"));

    addHeaders(new Headers(lstAddHeader));

    AddUserAddress_Input_Pojo address = new AddUserAddress_Input_Pojo();
    address.setFirst_name("Nithish");
    address.setLast_name("Venkatesan");
    address.setMobile("8056030121");
    address.setApartment("SK Apartment");
    address.setState(Integer.parseInt(stateIdText));
    address.setCity(cityId);
    address.setCountry(101);
    address.setZipcode("600100");
    address.setAddress("No5, Rajesh Nagar, Pallikaranai");
    address.setAddress_type("Home");

    addPayload(address);

    Response responseForAddress = sendRequest("POST", "https://omrbranch.com/api/addUserAddress");

    System.out.println(getResponseBody(responseForAddress)); 
    System.out.println(getStatusCode(responseForAddress));
    
    AddUserAddress_Output_Pojo address_Output_Pojo= responseForAddress.as(AddUserAddress_Output_Pojo.class);
    String message = address_Output_Pojo.getMessage();
    System.out.println(message);
    
    address_id = address_Output_Pojo.getAddress_id();
	
}

public void updateUserAddress() {
	initRestAssured();
	List<Header> lstAddHeader = new ArrayList<>();
    lstAddHeader.add(new Header("accept", "application/json"));
    lstAddHeader.add(new Header("Authorization", "Bearer " + logtoken));
    lstAddHeader.add(new Header("Content-Type", "application/json"));
    
    addHeaders(new Headers(lstAddHeader));
    
    UpdateUserAddress_Input_Pojo address_Input_Pojo = new UpdateUserAddress_Input_Pojo();
    address_Input_Pojo.setAddress_id(address_id);
    address_Input_Pojo.setFirst_name("Tiger");
    address_Input_Pojo.setLast_name("Venkatesan");
    address_Input_Pojo.setMobile("8056030121");
    address_Input_Pojo.setApartment("SK Apartment");
    address_Input_Pojo.setState(Integer.parseInt(stateIdText));
    address_Input_Pojo.setCity(cityId);
    address_Input_Pojo.setCountry(101);
    address_Input_Pojo.setZipcode("600100");
    address_Input_Pojo.setAddress("Updated Address");
    address_Input_Pojo.setAddress_type("Home");

    addPayload(address_Input_Pojo);
    
    Response sendRequest = sendRequest("PUT", "https://omrbranch.com/api/updateUserAddress");
    System.out.println(getResponseBody(sendRequest));
    System.out.println(getStatusCode(sendRequest));
    
    UpdateUserAddress_Output_Pojo address_Output_Pojo = sendRequest.as(UpdateUserAddress_Output_Pojo.class);
    
    String message = address_Output_Pojo.getMessage();
    System.out.println(message);
	
}

public void getUseraddress() {
	initRestAssured();
	List<Header> headers = new ArrayList<>();
    headers.add(new Header("accept", "application/json"));
    headers.add(new Header("Authorization", "Bearer " + logtoken));

    addHeaders(new Headers(headers));
    
    Response response = sendRequest("GET", "https://omrbranch.com/api/getUserAddress");
    System.out.println(getStatusCode(response));
    System.out.println(getResponseBody(response));
    
    GetUserAddress_Output_Pojo address_Output_Pojo = response.as(GetUserAddress_Output_Pojo.class);
    String message = address_Output_Pojo.getMessage();
    System.out.println(message);
}

public void deleteaddress() {
	
	initRestAssured();

List<Header> lstAddHeader = new ArrayList<>();
lstAddHeader.add(new Header("accept", "application/json"));
lstAddHeader.add(new Header("Authorization", "Bearer " + logtoken));
lstAddHeader.add(new Header("Content-Type", "application/json"));

addHeaders(new Headers(lstAddHeader));

DeleteAddress_Input_Pojo input = new DeleteAddress_Input_Pojo(address_id);
addPayload(input);

Response response = sendRequest("DELETE", "https://omrbranch.com/api/deleteAddress");

System.out.println(getResponseBody(response));
System.out.println(getStatusCode(response));

DeleteAddress_Output_Pojo address_Output_Pojo= response.as(DeleteAddress_Output_Pojo.class);
String message = address_Output_Pojo.getMessage();
System.out.println(message);
}

public static void main(String[] args) {
  Address address = new Address();
  address.postmanBasicAuthLogin();
  address.stateList();
  address.cityList();
  address.addUserAddress();
  address.updateUserAddress();
  address.getUseraddress();
  address.deleteaddress();
}

}
