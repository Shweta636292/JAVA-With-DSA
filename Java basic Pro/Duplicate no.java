public static void main(String[] args) {
	    int arr[]={2,4,4,6,5,6,7,3,3,3};
	    
	    
	    for(int i=0; i<arr.length; i++){
	   
	   
	    boolean alreadyChecked=false;
	    
	    for(int j=0; j<i; j++){
	        if(arr[i]==arr[j]){
	           alreadyChecked=true;
	            break;
	        }
	    }
	        if(!alreadyChecked){
	        for(int j=i+1; j<arr.length; j++){
	            if(arr[i]==arr[j]){
	                alreadyChecked = true;
	            
	              System.out.println("duplicate no in the array:"+arr[i]); 
	              break;
	            }
	     
	     }   
	            
	        }
	    
}
}

class Solution {
    public boolean containsDuplicate(int[] nums) {

        for(int i = 0; i < nums.length; i++) {

            for(int j = i + 1; j < nums.length; j++) {

                if(nums[i] == nums[j]) {
                    return true;
                }
            }
        }

        return false;
    }
}

