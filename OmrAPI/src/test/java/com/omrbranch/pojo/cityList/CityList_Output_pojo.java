package com.omrbranch.pojo.cityList;

import java.util.ArrayList;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor

public class CityList_Output_pojo {
	public int status;
    public String message;
    public ArrayList<Datu> data;

}
