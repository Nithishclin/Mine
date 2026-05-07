package com.omrbranch.pojo.statList;

import java.util.ArrayList;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class StateList_Ouput_pojo {
	public int status;
    public String message;
    public ArrayList<Dat> data;

}
