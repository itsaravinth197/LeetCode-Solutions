import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    public long countNonDecreasingSubarrays(int[] nums, int k) {
            int n = nums.length;
                    long totalSubarrays = 0;
                            long currentCost = 0;

                                    Deque<Integer> dq = new ArrayDeque<>();

                                            int r = n - 1;
                                                    for (int l = n - 1; l >= 0; l--) {
                                                                while (!dq.isEmpty() && nums[dq.peekLast()] <= nums[l]) {
                                                                                int poppedIdx = dq.pollLast();
                                                                                                int nextBoundary = dq.isEmpty() ? r + 1 : dq.peekLast();
                                                                                                                long count = nextBoundary - poppedIdx;

                                                                                                                                currentCost += count * (nums[l] - nums[poppedIdx]);
                                                                                                                                            }
                                                                                                                                                        dq.addLast(l);

                                                                                                                                                                    while (currentCost > k) {
                                                                                                                                                                                    int maxIdx = dq.peekFirst();
                                                                                                                                                                                                    currentCost -= (nums[maxIdx] - nums[r]);

                                                                                                                                                                                                                    if (maxIdx == r) {
                                                                                                                                                                                                                                        dq.pollFirst();
                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                        r--;
                                                                                                                                                                                                                                                                                    }

                                                                                                                                                                                                                                                                                                totalSubarrays += (r - l + 1);
                                                                                                                                                                                                                                                                                                        }

                                                                                                                                                                                                                                                                                                                return totalSubarrays;
                                                                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                                                                    }