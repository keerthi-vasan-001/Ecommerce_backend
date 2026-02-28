package com.keerthi.keerthicart.seed;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.keerthi.keerthicart.entity.Product;
import com.keerthi.keerthicart.repository.ProductRepository;

@Component
public class ProductSeeder implements CommandLineRunner{

	@Autowired
	private ProductRepository productRepository;
	@Override
	public void run(String... args) throws Exception {
		// TODO Auto-generated method stub
		if(productRepository.count()==0)
		{
			List<Product> demoProducts=List.of(
                    new Product(null, "Laptop","acer", 55000.0, "High performance gaming laptop", 4.5, "TechWorld", 10),
                    new Product(null, "Smartphone","Redmi 9 prime", 22000.0, "5G Android smartphone", 4.2, "MobileHub", 25),
                    new Product(null,  "Headphones","Airdopes 131 gen2", 1999.0, "Noise cancelling headphones", 4.0, "SoundZone", 40),
                    new Product(null,  "Keyboard","zeb-123", 899.0, "Mechanical RGB keyboard", 4.3, "KeyMasters", 15),
                    new Product(null,  "Mouse","zeb-mouse", 499.0, "Wireless optical mouse", 4.1, "ClickTech", 30),
                    new Product(null,  "Monitor","samsung 141", 12000.0, "24-inch IPS monitor", 4.6, "DisplayStore", 8),
                    new Product(null,  "Tablet","Apple Tab 17 pro", 18000.0, "10-inch Android tablet", 4.0, "GadgetMart", 12),
                    new Product(null,  "Smartwatch","sm-123",4999.0, "Fitness smartwatch", 3.9, "WearablesPro", 20),
                    new Product(null, "Power Bank","redmi power bank", 1299.0, "20000mAh fast charging", 4.4, "ChargePlus", 50),
                    new Product(null,  "Bluetooth Speaker","goboult bass booted", 2499.0, "Portable waterproof speaker", 4.3, "AudioGear", 18)
            );
			productRepository.saveAll(demoProducts);
			System.out.println("Seeded demo Prodcuts"); 
		}else {
			System.out.print("Products Already Exists! Skipping seeding");
		}
		
	}

}
