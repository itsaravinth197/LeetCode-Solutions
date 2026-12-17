class Solution:
    def singleNumber(self, nums: list[int]) -> int:
        freq = {}

        for i in nums:
            freq[i] = freq.get(i, 0) + 1

        for i in freq:
            if freq[i] == 1:
                return i

# Synced seamlessly with LeetHub Pro
# Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
# Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna