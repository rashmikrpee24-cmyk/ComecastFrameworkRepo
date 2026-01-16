package com.comcast.crm.generic.fileutility;
import java.io.FileReader;
import java.io.IOException;

import com.google.gson.JsonParser;
import com.google.protobuf.TextFormat.ParseException;

public class JSONUtility {
	
	public <JSONObject> String getDtaFromJsonFile(String key) throws Throwable, ParseException {
		FileReader fileR =new FileReader("./configAppData/appcommondata.json");
	    JsonParser parser = new JsonParser();
	    Object obj= parser.parse(fileR);
	    JSONObject map = (JSONObject)obj;
	    String data = (String)map.toString();
	    {
        return data;
	}

}}



