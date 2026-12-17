package remoteproxy.localserver;

import remoteproxy.remoteserver.Weather;
import remoteproxy.remoteserver.WeatherService;

public class WeatherProxy implements Weather{

	private Weather weather;
	
	@Override
	public String getWeather() {
		authenticate();
		openconnection();
		serializerequest();
		
		return sendingHttpRequest();
	}
	
	private String sendingHttpRequest() {
		// TODO Auto-generated method stub
		System.out.println("sending request......");
		
		return weather.getWeather();
	}

	private void serializerequest() {
		// TODO Auto-generated method stub
		System.out.println("sereializing.......");
	}

	private void openconnection() {
		// TODO Auto-generated method stub
		System.out.println("connectiong...");
	}

	private void authenticate() {
		// TODO Auto-generated method stub
		System.out.println("authenticating.....");
	}

	public WeatherProxy() {
		this.weather = new WeatherService();
	}

	
}
