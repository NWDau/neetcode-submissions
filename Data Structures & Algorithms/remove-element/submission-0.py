class Solution:
    def removeElement(self, nums: List[int], val: int) -> int:
        k = 0
        max = 0
        for num in nums[:]:
            k += 1
            if num == val:
                nums.remove(val)
                max += 1;
        k -= max
        return k