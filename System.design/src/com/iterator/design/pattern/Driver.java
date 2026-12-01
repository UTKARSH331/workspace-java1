package com.iterator.design.pattern;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

interface Iterator<T>{
	boolean hasNext();
	T next();
}

interface Iterable<T>{
	Iterator<T> getIterator();
}

// linked List

class LinkedList implements Iterable<Integer> {
    public int data;
    public LinkedList next;

    public LinkedList(int value) {
        data = value;
        next = null;
    }

    public Iterator<Integer> getIterator() {
        return new LinkedListIterator(this);
    }
}

class BinaryTree implements Iterable<Integer> {
    public int data;
    public BinaryTree left;
    public BinaryTree right;

    public BinaryTree(int value) {
        data = value;
        left = null;
        right = null;
    }

    public Iterator<Integer> getIterator() {
        return new BinaryTreeInorderIterator(this);
    }
}

class Song {
	  public String title;
	    public String artist;

	    public Song(String t, String a) {
	        title = t;
	        artist = a;
	    }
}
class PlayList implements Iterable<Song>{
	public List<Song> songs = new ArrayList<>();

	public void addSongs(Song s) {
		songs.add(s);
	}
	@Override
	public Iterator<Song> getIterator() {
		// TODO Auto-generated method stub
		return new PlayListIterator(songs);
	}
	
}
// concreate iterators 

class LinkedListIterator implements Iterator<Integer>{
	private LinkedList current;

	public LinkedListIterator(LinkedList head) {
		super();
		this.current = head;
	}

	@Override
	public boolean hasNext() {
		// TODO Auto-generated method stub
		return current != null;
	}

	@Override
	public Integer next() {
		 int val = current.data;
		 current = current.next;
		return val;
	}	
}
class BinaryTreeInorderIterator implements Iterator<Integer>{
	private Deque<BinaryTree> stk = new ArrayDeque<>();
	private void pushLefts(BinaryTree node) {
		while(node != null) {
			stk.push(node);
			node = node.left;
		}
	}
	
	public BinaryTreeInorderIterator(BinaryTree root) {
		 pushLefts(root);
	}

	@Override
	public boolean hasNext() {
		// TODO Auto-generated method stub
		return !stk.isEmpty();
	}

	@Override
	public Integer next() {
		 BinaryTree node = stk.pop();
		 int val = node.data;
		 if(node.right != null) {
			 pushLefts(node.right);
		 }
		return val;
	}
	
}

class PlaylistIterator implements  Iterator<Song>{
	
	  private List<Song> vec;
	    private int index = 0;

	  public PlaylistIterator(List<Song> v) {
	        vec = v;
	    }

	    public boolean hasNext() {
	        return index < vec.size();
	    }

	    public Song next() {
	        return vec.get(index++);
	    }
	}

public class Driver {

}

 
