package com.pack1;

public class ClassA 
{
	static InterfaceA display(String s1, String s2, String s3)
	{
		System.out.println("I am from display()");
		return new InterfaceA()
				{
					@Override
					public void meth1() 
					{
						System.out.println("Java is awesome");
					}
				};
	}
}
