package com.example.demo.cache;

import java.util.ArrayList;
import java.util.List;

import com.example.demo.entity.Weather;

public class WeatherCache {
	List<Weather>l=new ArrayList<>();
	public void saveData(Weather w) {
		l.add(w);
	}
	public Weather getDataFromCache(int id) {
		for(Weather w:l) {
			if(w.getId()==id)
				return w;
	}
	

	return null;
}

public Boolean chechDataInCache(int id) {
	for(Weather w:l) {
		if(w.getId()==id)
	return true;
}
return false;
}
}

