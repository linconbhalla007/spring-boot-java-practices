package com.example.test_api_project.may_2025.basic_java;

public class BinaryRearrange {
    public static void main(String[] args) {
        String str = "10000111111111111111111000101010000101010000001101010011100101010";
        String result = BinaryNumber.getArrangment(str);
        System.out.println("----"+result);

    }
}

class BinaryNumber{
    //ip:  1001011100110011000010010
    //o/p: 0110001111000001111110000000

    public static String getArrangment(String input){
        int count0 =0 , count1=0;
        for(char c : input.toCharArray()){
            if(c=='0'){
                count0++;
            } else if (c=='1') {
                count1++;
            }
        }
        //System.out.println("COunt0:-"+count0+"---count1:-"+count1);

        StringBuilder sb = new StringBuilder();
        int grouping =1;
        boolean useZero = true;

        while (count0>0||count1>0){
            int useCount = Math.min(grouping,useZero?count0:count1);
            if(useCount==0)
                break;

            for(int i=0;i<useCount;i++){
                sb.append(useZero?'0':'1');
            }

            if(useZero){
                count0 -= useCount;
            }else {
                count1 -=useCount;
            }
            useZero =!useZero;
            grouping++;
        }

        for (int i = 0; i < count0; i++) sb.append('0');
        for (int i = 0; i < count1; i++) sb.append('1');

        return sb.toString();
    }
}
