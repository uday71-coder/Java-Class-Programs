import java.util.ArrayList;
public class ArrayList1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<Integer> al = new ArrayList<Integer>();  // empty arraylist created
		al.add(10);
		al.add(20);
		al.add(30);
		al.add(40);
		al.add(60);
		
		System.out.println("al: " + al);
		al.remove(1);
		System.out.println("after delete al: " + al);
		
		//for each loop
		for(Integer i : al) {
			System.out.println(i);
		}
		
		System.out.println("value at 1 index: " + al.get(1));


	}

}
