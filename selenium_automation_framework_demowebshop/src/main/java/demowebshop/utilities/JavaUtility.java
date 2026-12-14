package demowebshop.utilities;

import java.time.LocalDateTime;

import java.time.format.DateTimeFormatter;
import java.util.Random;

public class JavaUtility {
    //Genrate random no 
	public int getRandomNum() {
		Random random=new Random();
		return random.nextInt(999);
	}
	//Create timestamp
	public String getTimeStamp() {
		return LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddmmss"));
		
		
	}
}
