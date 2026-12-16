class Solution {
    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
        HashSet<String> hs=new HashSet<>(wordList);
        Queue<String> q=new LinkedList<>();
        q.offer(beginWord);
        if(!hs.contains(endWord)) return 0;
        hs.remove(beginWord);
        int c=0;
        while(!q.isEmpty()){
            int s=q.size();
            for(int k=0;k<s;k++){
                String word=q.poll();
                char[] w=word.toCharArray();
                if(word.equals(endWord)) return c+1;
                for(int i=0;i<w.length;i++){
                    char org=w[i];
                    for(int ch='a';ch<='z';ch++){
                        w[i]=(char) ch;
                        if(hs.contains(new String(w))) {
                            q.add(new String(w));
                            hs.remove(new String(w));
                        }
                    }
                    w[i]=org;
                }
            }
            
            c++;
        } 
        return 0;
    }
}