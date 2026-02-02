package com.test;

import org.testng.annotations.Test;

import com.base.BaseTest01;

import utilities.PathConstants;

public class Test01 extends BaseTest01{
	
	
	@Test
	public void myTest01()
	{
		driver.get(PathConstants.googleUrl);
	}

}
