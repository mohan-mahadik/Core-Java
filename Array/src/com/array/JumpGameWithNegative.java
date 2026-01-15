package com.array;

import java.util.LinkedList;
import java.util.Queue;

public class JumpGameWithNegative {

	static class State {
		int index ;
		int jumps ;
		
		State(int index,int jumps){
			this.index = index ;
			this.jumps = jumps ;
		}
	}
	
	public static void canReach(int[]arr) {
		int n = arr.length;
		boolean [] visited = new boolean[n];
		Queue<State> queue = new LinkedList<>();
		
		queue.offer(new State(0,0));
		visited[0] = true ;
		
		while(!queue.isEmpty()) {
			State curr = queue.poll();
			int i = curr.index;
			int next = i + arr[i];
			// reached exactly last index
		if(next == n - 1) {
				System.out.println("Possible with min jumps ="+(curr.jumps+1));
				return;
			}
			// invalid or overshoot
			
			if(next < 0 || next >= n)
				continue;
			
			// Loop detection
			if(!visited[next]) {
				visited[next] = true ;
				queue.offer(new State(next,curr.jumps+1));
			}
		}
		System.out.println("Not Possible");
	}
	public static void main(String[]args) {
		canReach(new int[] {1,2,0,1,5,-1,0,4});//overshooting
		canReach(new int[] {1,-1,0,1,1,15});  // loop
		canReach(new int[] {2,2,-1,1,1,5});
	}
}
