class Solution {
    public int solution(int n, int m, int[] section) {
        int answer = 0, index = 0;
        for(int i =0;i<section.length;i++){
            if(section[i] < index){
                continue;
            }else{
                answer++;
                index = section[i] + m;
            }
        }
        return answer;
    }
}