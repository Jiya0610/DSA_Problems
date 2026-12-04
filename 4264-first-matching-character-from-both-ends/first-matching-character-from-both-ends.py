class Solution(object):
    def firstMatchingIndex(self, s):
        """
        :type s: str
        :rtype: int
        """
        j = len(s)-1
        for i in range(len(s)):
            if(s[i]==s[j]):
                return i
            
            else:
                j-=1
        return -1
