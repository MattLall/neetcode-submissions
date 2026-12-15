class Solution {
    public String minWindow(String s, String t) {
        if (t.length() > s.length()) {
            return "";
        }

        HashMap<Character, Integer> tMap = new HashMap<>();
        HashMap<Character, Integer> sMap = new HashMap<>();
        String out = "";

        for (int i = 0; i < t.length(); i++) {
            tMap.put(t.charAt(i),tMap.getOrDefault(t.charAt(i),0)+1);
            sMap.put(s.charAt(i),sMap.getOrDefault(s.charAt(i),0)+1);
        }

        int l = 0, r = t.length()-1;

        while (r < s.length()) {
            int matches = 0;
            
            
            for (int i = 0; i < t.length(); i++) {
                char c = t.charAt(i);
                // System.out.println(c);
                if (tMap.get(c) == sMap.getOrDefault(c, -1)) {
                    // System.out.println("Match "+c);
                    matches++;
                } else {
                    // break;
                }
            }
            String substring = s.substring(l,r+1);
            // System.out.println(s.charAt(r));
            //    System.out.println(substring);
            //    System.out.println(matches);
            if (matches == t.length()) {
                
                if (out.isEmpty()) {
                    out = substring;
                } else if (substring.length() < out.length()) {
                    out = substring;
                }
                char lChar = s.charAt(l);

                sMap.put(lChar, sMap.get(lChar) - 1);
                l++;
            } else {
                r++;
                if(r<s.length()){

                char rChar = s.charAt(r);
                sMap.put(rChar, sMap.getOrDefault(rChar, 0) + 1);
                }
            }
        }

        return out;
    }
}
