# DSA — Top Must-Ask Interview Questions (Very High Priority)

> Based on analysis of all **298 files / 20 topics** in `src/main/java/com/dsa`.
>
> **Legend:** ✅ = already implemented in your repo (file shown) · ❌ = **gap**, not in repo, must practise
>
> **Update:** every ❌ gap below is now implemented with detailed Javadoc in `com.dsa.ds21gaps` (`_01`–`_77`, see its `package-info.java` for the index). Run any class's `main` to see PASS/FAIL self-checks.
> **Priority:** 🔴 P0 = asked in almost every product-company loop · 🟠 P1 = very frequently asked
> LC = LeetCode problem number, GFG = GeeksforGeeks classic.

---

## 0. Coverage Snapshot

| # | Topic (package) | Files | Coverage of must-ask set | Biggest gaps |
|---|---|---|---|---|
| 1 | Arrays (`ds4array`) | 31 | 🟢 Strong | Product Except Self, 3Sum (unsorted), Container With Most Water, Next Permutation |
| 2 | Searching / Binary Search (`ds5searching`) | 19 | 🟢 Strong | Min in Rotated Array, Search 2D Matrix (LC 74) |
| 3 | Sorting (`ds6sorting`) | 23 | 🟢 Strong | Insert Interval, Merge Sorted Array in-place |
| 4 | Hashing (`ds8hashing`) | 13 | 🟢 Strong | Group Anagrams, Top K Frequent |
| 5 | Strings (`ds9string`) | 11 | 🟡 Medium | **KMP**, **Min Window Substring**, **Longest Palindromic Substring**, Group Anagrams |
| 6 | Linked List (`ds10linkedlist`) | 28 | 🟢 Strong | Add Two Numbers, Sort List, Merge K Sorted Lists, Reorder List |
| 7 | Stack (`ds11stack`) | 18 | 🟢 Strong | Queue using Stacks, Daily Temperatures (same as NGE) |
| 8 | Queue / Deque (`ds12queue`, `ds13dequeue`) | 13 | 🟢 Strong | — |
| 9 | Binary Tree (`ds14tree`) | 24 | 🟢 Strong | **Max Path Sum**, Symmetric Tree, Path Sum, Boundary Traversal |
| 10 | BST (`ds15bst`) | 15 | 🟢 Strong | LCA in BST, Sorted Array → BST |
| 11 | Heap (`ds16heap`) | 9 | 🟡 Medium | **Top K Frequent**, Merge K Sorted **Lists**, Task Scheduler |
| 12 | Graph (`ds17graph`) | 22 | 🟢 Strong | **Union-Find (DSU)**, **Kruskal**, Bipartite, Clone Graph, Word Ladder |
| 13 | Greedy (`ds18greedy`) | 5 | 🟡 Medium | Jump Game, Min Platforms, Non-overlapping Intervals |
| 14 | Backtracking (`ds19backtracking`) | 4 | 🔴 Weak | **Subsets/Permutations (in recursion)**, **Combination Sum**, **Word Search**, Generate Parentheses |
| 15 | Dynamic Programming (`ds20dynamicprograming`) | 16 | 🟡 Medium | **Climbing Stairs**, **Partition Equal Subset Sum**, **Word Break**, **Unique Paths/Grid DP**, LPS, Max Product Subarray |
| 16 | Math (`ds1math`) | 12 | 🟢 Strong | — |
| 17 | Bit Manipulation (`ds2bitmagic`) | 10 | 🟡 Medium | **Single Number (XOR)**, **Count Set Bits**, Missing Number |
| 18 | Recursion (`ds3recursive`) | 16 | 🟢 Strong | — |
| 19 | Matrix (`ds7matrix`) | 7 | 🟢 Strong | Set Matrix Zeroes |
| 20 | **Trie** | 0 | 🔴 **Missing topic** | Implement Trie, Word Search II, Auto-complete |
| 21 | **Sliding Window / Two Pointers (as pattern)** | spread | 🟡 Medium | Longest Repeating Char Replacement, Min Window Substring |

---

## 1. Arrays — `ds4array`

| Pri | Question | LC / GFG | Status |
|---|---|---|---|
| 🔴 | Maximum Subarray Sum (**Kadane**) | LC 53 | ✅ `_05LargestSumSubarray`, `_24MaximumSumSubarray` |
| 🔴 | Best Time to Buy & Sell Stock (I & II) | LC 121 / 122 | ✅ `_16MaximumDifferenceProblemWithOrder`, `_19StockBuyAndSellProblemEfficient` |
| 🔴 | **Trapping Rain Water** | LC 42 | ✅ `_20/_21/_22TrappingRainWater_*` (know the two-pointer O(1) space version) |
| 🔴 | Majority Element (**Boyer–Moore Voting**) | LC 169 | ✅ `_27MajorityElement` |
| 🔴 | Move Zeroes | LC 283 | ✅ `_12MovesZerosToEnd` |
| 🔴 | Rotate Array by D (reversal algorithm) | LC 189 | ✅ `_14LeftRotateByD_Case_3` |
| 🔴 | Remove Duplicates from Sorted Array | LC 26 | ✅ `_11RemoveDuplicatesFromArray` |
| 🔴 | Prefix Sum / Equilibrium Index | LC 724 | ✅ `_03PrefixSumDemo`, `_04EquilibriumIndexOfArray` |
| 🟠 | Maximum Circular Subarray Sum | LC 918 | ✅ `_26MaximumCircularSumSubarray` |
| 🟠 | Leaders in Array | GFG | ✅ `_15LeadersInArrayProblem` |
| 🟠 | Max Sum of K Consecutive (fixed sliding window) | GFG | ✅ `_29MaximumSumOfKConsecutiveElements` |
| 🟠 | Subarray with Given Sum (non-negative, variable window) | GFG | ✅ `_30SubarrayWithGivenSum` |
| 🟠 | Max Consecutive 1s | LC 485 | ✅ `_23MaximumConsecutive1s` |
| 🔴 | **Product of Array Except Self** | LC 238 | ❌ |
| 🔴 | **Container With Most Water** | LC 11 | ❌ |
| 🔴 | **3Sum** (unsorted, with dedup) | LC 15 | ❌ (only sorted triplet exists) |
| 🟠 | Next Permutation | LC 31 | ❌ |
| 🟠 | Find Missing & Repeating Number | GFG | ❌ |

## 2. Searching / Binary Search — `ds5searching`

| Pri | Question | LC / GFG | Status |
|---|---|---|---|
| 🔴 | Binary Search (iterative + recursive) | LC 704 | ✅ `_01BinarySearchIterative`, `_02BinarySearchRecursive` |
| 🔴 | First & Last Occurrence / Count | LC 34 | ✅ `_03`, `_04`, `_05CountOccurrencesInSorted` |
| 🔴 | **Search in Rotated Sorted Array** | LC 33 | ✅ `_09SearchInSortedRotatedArray` |
| 🔴 | **Find Peak Element** | LC 162 | ✅ `_10FindAPeakElement` |
| 🔴 | **Median of Two Sorted Arrays** | LC 4 | ✅ `_13MedianOfTwoSortedArrays` |
| 🔴 | **Binary Search on Answer** — Koko Eating Bananas | LC 875 | ✅ `_17KokoEatingBanana` |
| 🔴 | **Allocate Min Pages / Split Array Largest Sum** | LC 410 | ✅ `_16AllocateMinimumPages` |
| 🔴 | Sqrt(x) | LC 69 | ✅ `_07SquareRoot` |
| 🔴 | Two Sum (sorted) — two pointers | LC 167 | ✅ `_11TwoSumInSortedArray` |
| 🟠 | Find the Duplicate Number (Floyd on array) | LC 287 | ✅ `_14/_15RepeatingElement*` |
| 🟠 | Search in Infinite Array | GFG | ✅ `_08SearchInInfiniteSizedArray` |
| 🔴 | **Find Minimum in Rotated Sorted Array** | LC 153 | ❌ |
| 🟠 | Search a 2D Matrix (fully sorted) | LC 74 | ❌ (LC 240 exists in matrix) |
| 🟠 | Capacity to Ship Packages / Aggressive Cows | LC 1011 / GFG | ❌ (same pattern as Koko) |

## 3. Sorting — `ds6sorting`

| Pri | Question | LC / GFG | Status |
|---|---|---|---|
| 🔴 | **Merge Sort** (and why stable, O(n log n)) | — | ✅ `_07MergeSort` |
| 🔴 | **Quick Sort + Lomuto / Hoare partition** | — | ✅ `_12`, `_13`, `_14` |
| 🔴 | **Kth Smallest / Largest (Quickselect)** | LC 215 | ✅ `_15KthElementInAnArray` |
| 🔴 | **Count Inversions** (merge-sort based) | GFG | ✅ `_10InversionsInAnArray` |
| 🔴 | **Sort Colors / Dutch National Flag** | LC 75 | ✅ `_19DutchNationalFlagProblem` |
| 🔴 | **Merge Overlapping Intervals** | LC 56 | ✅ `_20MergeOverlappingIntervals` |
| 🟠 | Min Platforms / Max Guests | GFG | ✅ `_21MeetingMaximumQuests` |
| 🟠 | Chocolate Distribution | GFG | ✅ `_17ChocolateDistributionProblem` |
| 🟠 | Union / Intersection of Sorted Arrays | GFG | ✅ `_08`, `_09` |
| 🟠 | Count Possible Triangles | LC 611 | ✅ `_23CountPossibleTriangles` |
| 🟠 | Bubble / Selection / Insertion (theory: stability, best/worst case) | — | ✅ `_03`, `_04`, `_05` |
| 🟠 | Comparable vs Comparator (Java) | — | ✅ `_02ComparableExample` |
| 🔴 | **Insert Interval** | LC 57 | ❌ |
| 🟠 | Merge Sorted Array in-place (from back) | LC 88 | ❌ |

## 4. Hashing — `ds8hashing`

| Pri | Question | LC / GFG | Status |
|---|---|---|---|
| 🔴 | **Two Sum** (unsorted) | LC 1 | ✅ `_06PairWithGivenSumInUnsortedArray` |
| 🔴 | **Subarray Sum Equals K** (prefix sum + map) | LC 560 | ✅ `_08SubarrayWithGivenSum`, `_09LongestSubarrayWithGivenSum` |
| 🔴 | **Longest Consecutive Sequence** | LC 128 | ✅ `_12LongestConsecutiveSubsequence` |
| 🔴 | Subarray with Zero Sum | GFG | ✅ `_07SubarrayWithZeroSum` |
| 🔴 | Contiguous Array (equal 0s and 1s) | LC 525 | ✅ `_10LongestSubArrayWithEqualsNoZeroAndOne` |
| 🟠 | Count Distinct in Every Window | GFG | ✅ `_13CountDistinctElementsInEveryWindow` |
| 🟠 | Implement HashMap (chaining / open addressing) | LC 706 | ✅ `_01MyHash` |
| 🟠 | Frequencies / Distinct / Union / Intersection | — | ✅ `_02`–`_05` |
| 🔴 | **Group Anagrams** | LC 49 | ❌ |
| 🔴 | **Top K Frequent Elements** | LC 347 | ❌ |
| 🟠 | Contains Duplicate (II) | LC 217 / 219 | ❌ |

## 5. Strings — `ds9string`

| Pri | Question | LC / GFG | Status |
|---|---|---|---|
| 🔴 | **Longest Substring Without Repeating Characters** | LC 3 | ✅ `_11LongestUniqueSubString` |
| 🔴 | Valid Anagram | LC 242 | ✅ `_03CheckForAnagram` |
| 🔴 | Valid Palindrome | LC 125 | ✅ `_01StringPalindromeCheck` |
| 🔴 | Reverse Words in a String | LC 151 | ✅ `_06ReverseWordsInAString` |
| 🔴 | First Unique Character | LC 387 | ✅ `_05LeftmostNonRepeatingCharacter` |
| 🟠 | Rotate String | LC 796 | ✅ `_09CheckIfStringsAreRotations` |
| 🟠 | Is Subsequence | LC 392 | ✅ `_02StringSubsequenceProblem` |
| 🟠 | Rabin–Karp | GFG | ✅ `_08RobinKarpAlgorithm` |
| 🟠 | Lexicographic Rank | GFG | ✅ `_10LexicographicRankOfAString` |
| 🔴 | **KMP pattern search (LPS array)** | LC 28 | ❌ (only naive + Rabin-Karp) |
| 🔴 | **Minimum Window Substring** | LC 76 | ❌ |
| 🔴 | **Longest Palindromic Substring** (expand around center) | LC 5 | ❌ |
| 🔴 | **Group Anagrams** | LC 49 | ❌ |
| 🟠 | Longest Repeating Character Replacement | LC 424 | ❌ |
| 🟠 | Longest Common Prefix | LC 14 | ❌ |
| 🟠 | String to Integer (atoi) — edge cases | LC 8 | ❌ |

## 6. Linked List — `ds10linkedlist`

| Pri | Question | LC / GFG | Status |
|---|---|---|---|
| 🔴 | **Reverse Linked List** (iterative + recursive) | LC 206 | ✅ `_08`, `_09`, `_10` |
| 🔴 | **Middle of Linked List** (slow/fast) | LC 876 | ✅ `_06MiddleOfLinkedList` |
| 🔴 | **Remove Nth Node from End** | LC 19 | ✅ `_07NthNodeFromLast` |
| 🔴 | **Detect Cycle (Floyd)** | LC 141 | ✅ `_14LoopDetection_Approach_*` |
| 🔴 | **Start of Cycle / Remove Loop / Loop Length** | LC 142 | ✅ `_15`, `_16`, `_17` |
| 🔴 | **Merge Two Sorted Lists** | LC 21 | ✅ `_24MergeTwoSortedLinkedLists` |
| 🔴 | **Palindrome Linked List** | LC 234 | ✅ `_25PalindromeLinkedList` |
| 🔴 | **Intersection of Two Lists** | LC 160 | ✅ `_20IntersectionPointOfTwoLinkedList` |
| 🔴 | **Reverse Nodes in K-Group** | LC 25 | ✅ `_12`, `_13ReverseLinkedListAroundSizeK*` |
| 🔴 | **Copy List with Random Pointer** | LC 138 | ✅ `_22CloneLinkedListWithRandomPointer` |
| 🔴 | **LRU Cache** (HashMap + DLL) | LC 146 | ✅ `_23LRUCache` |
| 🟠 | Swap Nodes in Pairs | LC 24 | ✅ `_21PairwiseSwapNodesOfLinkedList` |
| 🟠 | Odd Even / Segregate | LC 328 | ✅ `_19SegregateEvenAndOddNodes` |
| 🟠 | Delete Node given only pointer | LC 237 | ✅ `_18DeleteNodeWithOnlyPointerGivenToIt` |
| 🟠 | Remove Duplicates from Sorted List | LC 83 | ✅ `_11` |
| 🔴 | **Add Two Numbers** | LC 2 | ❌ |
| 🔴 | **Merge K Sorted Lists** | LC 23 | ❌ (you have arrays version in heap) |
| 🟠 | Sort List (merge sort on LL) | LC 148 | ❌ |
| 🟠 | Reorder List | LC 143 | ❌ |
| 🟠 | LFU Cache | LC 460 | ❌ |

## 7. Stack — `ds11stack`

| Pri | Question | LC / GFG | Status |
|---|---|---|---|
| 🔴 | **Valid Parentheses** | LC 20 | ✅ `_04BalancedParenthesis` |
| 🔴 | **Min Stack** (O(1) getMin, incl. O(1) space trick) | LC 155 | ✅ `_13`, `_14StackWithGetMinimumOptimised` |
| 🔴 | **Next Greater Element** (monotonic stack) | LC 496 / 503 | ✅ `_10NextGreaterElement` |
| 🔴 | **Stock Span** / Previous Greater | LC 901 | ✅ `_08`, `_09` |
| 🔴 | **Largest Rectangle in Histogram** | LC 84 | ✅ `_11MaximumAreaOfHistogram` |
| 🔴 | **Maximal Rectangle** (binary matrix) | LC 85 | ✅ `_12LargestRectangleWithAllOnesInAMatrix` |
| 🟠 | Evaluate Reverse Polish Notation | LC 150 | ✅ `_16EvaluationOfPostfix` |
| 🟠 | Infix → Postfix / Prefix | GFG | ✅ `_15`, `_17`, `_18` |
| 🟠 | K Stacks in an Array | GFG | ✅ `_06KStacksUsingArray` |
| 🔴 | **Implement Queue using Stacks** | LC 232 | ❌ (reverse exists) |
| 🟠 | Daily Temperatures | LC 739 | ❌ (NGE variant — easy add) |
| 🟠 | Asteroid Collision | LC 735 | ❌ |

## 8. Queue / Deque — `ds12queue`, `ds13dequeue`

| Pri | Question | LC / GFG | Status |
|---|---|---|---|
| 🔴 | **Sliding Window Maximum** (monotonic deque) | LC 239 | ✅ `_04MaximumsOfAllSubarraysOfSizeK`, `_06PrintMaxInKWindow` |
| 🔴 | **Gas Station / First Circular Tour** | LC 134 | ✅ `_05FirstCircularTourSingleLoop` |
| 🔴 | **Implement Stack using Queues** | LC 225 | ✅ `ds12queue._03`, `_04` |
| 🟠 | Circular Queue implementation | LC 622 | ✅ `_01QueueUsingArray` |
| 🟠 | Design Deque | LC 641 | ✅ `_02DequeueEfficientImpl` |
| 🟠 | Generate numbers with given digits | GFG | ✅ `_06GenerateNumbersWithGivenDigits` |

## 9. Binary Tree — `ds14tree`

| Pri | Question | LC / GFG | Status |
|---|---|---|---|
| 🔴 | **Inorder / Preorder / Postorder** (recursive + iterative) | LC 94 / 144 / 145 | ✅ `_00`, `_18`, `_19` |
| 🔴 | **Level Order Traversal** | LC 102 | ✅ `_02LevelOrderTraversal` |
| 🔴 | **Zigzag / Spiral Traversal** | LC 103 | ✅ `_12TreeTraversalInSpiralForm` |
| 🔴 | **Max Depth / Height** | LC 104 | ✅ `_01HeightOfTheTree` |
| 🔴 | **Balanced Binary Tree** | LC 110 | ✅ `_08CheckForBalancedBinaryTree` |
| 🔴 | **Diameter of Binary Tree** | LC 543 | ✅ `_13DiameterOfBinaryTree` |
| 🔴 | **Lowest Common Ancestor** | LC 236 | ✅ `_14FindingLCAInBinaryTree` |
| 🔴 | **Left / Right View** | LC 199 | ✅ `_05`, `_06` |
| 🔴 | **Construct Tree from Inorder + Preorder** | LC 105 | ✅ `_11...Optimised` |
| 🔴 | **Serialize & Deserialize** | LC 297 | ✅ `_17SerializeAndDeserializeABinaryTree` |
| 🔴 | **Invert / Mirror Tree** | LC 226 | ✅ `_20ConvertABinaryTreeIntoItsMirrorTree` |
| 🟠 | Max Width of Binary Tree | LC 662 | ✅ `_09MaxWidthOfTree` |
| 🟠 | All Nodes at Distance K | LC 863 | ✅ `_01NodeAtDistanceK` (⚠ only downward from root — practise the LC 863 version from any target node) |
| 🟠 | Burn Tree / Time to Infect | LC 2385 | ✅ `_15BurnABinaryTreeFromLeaf` |
| 🟠 | Count Nodes in Complete Tree (O(log² n)) | LC 222 | ✅ `_16` |
| 🟠 | Binary Tree → DLL / Flatten | LC 114 | ✅ `_10BinaryTreeToDoubleLinkedList` |
| 🔴 | **Binary Tree Maximum Path Sum** | LC 124 | ❌ |
| 🔴 | **Same Tree / Symmetric Tree** | LC 100 / 101 | ❌ |
| 🟠 | Path Sum I / II | LC 112 / 113 | ❌ |
| 🟠 | Boundary Traversal | GFG | ❌ |
| 🟠 | Subtree of Another Tree | LC 572 | ❌ |

## 10. BST — `ds15bst`

| Pri | Question | LC / GFG | Status |
|---|---|---|---|
| 🔴 | **Validate BST** | LC 98 | ✅ `_08CheckForBST` |
| 🔴 | **Kth Smallest in BST** | LC 230 | ✅ `_07KthSmallestElement` |
| 🔴 | **Insert / Delete / Search in BST** | LC 701 / 450 / 700 | ✅ `_01`, `_02`, `_03` |
| 🔴 | Floor / Ceil in BST | GFG | ✅ `_04`, `_05` |
| 🔴 | **Recover BST (two swapped nodes)** | LC 99 | ✅ `_09CorrectBSTWithTwoSwap` |
| 🟠 | Two Sum IV in BST | LC 653 | ✅ `_10PairSumInBST` |
| 🟠 | Vertical Order / Top / Bottom View | LC 987 / GFG | ✅ `_12`, `_13`, `_14` |
| 🟠 | Ceiling on left side (TreeSet) | GFG | ✅ `_06` |
| 🔴 | **LCA in BST** | LC 235 | ❌ |
| 🟠 | Convert Sorted Array to BST | LC 108 | ❌ |
| 🟠 | BST Iterator | LC 173 | ❌ |

## 11. Heap / Priority Queue — `ds16heap`

| Pri | Question | LC / GFG | Status |
|---|---|---|---|
| 🔴 | **Implement Min-Heap** (insert, extract, heapify) | — | ✅ `_01MinHeap` |
| 🔴 | **Build Heap in O(n)** + **Heap Sort** | — | ✅ `_02`, `_03` |
| 🔴 | **Kth Largest / K Largest Elements** | LC 215 | ✅ `_06KLargestElements` |
| 🔴 | **Find Median from Data Stream** (two heaps) | LC 295 | ✅ `_09MedianOfStream` |
| 🔴 | **Merge K Sorted Arrays** | GFG | ✅ `_08MergeKSortedArray` |
| 🟠 | Sort K-Sorted Array | GFG | ✅ `_04` |
| 🟠 | K Closest Elements | LC 658 | ✅ `_07KClosestElements` |
| 🔴 | **Top K Frequent Elements** | LC 347 | ❌ |
| 🔴 | **Merge K Sorted Lists** | LC 23 | ❌ |
| 🟠 | K Closest Points to Origin | LC 973 | ❌ |
| 🟠 | Task Scheduler | LC 621 | ❌ |

## 12. Graph — `ds17graph`

| Pri | Question | LC / GFG | Status |
|---|---|---|---|
| 🔴 | **BFS / DFS** (incl. disconnected graph) | — | ✅ `_03`, `_04`, `_06`, `_07`, `_08` |
| 🔴 | **Number of Islands** | LC 200 | ✅ `_05NoOfIslands` |
| 🔴 | **Rotting Oranges** (multi-source BFS) | LC 994 | ✅ `_18MinimumTimeRequiredToRotAllOranges` |
| 🔴 | **Detect Cycle** — undirected & directed | GFG | ✅ `_10`, `_11` |
| 🔴 | **Topological Sort** (Kahn + DFS) → **Course Schedule I/II** | LC 207 / 210 | ✅ `_12`, `_13` |
| 🔴 | **Dijkstra** → Network Delay Time | LC 743 | ✅ `_15DijkstraS_AlgorithmForShortestPath` |
| 🔴 | Shortest Path in Unweighted Graph | LC 1091 | ✅ `_09` |
| 🟠 | **Bellman–Ford** → Cheapest Flights within K Stops | LC 787 | ✅ `_17` |
| 🟠 | **Prim's MST** | LC 1584 | ✅ `_14` |
| 🟠 | Kosaraju (SCC) | GFG | ✅ `_16` |
| 🟠 | Bridges → Critical Connections / Articulation Points | LC 1192 | ✅ `_19`, `_20` |
| 🔴 | **Union-Find (DSU) with path compression + rank** | LC 547 / 684 | ❌ |
| 🔴 | **Kruskal's MST** | GFG | ❌ (needs DSU) |
| 🔴 | **Clone Graph** | LC 133 | ❌ |
| 🔴 | **Is Graph Bipartite** | LC 785 | ❌ |
| 🟠 | Word Ladder | LC 127 | ❌ |
| 🟠 | Surrounded Regions / Pacific Atlantic | LC 130 / 417 | ❌ |
| 🟠 | Floyd–Warshall | GFG | ❌ |

## 13. Greedy — `ds18greedy`

| Pri | Question | LC / GFG | Status |
|---|---|---|---|
| 🔴 | **Activity Selection / Non-overlapping Intervals** | LC 435 | ✅ `_02ActivitySelection` |
| 🔴 | **Fractional Knapsack** | GFG | ✅ `_03` |
| 🔴 | **Job Sequencing with Deadlines** | GFG | ✅ `_04JobSequence` |
| 🟠 | Huffman Coding | GFG | ✅ `_05HuffmanCoding` |
| 🟠 | Min Coins (greedy — and *why it fails* for arbitrary denominations) | GFG | ✅ `_01MinNoOfCoin` |
| 🔴 | **Jump Game I** | LC 55 | ❌ |
| 🟠 | Minimum Platforms | GFG | ❌ (similar to `ds6sorting._21`) |
| 🟠 | Candy / Assign Cookies | LC 135 / 455 | ❌ |

## 14. Backtracking — `ds19backtracking` (+ `ds3recursive`)

| Pri | Question | LC / GFG | Status |
|---|---|---|---|
| 🔴 | **Subsets / Power Set** | LC 78 | ✅ `ds3recursive._07GenerateSubsets` |
| 🔴 | **Permutations** | LC 46 | ✅ `ds3recursive._11PrintingAllPermutations` |
| 🔴 | **Letter Combinations of Phone Number** | LC 17 | ✅ `ds3recursive._16PossibleWordsFromPhoneDigits` |
| 🔴 | **N-Queens** | LC 51 | ✅ `_03NQueenProblem` |
| 🔴 | **Sudoku Solver** | LC 37 | ✅ `_04SudokuProblem` |
| 🟠 | Rat in a Maze | GFG | ✅ `_02RatInAMaze` |
| 🟠 | Subset Sum (count) | GFG | ✅ `ds3recursive._10_SubsetSumProblem` |
| 🔴 | **Combination Sum I / II** | LC 39 / 40 | ❌ |
| 🔴 | **Word Search** | LC 79 | ❌ |
| 🔴 | **Generate Parentheses** | LC 22 | ❌ |
| 🟠 | Subsets II / Permutations II (with duplicates) | LC 90 / 47 | ❌ |
| 🟠 | Palindrome Partitioning | LC 131 | ❌ |

## 15. Dynamic Programming — `ds20dynamicprograming`

| Pri | Question | LC / GFG | Status |
|---|---|---|---|
| 🔴 | Fibonacci (memo + tabulation) | LC 509 | ✅ `_01`, `_02` |
| 🔴 | **Longest Common Subsequence** | LC 1143 | ✅ `_03`, `_04` |
| 🔴 | **Coin Change** (min coins + number of ways) | LC 322 / 518 | ✅ `_06CoinChange_DP`, `_11MinimumCoinsToGetAValue` |
| 🔴 | **Edit Distance** | LC 72 | ✅ `_08EditDistance_DP` |
| 🔴 | **Longest Increasing Subsequence** (O(n²) **and** O(n log n)) | LC 300 | ✅ `_09` (verify you know the binary-search version) |
| 🔴 | **0/1 Knapsack** | GFG | ✅ `_13Knapsack` |
| 🔴 | **House Robber** | LC 198 | ✅ `_14HouseRobber` |
| 🔴 | **Jump Game II** (min jumps) | LC 45 | ✅ `_12MinimumJumps` |
| 🟠 | Maximum Cuts / Integer Break | LC 343 | ✅ `_10MaximumCuts` |
| 🔴 | **Climbing Stairs** | LC 70 | ❌ |
| 🔴 | **Partition Equal Subset Sum / Subset Sum DP** | LC 416 | ❌ |
| 🔴 | **Word Break** | LC 139 | ❌ |
| 🔴 | **Unique Paths / Minimum Path Sum (grid DP)** | LC 62 / 64 | ❌ |
| 🔴 | **Longest Palindromic Subsequence / Substring** | LC 516 / 5 | ❌ |
| 🔴 | **Maximum Product Subarray** | LC 152 | ❌ |
| 🟠 | House Robber II (circular) | LC 213 | ❌ |
| 🟠 | Decode Ways | LC 91 | ❌ |
| 🟠 | Target Sum | LC 494 | ❌ |
| 🟠 | Matrix Chain Multiplication / Burst Balloons | GFG / LC 312 | ❌ |

## 16. Math — `ds1math`

| Pri | Question | LC / GFG | Status |
|---|---|---|---|
| 🔴 | GCD (Euclid) / LCM | — | ✅ `_05`, `_06` |
| 🔴 | **Sieve of Eratosthenes** → Count Primes | LC 204 | ✅ `_10SieveOfEratosthenes` |
| 🔴 | **Pow(x, n)** — fast exponentiation (recursive + iterative) | LC 50 | ✅ `_11`, `_12IterativePower` |
| 🔴 | Palindrome Number | LC 9 | ✅ `_02` |
| 🟠 | Trailing Zeros in Factorial | LC 172 | ✅ `_04` |
| 🟠 | Prime check / Prime factors / Divisors in O(√n) | — | ✅ `_07`, `_08`, `_09` |
| 🟠 | Reverse Integer (overflow) | LC 7 | ❌ |

## 17. Bit Manipulation — `ds2bitmagic`

| Pri | Question | LC / GFG | Status |
|---|---|---|---|
| 🔴 | **Power of Two** (`n & (n-1)`) | LC 231 | ✅ `_09CheckNpowerOf2` |
| 🔴 | Set / Unset / Toggle / Check k-th bit | — | ✅ `_01`, `_02`, `_3`, `_04` |
| 🟠 | Swap without temp (XOR) | — | ✅ `_08` |
| 🔴 | **Single Number** (XOR) | LC 136 | ❌ |
| 🔴 | **Count Set Bits** (Brian Kernighan) / Counting Bits | LC 191 / 338 | ❌ |
| 🔴 | **Missing Number** | LC 268 | ❌ |
| 🟠 | Two odd-occurring numbers | LC 260 | ❌ |
| 🟠 | Power set using bitmask | GFG | ❌ |

## 18. Recursion — `ds3recursive`

| Pri | Question | LC / GFG | Status |
|---|---|---|---|
| 🔴 | **Tower of Hanoi** | GFG | ✅ `_08TowerOfHonoi` |
| 🔴 | **Josephus Problem** | LC 1823 | ✅ `_09JosephusProblem` |
| 🔴 | Subsets / Permutations / Phone Letters | LC 78 / 46 / 17 | ✅ `_07`, `_11`, `_16` |
| 🟠 | Rope Cutting | GFG | ✅ `_06` |
| 🟠 | Palindrome / Sum of digits recursion | — | ✅ `_04`, `_05` |

## 19. Matrix — `ds7matrix`

| Pri | Question | LC / GFG | Status |
|---|---|---|---|
| 🔴 | **Spiral Matrix** | LC 54 | ✅ `_05SpiralTraversalOfMatrix` |
| 🔴 | **Rotate Image 90°** (transpose + reverse) | LC 48 | ✅ `_04MatrixRotation` |
| 🔴 | **Search a 2D Matrix II** (staircase) | LC 240 | ✅ `_06SearchInRowWiseAndColumnWiseSortedMatrix` |
| 🟠 | Median in Row-wise Sorted Matrix | GFG | ✅ `_07` |
| 🟠 | Transpose / Snake / Boundary | — | ✅ `_01`–`_03` |
| 🔴 | **Set Matrix Zeroes** (O(1) space) | LC 73 | ❌ |

## 20. Trie — ❌ **Entire topic missing**

| Pri | Question | LC |
|---|---|---|
| 🔴 | **Implement Trie (insert / search / startsWith)** | LC 208 |
| 🟠 | Design Add and Search Words (wildcard `.`) | LC 211 |
| 🟠 | Word Search II | LC 212 |
| 🟠 | Longest Common Prefix using Trie / Auto-complete | LC 14 |

---

## 21. 🔥 FINAL TOP-60 "Must-Do Before Any Interview" List (ranked)

Ranked by interview frequency across FAANG / product companies / service-to-product transitions.

| Rank | Problem | Pattern | Repo |
|---|---|---|---|
| 1 | Two Sum | Hashing | ✅ |
| 2 | Maximum Subarray (Kadane) | Array DP | ✅ |
| 3 | Best Time to Buy & Sell Stock | Array | ✅ |
| 4 | Valid Parentheses | Stack | ✅ |
| 5 | Reverse Linked List | Linked List | ✅ |
| 6 | Merge Two Sorted Lists | Linked List | ✅ |
| 7 | Linked List Cycle I & II | Fast/slow pointers | ✅ |
| 8 | LRU Cache | Design (Map + DLL) | ✅ |
| 9 | Longest Substring Without Repeating Characters | Sliding window | ✅ |
| 10 | Binary Search + Search in Rotated Sorted Array | Binary search | ✅ |
| 11 | Merge Intervals | Sorting | ✅ |
| 12 | Trapping Rain Water | Two pointers | ✅ |
| 13 | Level Order Traversal (+ Zigzag) | Tree BFS | ✅ |
| 14 | Lowest Common Ancestor | Tree DFS | ✅ |
| 15 | Validate BST | BST | ✅ |
| 16 | Diameter / Height / Balanced Tree | Tree DFS | ✅ |
| 17 | Kth Largest Element | Heap / Quickselect | ✅ |
| 18 | Number of Islands | Graph DFS/BFS | ✅ |
| 19 | Course Schedule (Topological Sort) | Graph | ✅ |
| 20 | Coin Change | DP | ✅ |
| 21 | Longest Common Subsequence | DP | ✅ |
| 22 | Longest Increasing Subsequence | DP + BS | ✅ |
| 23 | Sort Colors (Dutch National Flag) | Three pointers | ✅ |
| 24 | Majority Element (Boyer–Moore) | Array | ✅ |
| 25 | Subarray Sum Equals K | Prefix sum + hash | ✅ |
| 26 | Longest Consecutive Sequence | Hashing | ✅ |
| 27 | Sliding Window Maximum | Monotonic deque | ✅ |
| 28 | Next Greater Element | Monotonic stack | ✅ |
| 29 | Largest Rectangle in Histogram | Monotonic stack | ✅ |
| 30 | Min Stack | Stack design | ✅ |
| 31 | Median of Two Sorted Arrays | Binary search | ✅ |
| 32 | Find Median from Data Stream | Two heaps | ✅ |
| 33 | Construct Tree from Preorder + Inorder | Tree | ✅ |
| 34 | Serialize / Deserialize Binary Tree | Tree | ✅ |
| 35 | Copy List with Random Pointer | Linked List | ✅ |
| 36 | Reverse Nodes in K-Group | Linked List | ✅ |
| 37 | Dijkstra (Network Delay Time) | Graph | ✅ |
| 38 | Rotting Oranges | Multi-source BFS | ✅ |
| 39 | Edit Distance | DP | ✅ |
| 40 | 0/1 Knapsack | DP | ✅ |
| 41 | N-Queens / Sudoku | Backtracking | ✅ |
| 42 | Spiral Matrix / Rotate Image | Matrix | ✅ |
| 43 | Koko Eating Bananas / Allocate Pages | BS on answer | ✅ |
| 44 | House Robber | DP | ✅ |
| 45 | Kth Smallest in BST | BST inorder | ✅ |
| 46 | **Product of Array Except Self** | Prefix/suffix | ❌ |
| 47 | **3Sum** | Sort + two pointers | ❌ |
| 48 | **Container With Most Water** | Two pointers | ❌ |
| 49 | **Group Anagrams** | Hashing | ❌ |
| 50 | **Top K Frequent Elements** | Heap / bucket sort | ❌ |
| 51 | **Minimum Window Substring** | Sliding window | ❌ |
| 52 | **Longest Palindromic Substring** | Expand around center | ❌ |
| 53 | **Merge K Sorted Lists** | Heap | ❌ |
| 54 | **Add Two Numbers** | Linked List | ❌ |
| 55 | **Binary Tree Maximum Path Sum** | Tree DFS | ❌ |
| 56 | **Climbing Stairs / Word Break / Partition Equal Subset Sum** | DP | ❌ |
| 57 | **Combination Sum / Word Search / Generate Parentheses** | Backtracking | ❌ |
| 58 | **Union-Find (Number of Provinces, Redundant Connection) + Kruskal** | DSU | ❌ |
| 59 | **Implement Trie** | Trie | ❌ |
| 60 | **Single Number / Count Set Bits / Missing Number** | Bit manipulation | ❌ |

---

## 22. Recommended Action Plan

1. **Revise the ✅ items in ranks 1–45 first.** You already have the code, so practise rewriting each one from scratch in about 15 minutes and explaining its time and space complexity aloud.
2. **Then close the ❌ gaps (ranks 46–60).** They are ordered by impact. The highest-value missing topics are **Trie**, **Union-Find**, **sliding window on strings** (Min Window, KMP), and **DP on subsets/grids/strings**.
3. **Learn the pattern, not just the problem.** Most interview questions reduce to one of about 15 patterns: two pointers, sliding window, prefix sum + hash, binary search on answer, monotonic stack/deque, fast/slow pointers, tree DFS returning pairs, BFS/multi-source BFS, topological sort, Union-Find, heap/top-K, backtracking, 1-D/2-D DP, interval merge, and bit tricks.
4. **Be ready for follow-ups** like "Can you do it in O(1) space?" (Trapping Rain Water, Min Stack, Set Matrix Zeroes), "What if the input is a stream?" (Median, Top-K), and "Iterative instead of recursive?" (tree traversals, reverse linked list).
