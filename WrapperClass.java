package employeeApp;

public class WrapperClass {
	public static void main(String[] args) {
		int ar[] = { 4, 6,2,2, 7, 9, 2, 3, 8, 61, 1 };
		int target = 2;
		// int ans=linearSearch1(ar,target);
		boolean ans = linearSearch1(ar, target);
		System.out.println(ans);
		System.out.println(linearSearch2(ar));
		System.out.println(linearSearch3(ar));
		System.out.println(linearSearch4(ar,2));
		String str="umesh";
		char target1='e';
		//System.out.println(linearSearch5(str,target1));
		System.out.println(linearSearch6(str,target1,str.length()-1,0));
		System.out.println(linearSearch7(str,target1,2,4));
	}

	public static int linearSearch(int ar[], int target,int start,int end) {
		if (ar.length == 0) {
			return -1;
		}
		for (int index = 0; index < ar.length; index++) {
			if (target == ar[index]) {
		//		return count;
			}
		}
		return -1;

	}

	public static boolean linearSearch1(int ar[], int target) {
		if (ar.length == 0) {
			return false;
		}
		for (int index = 0; index < ar.length; index++) {
			if (target == ar[index]) {
				return true;
			}
		}
		return false;

	}

	public static int linearSearch2(int ar[]) {
		if (ar.length == 0) {
			return -1;
		}
		int min = Integer.MAX_VALUE;
		for (int index = 0; index < ar.length; index++) {
			if (min > ar[index]) {
				min = ar[index];
				// return min;
			}

		}
		return min;

	}
	public static int linearSearch3(int ar[]) {
		if (ar.length == 0) {
			return -1;
		}
		int max = Integer.MIN_VALUE;
		for (int index = 0; index < ar.length; index++) {
			if (max < ar[index]) {
				max = ar[index];
				// return min;
			}

		}
		return max;

	}
	public static int linearSearch4(int ar[],int target) {
		if (ar.length == 0) {
			return -1;
		}
		int count = 0;
		for (int index=0;index<ar.length;index++) {
			if (target ==ar[index]) {
				count++;
			}

		}
		return count;
		
	}
	public static int linearSearch5(String str,char target) {
		if (str.length() == 0) {
			return -1;
		}
		
		for (int index=0;index<str.length();index++) {
			if (target ==str.charAt(index)) {
				return index;
			}

		}
		return -1;
		
}
	public static int linearSearch6(String str,char target,int start,int end) {
		if (str==null||str.length() == 0) {
			return -1;
		}
		
		for (int index=start;index>=end;index--) {
			if (target ==str.charAt(index)) {
				return index;
			}

		}
		return -1;
		
}
	public static int linearSearch7(String str,char target,int start,int end) {
		if (str==null||str.length() == 0) {
			return -1;
		}
		
		for (int index=start;index<=end;index++) {
			if (target ==str.charAt(index)) {
				return index;
			}

		}
		return -1;
		
}
	}