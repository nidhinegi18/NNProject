package corejava;

import java.util.ArrayList;

public class DataTypes_Arr {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int a=5;
char ch='a';
String s="Nidhi Negi";
int[] st=new int[a];
st[0]=1;
st[1]=2;
st[2]=3;

int[] arr2= {1,6,9,10};
System.out.println(arr2[1]);
for(int i=0;i<arr2.length;i++)
{
	System.out.println(arr2[i]);
}
	
String[] name= {"nidhi","negi","happiness"};

//enhanced for loop
for(String n:name)
{
	System.out.println(n);
}

//Create Arraylist, add elements and remove elements.



ArrayList<String> S=new ArrayList<String>();
S.add("nidhi");
S.add("nikhil");
S.add("g");
S.remove("g");
System.out.println("Arraylist "+S);

}}