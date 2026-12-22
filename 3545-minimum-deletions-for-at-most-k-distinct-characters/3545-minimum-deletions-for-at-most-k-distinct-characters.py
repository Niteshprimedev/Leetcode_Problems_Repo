class Solution:
    def minDeletion(self, s: str, k: int) -> int:
        # Frequencies and delete the char with minimum freq;

        chars_freq_map = Counter(s)

        chars_freq_arr = []

        min_del_ops = 0

        if len(chars_freq_map) <= k:
            return min_del_ops

        for key, value in chars_freq_map.items():
            chars_freq_arr.append(value)

        chars_freq_arr = sorted(chars_freq_arr)

        for idx_i in range(len(chars_freq_arr)):
            if len(chars_freq_arr) - idx_i == k:
                break
            
            min_del_ops += chars_freq_arr[idx_i]

        return min_del_ops