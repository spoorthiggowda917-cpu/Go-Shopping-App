package com.tnsif.client;

import com.tnsif.application.GSNormalAcc;
import com.tnsif.application.GSPrimeAcc;
import com.tnsif.application.GSShopFactory;
import com.tnsif.framework.NormalAcc;
import com.tnsif.framework.PrimeAcc;
import com.tnsif.framework.ShopFactory;

public class Client {

	public static void main(String[] args) {
		ShopFactory s=new GSShopFactory();
		PrimeAcc p=new GSPrimeAcc(12121,"Spoorthi",840,true);
		NormalAcc n=new GSNormalAcc(13171,"Vaishnavi",840 ,50);
		System.out.println("Prime Account Details");
		p.bookProduct(p.getCharges());
		
		System.out.println();
		
		System.out.println("Normal Account Details");
		n.bookProduct(n.getCharges());

//		System.out.println(p);
//		System.out.println(n);
				
	}

}
