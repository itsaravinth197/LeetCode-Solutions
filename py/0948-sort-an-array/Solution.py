class Solution:
    def sortArray(self, nums: list[int]) -> list[int]:
        
        def merge_sort(arr):
            if len(arr) <= 1:
                return arr

            mid = len(arr) // 2

            left = merge_sort(arr[:mid])
            right = merge_sort(arr[mid:])

            return merge(left, right)


        def merge(left, right):
            r = []
            i = j = 0

            while i < len(left) and j < len(right):
                if left[i] <= right[j]:
                    r.append(left[i])
                    i += 1
                else:
                    r.append(right[j])
                    j += 1

            r.extend(left[i:])
            r.extend(right[j:])

            return r
        return merge_sort(nums)
