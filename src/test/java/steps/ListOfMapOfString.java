package steps;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class ListOfMapOfString {
	
	
	public static void main(String[] args) {
		HashMap<String, String> capital = new HashMap<String, String>();
		
		
		capital.put("India", "New Delhi");
		capital.put("South Africa", "Cape town");
		capital.put("France", "Paris");
		
		HashMap<String, String> currency = new HashMap<String, String>();
		
		
		currency.put("India", "Rupee");
		currency.put("South Africa", "Rands");
		currency.put("France", "Euro");
		
		List<HashMap<String, String>> al = new ArrayList<HashMap<String,String>>();
		
		al.add(capital);
		al.add(currency);
		
		
		
		
		
		
		
	}

}
