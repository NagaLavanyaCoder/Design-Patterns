package remoteproxy.remoteserver;

public class WeatherService implements Weather{

	@Override
	public String getWeather() {
		// TODO Auto-generated method stub
		System.out.println("Fetching weather data...");
		return "35 degree celsius";
	}

}
