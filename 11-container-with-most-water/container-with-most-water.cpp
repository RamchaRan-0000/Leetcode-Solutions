class Solution {
public:
    int maxArea(vector<int>& height) {
        int lp=0;
        int rp=height.size()-1;
        int currArea=0;        
        int maxArea=0;
        while(lp<rp){
            int w=rp-lp;
            int ht = min(height[lp],height[rp]);
            currArea = w*ht;
            maxArea= max(currArea,maxArea);
            (height[lp]<height[rp]) ?  lp++ : rp--;

        }

        return maxArea;
    }
};