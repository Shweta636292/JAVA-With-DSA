public static void main(String[] args) {

        int arr[][] ={
            
         {2, 3, 4,4,5},
         {2,3,4,5,6}
        };
       int max=0;

        for(int i = 0; i <arr.length; i++) {
         int total=0;
            for(int j = 0; j <arr[i].length; j++) {
              total=total+arr[i][j];
                if(total>max) {
                    max=total;
                }
            }

    
                System.out.println(max);
    
        }
    }