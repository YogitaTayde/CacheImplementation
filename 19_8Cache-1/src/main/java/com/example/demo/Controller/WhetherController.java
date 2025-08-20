package com.example.demo.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Service.WeatherService;

import com.example.demo.entity.Weather;


@RestController
public class WhetherController {
	@Autowired 
WeatherService ws;
	@PostMapping("Weather")
public String saveWeather(@RequestBody  Weather w) {
	
	ws.saveWeather(w);
	return"weather added";
	
}
	@GetMapping("Weather/{id}")
public Weather getWeatherDetails(@PathVariable  int id) {
	return ws.getweWeather(id);
	 
	
}
}
