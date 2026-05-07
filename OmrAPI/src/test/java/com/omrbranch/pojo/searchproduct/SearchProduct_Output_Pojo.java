package com.omrbranch.pojo.searchproduct;

import java.util.ArrayList;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class SearchProduct_Output_Pojo {
	public int status;
    public String message;
    public ArrayList<Datumm> data;
    public String currency;
}
