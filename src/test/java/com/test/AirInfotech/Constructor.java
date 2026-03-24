package com.test.AirInfotech;

public class Constructor {
	
	private String name;
	private String address;
	private int age;
	private int id;
	
	// Proper constructor
	Constructor(String name,String address,int age,int id){              // name of constructor exactly match with class name
		this.name=name;
		this.address=address;
		this.age=age;
		this.id=id;
		
/*Or    Name=name;
		Address=address;
		Age=age;
		Id=id;	 */
	}
	
	// Getter for name
    public String getName() {
        return name;
	}
    
    public String getAddress() {
    	return address;
    	
    }
    
    public int getAge() {
    	return age;
    	
    }
    
    public int getId() {
    	return id;
    	
    }

	public static void main(String[] args) {
		Constructor obj=new Constructor("aasawari","npr",38,2);
		System.out.println("Name: " + obj.getName());
		System.out.println("Name: " + obj.getAddress());
		System.out.println("Name: " + obj.getAge());
		System.out.println("Name: " + obj.getId());
			
		
	}

}
