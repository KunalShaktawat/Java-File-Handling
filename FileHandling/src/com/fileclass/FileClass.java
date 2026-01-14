package com.fileclass;

import java.io.File;

public class FileClass {
	public static void main(String[] args) {
		
		// Creating file object
		File f=new File("data.txt");
		try {
			if(f.createNewFile()) {
				System.out.println("File created succesfully!");
			}else {
				System.out.println("File already exists!");
			}
		}catch(Exception e) {
			System.out.println("Failed to create the file!");
		}
		
		// File Class Constructors
		File d=new File("Demo");//1
		d.mkdir();
		File d1=new File("Demo","demo.txt");//2
		try {
			if(d1.createNewFile()) {
				System.out.println("Inside Demo, File created succesfully!");
			}else {
				System.out.println("File already exists!");
			}
		}catch(Exception e) {
			System.out.println("Failed to create the file!");
		}
		
		File d2=new File("Demo2");
		d2.mkdir();
		File d3=new File(d2,"demo2.txt");//3
		try {
			if(d3.createNewFile()) {
				System.out.println("Inside Demo3, File created succesfully!");
			}else {
				System.out.println("File already exists!");
			}
		}catch(Exception e) {
			System.out.println("Failed to create the file!");
		}
		
		// File Information Methods
		System.out.println("File exists: "+f.exists());
		System.out.println("Is file: "+f.isFile());
		System.out.println("Is directory: "+f.isDirectory());
		System.out.println("File length: "+f.length());
		System.out.println("File name: "+f.getName());
		System.out.println("File path: "+f.getPath());
		System.out.println("File absolute path: "+f.getAbsolutePath());
		System.out.println("File parent: "+f.getParent());
		
		// File Permission Methods
		System.out.println("Readable: "+f.canRead());
		System.out.println("Writable: "+f.canWrite());
	
		// Make Directory
		File dir=new File("MyFolder4");
		System.out.println("Directory created: "+dir.mkdir());  //true
		File dir2=new File("MyFolder5/folder");
		System.out.println("Directory created: "+dir2.mkdir()); // fails
		File dir3= new File("MyFolder5/folder");
		System.out.println("Directory created: "+dir3.mkdirs()); // works
		
		File listDir=new File("C:\\Users\\HP\\eclipse-workspace\\FileHandling");
		// List Directories
		String names[]=listDir.list();
		for(String n:names) {
			System.out.println(n);
		}
		// List File Objects
		File files[]=listDir.listFiles();
		for(File file:files) {
			System.out.println(file.getName());
		}
		// renameTo method
		File oldName=new File("data.txt"); // Java does not modify the File object.
		File newName=new File("file.txt"); //It only requests the OS to rename the real file on disk.
		boolean res=oldName.renameTo(newName);
		System.out.println("Rename done: "+res);
		System.out.println("After rename");
		System.out.println("File name: "+newName.getName());
		
	}
}
