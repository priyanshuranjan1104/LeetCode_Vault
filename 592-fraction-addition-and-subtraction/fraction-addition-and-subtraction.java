class Solution {
    public int GCD(int a,int b)   
    {
    if(b==0)   
    return a;     
    return GCD(b,a%b);
    }
    public String fractionAddition(String ex) {
        List<String> num=new ArrayList<>();
        List<String> den=new ArrayList<>();
        String n="";
        String d="";
        int i = 0;
    while(i<ex.length()){
    if(ex.charAt(i)=='/'){
        num.add(n);
        n = "";
        i++;
        while(i<ex.length()&&Character.isDigit(ex.charAt(i))){
            d+=ex.charAt(i);
            i++;
        }
        if(!d.isEmpty()){
            den.add(d);
            d="";
        }
    }
    if (i<ex.length()&&(ex.charAt(i)=='-'||ex.charAt(i)=='+')){
        n+=ex.charAt(i);
        i++;
    }else if(i<ex.length()) {
        n+=ex.charAt(i);
        i++;
    }
    }
    if(!n.isEmpty()){
    num.add(n);
    }
    int lcm=Integer.parseInt(den.get(0));
    int g=lcm;
    for(int j=1;j<den.size();j++){
        int mul=Integer.parseInt(den.get(j));
        g=GCD(g,mul);
        lcm=(lcm*mul)/g;
    }
    int sum=0;
    for(int j=0;j<num.size();j++){
        int denominator=Integer.parseInt(den.get(j));
        sum+=Integer.parseInt(num.get(j))*(lcm/denominator);
    }
    int frac=GCD(Math.abs(sum),lcm);
    int numerator=sum/frac;
    int denominator=lcm/frac;
    if(denominator==1)
    return ""+numerator+"/1";
    else
    return ""+numerator+"/"+denominator;
    }
}