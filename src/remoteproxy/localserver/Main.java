package remoteproxy.localserver;

import remoteproxy.remoteserver.Weather;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Weather w = new WeatherProxy();
		System.out.println(w.getWeather());
	}

}
