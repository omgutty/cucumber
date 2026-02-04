package stepdefinition;

import java.util.List;

import io.cucumber.java.en.Given;

public class DatatableStepDefinition {

	
	@Given("the following animals:")
	public void the_following_animals(io.cucumber.datatable.DataTable dataTable) {
	   
		System.out.println("Animal list :");
		
		/*
		 * as list -  signle list 
		 * as lists- multiple list    
		 * 
		 * as map - single key value pair
		 * as maps- multiple key value pair
		 * 
		 * 
		 */
		
		//E -element K- key and v - value 
		List<String> animalnames=	dataTable.asList();
		
		for (String name:animalnames) {
			System.out.println(name);
		}
		
	}

}
