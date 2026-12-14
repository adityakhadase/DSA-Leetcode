class Solution {
    public boolean canConstruct(String ransomNote, String magazine) {
        HashMap< Character ,Integer> map =new HashMap<>();
        for(int i=0;i<magazine.length();i++){
            char ch=magazine.charAt(i);
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        for(int j=0;j<ransomNote.length();j++){
            char c=ransomNote.charAt(j);
            if(map.getOrDefault(c, 0) > 0){
                map.put(c,map.getOrDefault(c,0)-1);
            }else{
                return false;
            }
        }
        return true;

    }
}