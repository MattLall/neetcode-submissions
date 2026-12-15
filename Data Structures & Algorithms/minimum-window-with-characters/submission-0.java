class Solution {
    public String minWindow(String s, String t) {
        if(t.length()>s.length()){
            return "";
        }
        if(s.equals(t)){
            return t;
        }
        HashMap<Character,Integer> tMap = new HashMap<>();
        HashMap<Character,Integer> sMap = new HashMap<>();
        String out = "";
        for(int i = 0;i<t.length();i++){
            char c = t.charAt(i);
            tMap.put(c,tMap.getOrDefault(c,0)+1);
        }


        int l=0,r=0;

        while(r<s.length()){


            // if(r-l<t.length()){
            //     r++;
            //     continue;
            // }

            int matches=0;

            for(int i = 0;i<t.length();i++){
                char c = t.charAt(i);
                if(tMap.get(c)==sMap.getOrDefault(c,-1)){
                    matches++;
                    System.out.println("Match for "+c);
                    // System.out.println(tMap.get(c)+" " + sMap.get(c));
                }else{
                    // break;
                }
            }
            System.out.println(matches);
            if(matches==t.length()){
                System.out.println(s.substring(l,r));
                if(out.isEmpty()){
                    out=s.substring(l,r);
                }else if(s.substring(l,r).length()<out.length()){
                    out=s.substring(l,r);
                }
                System.out.println("Shrink");
                char lChar=s.charAt(l);
                // System.out.println("Removing " + lChar);
                sMap.put(lChar,tMap.getOrDefault(lChar,0)-1);
                l++;
            }else{
                System.out.println("grow");
                char rChar = s.charAt(r);
            sMap.put(rChar,sMap.getOrDefault(rChar,0)+1);
            System.out.println(rChar);
                r++;
            }
        }


        return out;

    }
}
