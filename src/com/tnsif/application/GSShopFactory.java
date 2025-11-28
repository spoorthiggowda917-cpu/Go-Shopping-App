package com.tnsif.application;

import com.tnsif.framework.NormalAcc;
import com.tnsif.framework.PrimeAcc;
import com.tnsif.framework.ShopFactory;

public class GSShopFactory extends ShopFactory {

	@Override
	public PrimeAcc getNewPrimeAccount(int accNo, String accName, float charges, boolean isPrime) {
		GSPrimeAcc p=new GSPrimeAcc(accNo,accName,charges,isPrime);
		return p;
	}

	@Override
	public NormalAcc getNewNormalAccount(int accNo, String accName, float charges, float deliveryCharges) {
		GSNormalAcc n=new GSNormalAcc(accNo,accName,charges,deliveryCharges);
		return n;
	}

}
