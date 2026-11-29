package com.composite.design.pattern;

import java.util.ArrayList;
import java.util.List;

interface FileSystemItem{
	void ls(int indent);
	void openAll(int indent);
	int getSize();
	FileSystemItem cd(String name);
	String getName();
	boolean isFolder();
}
class Files implements FileSystemItem{
	private String name;
	private int size;
	

	public Files(String name, int size) {
		super();
		this.name = name;
		this.size = size;
	}

	@Override
	public void ls(int indent) {
		 String indentSpaces = ".".repeat(indent);
		 System.out.println("indentSpaces of ls : " + indentSpaces + name);
		
	}

	@Override
	public void openAll(int indent) {
		String indentSpaces = ".".repeat(indent);
		System.out.println("indentSpaces in openAll : " + indentSpaces + name);
		
	}

	@Override
	public int getSize() {
		// TODO Auto-generated method stub
		return size;
	}

	@Override
	public FileSystemItem cd(String name) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String getName() {
		// TODO Auto-generated method stub
		return name;
	}

	@Override
	public boolean isFolder() {
		// TODO Auto-generated method stub
		return false;
	}
	
}
class Folders implements FileSystemItem{
	private String name;
	private  List<FileSystemItem> items;
	
	

	public Folders(String name) {
		super();
		this.name = name;
		this.items = new ArrayList<>();
	}
	public void addFileSystem(FileSystemItem item) {
		items.add(item);
	}

	@Override
	public void ls(int indent) {
		// System.out.println();
		String indentSpaces = ".".repeat(indent);
		for (FileSystemItem item : items) {
			if(item.isFolder()) { // true
				System.out.println("indentSpaces open in folser : " + indentSpaces + "+" + item.getName());
			} else {
				System.out.println("indentSpaces open in folser : " + indentSpaces + " : " + item.getName());
			}
			
		}
		
		
	}

	@Override
	public void openAll(int indent) {
		 String indentspaces = ".".repeat(indent);
		 System.out.println("indentSpaces open in folser : " + indentspaces + "+" +  name);
		 for (FileSystemItem item : items) {
				item.openAll(indent + 4);
				
		 }
	}

	 
	
	@Override
	public int getSize() {
		 int total = 0;
		 for(FileSystemItem item : items) {
			 total += item.getSize();
		 }
		 return 0;
	}

	@Override
	public FileSystemItem cd(String target) {
		for (FileSystemItem item : items) {
			if(item.isFolder() && item.getName().equals(target)) {
				return item;
			}
		}
		return null;
		 
	}

	@Override
	public String getName() {
		// TODO Auto-generated method stub
		return name;
	}

	@Override
	public boolean isFolder() {
		// TODO Auto-generated method stub
		return false;
	}
	
}
public class Driver {
	public static void main(String[] args) {
		Folders root = new Folders("root");
		root.addFileSystem(new Files("Text1.txt", 1));
		root.addFileSystem(new Files("file2.txt", 1));
		
	     Folders docs = new Folders("docs");
	        docs.addFileSystem(new Files("resume.pdf", 1));
	        docs.addFileSystem(new Files("notes.txt", 1));
	        root.addFileSystem(docs);
	        
	        Folders images = new Folders("images");
	        images.addFileSystem(new Files("photo.jpg", 1));
	        root.addFileSystem(images);
	        
	        root.ls(0);

	        docs.ls(0);

	        root.openAll(0);
	        
	        FileSystemItem cwd = root.cd("docs");
	        if (cwd != null) {
	            cwd.ls(0);
	        } else {
	            System.out.println("\nCould not cd into docs\n");
	        }

	        System.out.println(root.getSize());
	    }
	}


