import java.util.ArrayList;

interface Subject{
  void registerObserver(Observer o);
  void removeObserver(Observer o);
  void notifyObservers();
}

interface Observer{
  void update();
}

interface DisplayElement{
  void display();
}

class WeatherData implements Subject{
  private final ArrayList<Observer> observers;
  private float temperature;
  private float humidity;
  private float pressure;

  public WeatherData(){
    observers= new ArrayList<>();
  }

 @Override
  public void registerObserver(Observer o){
    observers.add(o);
  }

  @Override
  public void removeObserver(Observer o){
    observers.remove(o);
  }

	public float getTemp(){
		return temperature;
	}
	public float getHumidity(){
		return humidity;
	}
	public float getPressure(){
		return pressure;
	}

  public void measurementsChanged(){
    notifyObservers();
  }

  @Override
  public void notifyObservers(){
    for(Observer observer: observers){
      observer.update();
    }
  }

  public void setMeasurements(float temperature, float humidity, float pressure){
    this.temperature= temperature;
    this.humidity= humidity;
    this.pressure= pressure;
    measurementsChanged();
  }
}

class CurrentConditionsDisplay implements Observer, DisplayElement{
  private float temp;
  private float humidity;
  private final WeatherData weatherData;

	/**
	 * @param wd the constructor is passed the weatherData object (subject) as we use it to register the display as an observer
	 */
  public CurrentConditionsDisplay(WeatherData wd){
    this.weatherData= wd;
    weatherData.registerObserver(this);
  }

	/**
	 * @apiNote Called by the subject when it has new data or the state changes 
	 */
  @Override
  public void update(){
    this.temp=weatherData.getTemp();
    this.humidity= weatherData.getHumidity();
    display();
  }

  @Override
  public void display(){
    System.out.println("Current conditions: " + temp + " F degrees and " + humidity + "% humidiy");
  }
}

class StatisticsDisplay implements Observer, DisplayElement {
	private float maxTemp = 0.0f;
	private float minTemp = 200;
	private float tempSum= 0.0f;
	private int numReadings;
	private final WeatherData weatherData;

	public StatisticsDisplay(WeatherData weatherData) {
		this.weatherData = weatherData;
		weatherData.registerObserver(this);
	}

  @Override
	public void update() {
		float temp = weatherData.getTemp();
		tempSum += temp;
		numReadings++;

		if (temp > maxTemp) {
			maxTemp = temp;
		}
 
		if (temp < minTemp) {
			minTemp = temp;
		}

		display();
	}

  @Override
	public void display() {
		System.out.println("Avg/Max/Min temperature = " + (tempSum / numReadings)
			+ "/" + maxTemp + "/" + minTemp);
	}
}

class ForecastDisplay implements Observer, DisplayElement {
	private float currentPressure = 29.92f;  
	private float lastPressure;
	private final WeatherData weatherData;

	public ForecastDisplay(WeatherData weatherData) {
		this.weatherData = weatherData;
		weatherData.registerObserver(this);
	}

  @Override
	public void update() {
    lastPressure = currentPressure;
		currentPressure = weatherData.getPressure();
		display();
	}

  @Override
	public void display() {
		System.out.print("Forecast: ");
		if (currentPressure > lastPressure) {
			System.out.println("Improving weather on the way!");
		} else if (currentPressure == lastPressure) {
			System.out.println("More of the same");
		} else if (currentPressure < lastPressure) {
			System.out.println("Watch out for cooler, rainy weather");
		}
	}
}

class HeatIndexDisplay implements Observer, DisplayElement {
	float heatIndex = 0.0f;
	private WeatherData weatherData;

	public HeatIndexDisplay(WeatherData weatherData) {
		this.weatherData = weatherData;
		weatherData.registerObserver(this);
	}

	public void update() {
		float t= weatherData.getTemp();
		float rh= weatherData.getHumidity();
		heatIndex = computeHeatIndex(t, rh);
		display();
	}
	
	private float computeHeatIndex(float t, float rh) {
		float index = (float)((16.923 + (0.185212 * t) + (5.37941 * rh) - (0.100254 * t * rh) 
			+ (0.00941695 * (t * t)) + (0.00728898 * (rh * rh)) 
			+ (0.000345372 * (t * t * rh)) - (0.000814971 * (t * rh * rh)) +
			(0.0000102102 * (t * t * rh * rh)) - (0.000038646 * (t * t * t)) + (0.0000291583 * 
			(rh * rh * rh)) + (0.00000142721 * (t * t * t * rh)) + 
			(0.000000197483 * (t * rh * rh * rh)) - (0.0000000218429 * (t * t * t * rh * rh)) +
			0.000000000843296 * (t * t * rh * rh * rh)) -
			(0.0000000000481975 * (t * t * t * rh * rh * rh)));
		return index;
	}

	public void display() {
		System.out.println("Heat index is " + heatIndex);
	}
}

public class WeatherORama{
  public static void main(String[] args) {
      WeatherData wd= new WeatherData();
      CurrentConditionsDisplay currentDisplay= new CurrentConditionsDisplay(wd);
      StatisticsDisplay statisticsDisplay= new StatisticsDisplay(wd);
      ForecastDisplay forecastDisplay= new ForecastDisplay(wd);
      HeatIndexDisplay heatIndexDisplay= new HeatIndexDisplay(wd);
      wd.setMeasurements(80, 60, 30.4f);
  }
}