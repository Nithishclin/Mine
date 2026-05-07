package com.omrbranch.createorder;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import com.omrbranch.baseclass.BaseClass;
import com.omrbranch.pojo.addtocart.AddToCart_Input_Pojo;
import com.omrbranch.pojo.addtocart.AddToCart_Output_Pojo;
import com.omrbranch.pojo.adduseraddress.AddUserAddress_Input_Pojo;
import com.omrbranch.pojo.adduseraddress.AddUserAddress_Output_Pojo;
import com.omrbranch.pojo.cancelorder.CancelOrderId_Input_Pojo;
import com.omrbranch.pojo.cancelorder.CancelOrderId_Output_Pojo;
import com.omrbranch.pojo.cityList.CittList_Input_Pojo;
import com.omrbranch.pojo.cityList.CityList_Output_pojo;
import com.omrbranch.pojo.cityList.Datu;
import com.omrbranch.pojo.createorder.CreateOrder_Input_Pojo;
import com.omrbranch.pojo.createorder.CreateOrder_Output_Pojo;
import com.omrbranch.pojo.createorder.Datta;
import com.omrbranch.pojo.getcardid.Datuumm;
import com.omrbranch.pojo.getcardid.GetCardId_Output_Pojo;
import com.omrbranch.pojo.getsearchresult.Datuum;
import com.omrbranch.pojo.getsearchresult.GetSearchResult_Input_Pojo;
import com.omrbranch.pojo.getsearchresult.GetSearchResult_Output_Pojo;
import com.omrbranch.pojo.getsearchresult.Variation;
import com.omrbranch.pojo.postmanbasicauthlogin.PostmanBasic_Output_Pojo;
import com.omrbranch.pojo.searchproduct.Datumm;
import com.omrbranch.pojo.searchproduct.SearchProduct_Input_Pojo;
import com.omrbranch.pojo.searchproduct.SearchProduct_Output_Pojo;
import com.omrbranch.pojo.setaddress.SetAddress_Input_Pojo;
import com.omrbranch.pojo.setaddress.SetAddress_Output_Pojo;
import com.omrbranch.pojo.statList.Dat;
import com.omrbranch.pojo.statList.StateList_Ouput_pojo;

import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;

public class CreateOrderId extends BaseClass{
	String logtoken;
	int productId;
	int categoryId;
	int id;
	int cart_id;
	String stateIdText;
	int cityId;
	int address_id;
	WebDriver driver;
	String txtOrderId;
	int order_no;
	int id2;
	
	public  void postmanBasicAuthLogin () {
		initRestAssured();
	    addHeader("accept", "application/json");
	    addBasicAuth("Nithishclin012@gmail.com", "Nithish@123");
	    Response response = sendRequest("POST", "https://omrbranch.com/api/postmanBasicAuthLogin");


	    PostmanBasic_Output_Pojo postmanBasicAuthLogin_Output_Pojo = response
	        .as(PostmanBasic_Output_Pojo.class);

	    String first_name = postmanBasicAuthLogin_Output_Pojo.getData().getFirst_name();
	    System.out.println("My Name " +first_name);

	    logtoken = postmanBasicAuthLogin_Output_Pojo.getData().getLogtoken();
	}
	
	public void serachproduct() {
		initRestAssured();
		
		List<Header> lstHeader = new ArrayList<>();
		  Header h1 = new Header("accept", "application/json");
		  Header h2 = new Header("Content-Type", "application/json");
		  lstHeader.add(h1);
		  lstHeader.add(h2);
		  
		  Headers headers = new Headers(lstHeader);
		  addHeaders(headers);
		  
		  SearchProduct_Input_Pojo input_Pojo = new SearchProduct_Input_Pojo();
		  input_Pojo.setText("nuts");
		  addPayload(input_Pojo);
		  
		  Response sendRequest = sendRequest("POST", "https://omrbranch.com/api/searchProduct");
		  
		  
		  SearchProduct_Output_Pojo output_Pojo = sendRequest.as(SearchProduct_Output_Pojo.class);
		  ArrayList<Datumm> data = output_Pojo.getData();
		  for (Datumm datumm : data) {
			  String text = datumm.getText();
		      if (text.equals("Amazon Brand - Vedaka Popular Whole Almonds in Fruit & Nuts")) {
		        productId = datumm.getId();
		        categoryId = datumm.getCategory_id();
		        System.out.println("Product ID = " +productId);
		        System.out.println("Category ID = " +categoryId);
		        break;
		      }
		    }
		  
		}
	
	public void getSearchResult() {
		initRestAssured();

	    List<Header> lstAddHeader = new ArrayList<>();
	    lstAddHeader.add(new Header("accept", "application/json"));
	    lstAddHeader.add(new Header("Authorization", "Bearer " + logtoken));
	    lstAddHeader.add(new Header("Content-Type", "application/json"));

	    addHeaders(new Headers(lstAddHeader));
	    
	    GetSearchResult_Input_Pojo getSearchResult_Input_Pojo = new GetSearchResult_Input_Pojo(categoryId, productId, "category");
	    addPayload(getSearchResult_Input_Pojo);
	    
	    Response sendRequest = sendRequest("POST", "https://omrbranch.com/api/getSearchResult");
//	    System.out.println(getStatusCode(sendRequest));
//	    System.out.println(getResponseBody(sendRequest));
	    
	    GetSearchResult_Output_Pojo getSearchResult_Output_Pojo = sendRequest.as(GetSearchResult_Output_Pojo.class);
	    
	    ArrayList<Datuum> data = getSearchResult_Output_Pojo.getData();
	    for (Datuum datuum : data) {
	    	ArrayList<Variation> variations = datuum.getVariations();
	        for (Variation variation : variations) {
	        	if(variation.getSpecifications().equalsIgnoreCase("500 g")) {
	        		id = variation.getId();
	        		System.out.println("Variation ID = " +id);
	        	}
	        }
		}
	    
	}
	
	public void addToCart() {
		initRestAssured();

	    List<Header> lstAddHeader = new ArrayList<>();
	    lstAddHeader.add(new Header("accept", "application/json"));
	    lstAddHeader.add(new Header("Authorization", "Bearer " + logtoken));
	    lstAddHeader.add(new Header("Content-Type", "application/json"));

	    addHeaders(new Headers(lstAddHeader));
	    
	    AddToCart_Input_Pojo addToCart_Input_Pojo = new AddToCart_Input_Pojo(productId, id, "plus");
	    addPayload(addToCart_Input_Pojo);
	    
	    Response request = sendRequest("POST", "https://omrbranch.com/api/addToCart");
	    
	    AddToCart_Output_Pojo addToCart_Output_Pojo = request.as(AddToCart_Output_Pojo.class);
	    String message = addToCart_Output_Pojo.getMessage();
	    System.out.println(message);
	    
		
	}
	
	public void getCardId() {
		initRestAssured();

	    List<Header> lstAddHeader = new ArrayList<>();
	    lstAddHeader.add(new Header("accept", "application/json"));
	    lstAddHeader.add(new Header("Authorization", "Bearer " + logtoken));

	    addHeaders(new Headers(lstAddHeader));
	    Response sendRequest = sendRequest("GET", "https://omrbranch.com/api/getCartItems");
	    GetCardId_Output_Pojo cardId_Output_Pojo = sendRequest.as(GetCardId_Output_Pojo.class);
	    
	    ArrayList<Datuumm> data = cardId_Output_Pojo.getData();
	    for (Datuumm datuumm : data) {
	    	 String product_name = datuumm.getProduct_name();
	    	 if(product_name.equalsIgnoreCase("Amazon Brand - Vedaka Popular Whole Almonds (500 g)")) {
			cart_id = datuumm.getCart_id();
			System.out.println("Cart ID = " +cart_id);
			break;
		}
	     }	
	    	
	}
	
	
	public void cityList() {
		  // 1. init Rest Assured
		  initRestAssured();

		  List<Header> lstHeader = new ArrayList<>();
		  Header h1 = new Header("accept", "application/json");
		  Header h2 = new Header("Content-Type", "application/json");
		  lstHeader.add(h1);
		  lstHeader.add(h2);
		  Headers headers = new Headers(lstHeader);
		  addHeaders(headers);

		  CittList_Input_Pojo cityList_Input_Pojo = new CittList_Input_Pojo(stateIdText);
		  addPayload(cityList_Input_Pojo);

		  // 4. Send Req
		  Response response = sendRequest("POST", "https://omrbranch.com/api/cityList");

		  CityList_Output_pojo cityList_Output_Pojo = response.as(CityList_Output_pojo.class);

		  // Find the city id of Yercaud
		  ArrayList<Datu> data = cityList_Output_Pojo.getData();

		  for (Datu eachCityList : data) {
		    String cityName = eachCityList.getName();

		    if (cityName.equals("Yercaud")) {
		      cityId = eachCityList.getId();
		      System.out.println("City ID = " +cityId);
		      break;
		    }
		  }

		}

		public void stateList() {
		  initRestAssured();
		  addHeader("accept", "application/json");
		  Response response = sendRequest("GET", "https://omrbranch.com/api/stateList");

		  StateList_Ouput_pojo stateList_Output_Pojo = response.as(StateList_Ouput_pojo.class);

		  // Find the State id of Tamil Nadu
		  ArrayList<Dat> data = stateList_Output_Pojo.getData();
		  for (Dat eachStateList : data) {
		    String stateName = eachStateList.getName();
		    if (stateName.equals("Tamil Nadu")) {
		      int stateId = eachStateList.getId();
		      stateIdText = String.valueOf(stateId);
		      System.out.println("State Id = " +stateId);
		      break;
		    }
		  }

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
		    
		    AddUserAddress_Output_Pojo address_Output_Pojo= responseForAddress.as(AddUserAddress_Output_Pojo.class);
		    
		    address_id = address_Output_Pojo.getAddress_id();
		    System.out.println("Address ID  = " +address_id);
			
		}
		public void setAddress() {
			initRestAssured();

	    List<Header> lstAddHeader = new ArrayList<>();
	    lstAddHeader.add(new Header("accept", "application/json"));
	    lstAddHeader.add(new Header("Authorization", "Bearer " + logtoken));
	    lstAddHeader.add(new Header("Content-Type", "application/json"));

	    addHeaders(new Headers(lstAddHeader));
	    
	    SetAddress_Input_Pojo address_Input_Pojo = new SetAddress_Input_Pojo(address_id, cart_id);
	    addPayload(address_Input_Pojo);
	    
	    Response sendRequest = sendRequest("POST", "https://omrbranch.com/api/setAddress");
	    
	    SetAddress_Output_Pojo address_Output_Pojo = sendRequest.as(SetAddress_Output_Pojo.class);
	    
	    String message = address_Output_Pojo.getMessage();
	    System.out.println(message);
			
		}
		
		public void createOrder() {
			initRestAssured();

		    List<Header> lstAddHeader = new ArrayList<>();
		    lstAddHeader.add(new Header("accept", "application/json"));
		    lstAddHeader.add(new Header("Authorization", "Bearer " + logtoken));
		    lstAddHeader.add(new Header("Content-Type", "application/json"));

		    addHeaders(new Headers(lstAddHeader));
		    CreateOrder_Input_Pojo createOrder_Input_Pojo = new CreateOrder_Input_Pojo("debit_card", "5555555555552222","visa","2033", "03","123");
		    addPayload(createOrder_Input_Pojo);
		    
		    Response sendRequest = sendRequest("POST", "https://omrbranch.com/api/createOrder");
		    
		    CreateOrder_Output_Pojo createOrder_Output_Pojo = sendRequest.as(CreateOrder_Output_Pojo.class);
		    String message = createOrder_Output_Pojo.getMessage();
		    System.out.println(message);
		    
		    Datta data2 = createOrder_Output_Pojo.getData();
		    order_no = data2.getOrder_no();
		    System.out.println("Order No = "+ order_no);
		    
		    id2 = data2.getId();
		    System.out.println(id2);
		    
		}
		
		public void cancelOrder() {
			initRestAssured();

		    List<Header> lstAddHeader = new ArrayList<>();
		    lstAddHeader.add(new Header("accept", "application/json"));
		    lstAddHeader.add(new Header("Authorization", "Bearer " + logtoken));
		    lstAddHeader.add(new Header("Content-Type", "application/json"));


		    addHeaders(new Headers(lstAddHeader));
		    
		    CancelOrderId_Input_Pojo cancelOrderId_Input_Pojo = new CancelOrderId_Input_Pojo(String.valueOf(id2));
		    addPayload(cancelOrderId_Input_Pojo);
		    
		    Response sendRequest = sendRequest("POST", "https://omrbranch.com/api/cancelOrder");
		    
		    CancelOrderId_Output_Pojo cancelOrderId_Output_Pojo = sendRequest.as(CancelOrderId_Output_Pojo.class);
		    String message = cancelOrderId_Output_Pojo.getMessage();
		    System.out.println(message);
		    
			
			
		}
		public void login() {
			driver= new ChromeDriver();
			driver.get("https://www.omrbranch.com/");
			driver.manage().window().maximize();
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
			
			driver.findElement(By.id("email")).sendKeys("nithishclin012@gmail.com");
			driver.findElement(By.id("pass")).sendKeys("Nithish@123");
			driver.findElement(By.xpath("//button[@value='login']")).click();
		}
		
		public void navigateToOrder() {
			driver.findElement(By.xpath("//a[contains(text(),'Welcome Nithish')]")).click();
			driver.findElement(By.xpath("//a[contains(text(),'My Account')]")).click();
			driver.findElement(By.xpath("//a[contains(text(),'orders')]")).click();
			WebElement orderID = driver.findElement(By.xpath("(//p[text()='Order No :'])[1]"));
			txtOrderId = orderID.getText();
			System.out.println(txtOrderId);
			
		}
		
		public void verifyOrderID() {
			if(txtOrderId.equalsIgnoreCase(String.valueOf(order_no)));{
				System.out.println("OrderId is Matching");
			}
		}
	
	public static void main(String[] args) {
		CreateOrderId orderId = new CreateOrderId();
		orderId.postmanBasicAuthLogin();
		orderId.serachproduct();
		orderId.getSearchResult();
		orderId.addToCart();
		orderId.getCardId();
		orderId.stateList();
		orderId.cityList();
		orderId.addUserAddress();
		orderId.setAddress();
		orderId.createOrder();
//		orderId.login();
//		orderId.navigateToOrder();
//		orderId.verifyOrderID();
		orderId.cancelOrder();
	}
		 
}
	
	
