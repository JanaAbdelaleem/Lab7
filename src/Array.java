
public class Array {
	private static int [] A ;
	public Array() {
		A = new int [100];
	}
	public void setArray(int[]v) {
		A=v;
	}
	public int OCCUR(int k) {
		int count =0;
		for(int i=0;i<A.length-1;i++)
			if(A[i]== k) count++;
		return count;
	}

}
