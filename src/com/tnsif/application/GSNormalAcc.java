package com.tnsif.application;

import com.tnsif.framework.NormalAcc;

public class GSNormalAcc extends NormalAcc{

	public GSNormalAcc(int accNo, String accName, float charges, float deliveryCharges) {
		super(accNo, accName, charges, deliveryCharges);
	}

	@Override
	public String toString() {
		return "GSNormalAcc []";
	}
	
	

}
