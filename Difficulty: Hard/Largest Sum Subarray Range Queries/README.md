<h2><a href="https://www.geeksforgeeks.org/problems/largest-sum-contiguous-subarray-in-range-1587115620/1?source=explore">Largest Sum Subarray Range Queries</a></h2><h3>Difficulty Level : Difficulty: Hard</h3><hr><div class="problems_problem_content__Xm_eO" style="--text-color: var(--problem-text-color);"><p><span style="font-size: 18px;">Given an array <strong>arr[]</strong>&nbsp; and a list of queries <strong>queries[][]</strong>. Each query can be one of the following two types:</span></p><ul><li><span style="font-size: 18px;">Update Query: [1, index, value] --&gt; Update the element at position index in the array to the given value.</span></li><li><span style="font-size: 18px;">Range Query: [2, L, R] --&gt; Compute and return the maximum sum of any subarray within the&nbsp; subarray from index L to R (inclusive).</span></li></ul><p><span style="font-size: 18px;">Process all queries sequentially and return a list containing the results of all Type 2&nbsp;queries.</span></p><p><span style="font-size: 18px;"><strong>Note: </strong>All operations follow 0-based indexing.</span></p><p><span style="font-size: 18px;"><strong>Examples :</strong></span></p><pre><span style="font-size: 18px;"><strong>Input:</strong> arr[] = [-2, -3, 4, -1, -2, 1, 5, -3], queries[][] = [[2, 4, 7], [1, 0, 10], [2, 0, 2]]
<strong>Output:</strong> [6, 11]
<strong>Explanation:</strong>
For the first query [2, 4, 7]:
The range is [-2, 1, 5, -3].
The maximum subarray sum is 6, obtained from subarray [1, 5].

For the second query [1, 0, 10]:
The updated array becomes: [10, -3, 4, -1, -2, 1, 5, -3]

For the third query [2, 0, 2]:
The range is [10, -3, 4].
The maximum subarray sum is 11, obtained from subarray [10, -3, 4].</span></pre><pre><span style="font-size: 18px;"><strong>Input: </strong>arr[] = [-5, -2, -8, 3, -1]<strong>, </strong>queries[][] = [[2, 0, 2], [2, 3, 4]]
<strong>Output: </strong>[-2, 3]
<strong>Explanation:</strong>
For the first query [2, 0, 2]:
The range is [-5, -2, -8].
The maximum subarray sum is -2, obtained from subarray [-2].

For the second query [2, 3, 4]:
The range is [3, -1].
The maximum subarray sum is 3, obtained from subarray [3].</span></pre></div><br><p><span style=font-size:18px><strong>Topic Tags : </strong><br><code>Segment-Tree</code>&nbsp;<code>Advanced Data Structure</code>&nbsp;<code>Kadane</code>&nbsp;