class Solution {
    public String intToRoman(int num) {
        StringBuilder sb=new StringBuilder();
        int nums=num;
        while(nums>0){
            if(nums>=1000){
                nums-=1000;
                sb.append("M");
            }
            else if(nums>=900){
                nums-=900;
                sb.append("CM");
            }
            else if(nums>=500){
                nums-=500;
                sb.append("D");
            }
            else if(nums>=400){
                nums-=400;
                sb.append("CD");
            }
            else if(nums>=100){
                nums-=100;
                sb.append("C");
            }
            else if(nums>=90){
                nums-=90;
                sb.append("XC");
            }
            else if(nums>=50){
                nums-=50;
                sb.append("L");
            }
            else if(nums>=40){
                nums-=40;
                sb.append("XL");
            }
            
            else if(nums>=10){
                nums-=10;
                sb.append("X");
            }
            else if(nums>=9){
                nums-=9;
                sb.append("IX");
            }
            else if(nums>=5){
                nums-=5;
                sb.append("V");
            }
            else if(nums>=4){
                nums-=4;
                sb.append("IV");
            }
            else if(nums>=1){
                nums-=1;
                sb.append("I");
            }
        }
        return sb.toString();
    }
}