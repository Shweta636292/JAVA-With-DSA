	public static void main(String[] args) {
	    int arr[]={2,3,4,5,4,4,5};
	    int target=5;
	    int count=0;
	    for(int i=0; i<arr.length; i++){
	        if(arr[i]==target){
	            count++;
	        }
	    }
		System.out.println("count of repeted digit:"+count);
	}