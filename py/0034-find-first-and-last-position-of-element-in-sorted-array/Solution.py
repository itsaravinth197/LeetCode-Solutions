class Solution:
    def searchRange(self, nums: list[int], target: int) -> list[int]:

        low = 0
        high = len(nums) - 1
        first = -1

        while low <= high:
            mid = (low + high) // 2

            if nums[mid] == target:
                first = mid
                high = mid - 1

            elif nums[mid] > target:
                high = mid - 1

            else:
                low = mid + 1

        low = 0
        high = len(nums) - 1
        last = -1

        while low <= high:
            mid = (low + high) // 2

            if nums[mid] == target:
                last = mid
                low = mid + 1

            elif nums[mid] > target:
                high = mid - 1

            else:
                low = mid + 1

        return [first, last]

# Synced seamlessly with LeetHub Pro
# Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
# Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna