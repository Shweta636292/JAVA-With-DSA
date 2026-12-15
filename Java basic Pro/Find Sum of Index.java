public static void main(String[] args) {
	    int arr[]={10,20,30,40};
	    int target=30;
	    for(int i=0; i<arr.length; i++){
	        for(int j=i+1; j<arr.length; j++){
	            int sum=arr[i]+arr[j];
	            if(sum==target){
	                System.out.println(i+" "+j);
	            }
	        }
	    }
	    
	}      
