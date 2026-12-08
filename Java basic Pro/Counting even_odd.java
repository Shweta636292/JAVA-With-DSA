public static void main(String[] args) {
	    int arr[]={10,20,10,45,35,60,100,56};
	    int even=0;
	    int odd=0;
	    for(int i=0; i<arr.length; i++){
	        if(arr[i]%2==0){
	            even++;
	       }else{
	            odd++;
	    }
	    }     
	    
		System.out.println("count of even numbers in the array:"+even);
			System.out.println("count of odd numbers in the array:"+odd);
		}