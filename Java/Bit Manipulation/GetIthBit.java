public class GetIthBit {
     public static int IthBit(int n, int i){
        int bitMask = 1<<i;
        if((n&bitMask )== 0){
            return 0;

        }else{
            return 1;

        }

    }

    public class ClearithBit {
    public static int IthBit(int n, int i){
        int bitMask = ~(1<<i);
        return n & bitMask ;
    }
}

public static int updateIthBit(int n, int i, int newBit){
    //if(newBit == 0){
      //  return ClearithBit( n , i);

    //}else{
    //    return SetIthBit(n, i);
  //  }
    n =  ClearithBit(n, i);
  int bitMask = newBit<<i;
  return n | bitMask;
}

    public static void main(String args[]){
       System.out.println(updateIthBit(10, 2, 1));

    }
}
