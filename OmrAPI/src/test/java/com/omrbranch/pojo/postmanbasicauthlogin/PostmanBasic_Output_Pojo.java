package com.omrbranch.pojo.postmanbasicauthlogin;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PostmanBasic_Output_Pojo {
	public int status;
    public String message;
    public Datuu data;
    public String refer_msg;
    public int cart_count;
    public String role;

}
