package com.example.demo.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.cache.WeatherCache;
import com.example.demo.entity.Weather;
import com.example.demo.repo.WeatherRepo;

@Service
public class weatherServiceImpl implements WeatherService{
@Autowired
WeatherRepo wr;
WeatherCache cache=new WeatherCache();
	@Override
	public void saveWeather(Weather w) {
		wr.save(w);
		
	}
@Override
	public Weather getweWeather(int id) {
		if(cache.chechDataInCache(id)){
		return cache.getDataFromCache(id);
		
	}
	
	Weather w=wr.findById(id).get();
	cache.saveData(w);
	return w;


	}
}


