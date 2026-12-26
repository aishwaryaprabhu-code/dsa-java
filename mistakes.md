# My Mistakes Diary (Java DSA).

This file is where I write down the mistakes I make and the things I learn while practising Java and DSA. I started it on Nov 7, 2026.

**How I use it**
- After each study day, I add one entry: what went wrong, what I learned, and what to revise.
- Once a week, I read the whole file.
- The rules at the bottom are the mistakes I have repeated, so I read them before every session.

**Goal:** make each mistake only once, and understand the code instead of memorising it.

------------------------------------------------------------------------------------------------
## Day 1 - Nov 7: Find Max, Two Sum, Contains Duplicate
**Mistakes**
- `findMax` didn't handle an empty or `null` array.
- Made two different folders by typing the name differently. File name had a space and a typo.
- Skipped the brute force and went straight to the HashMap.

**Learned**
- Big-O: O(1), O(n), O(n^2), O(log n). Nested loops multiply, loops one after another add.
- Check `arr == null` first, then `arr.length`.
- HashMap = key to value (`Integer`, not `int`). HashSet = have I seen this?
- Two Sum: complement = target - current. Check the map first, then `put`.

**Revise:** write `findMax` and Two Sum from scratch.
-----------------------------------------------------------------------------------------------
## Day 2 - Nov 8: Valid Palindrome, string basics
**Mistakes**
- Forgot `left < right` in loop conditions.
- Wrong brackets when comparing characters.
- Wrote `character` instead of `Character`, `Import` instead of `import`, `TwoSum` instead of `twoSum`, `nums.length()` instead of `nums.length`.

**Learned**
- Last index: `s.length() - 1` for a String, `arr.length - 1` for an array.
- `Character.isLetterOrDigit()` skips spaces and symbols. `Character.toLowerCase()` ignores capitals.
- Skip loops use `while`, not `if`.
- Empty string and a string of only symbols both return `true`.

**Revise:** Valid Palindrome again on Nov 15.
---------------------------------------------------------------------------------------------------
## Day 3 - Nov 9: Prefix sum, LeetCode 1480
**Mistakes / confusion**
- Mixed up the LeetCode version and the normal version with `main`.
- Added the wrong positions when checking a range sum by hand (included position 0).

**Learned**
- LeetCode: class `Solution`, no `main`, method not `static`. Normal program: any class name, with `main`.
- Java forces file name = class name only for `public` classes. I still match them in my own programs.
- Range sum from `l` to `r` = `prefix[r] - prefix[l - 1]`. If `l` is 0, it is `prefix[r]`.
- A running `sum` variable is simpler than `prefix[i - 1]`.
- `result` is just a variable name I choose.

**Revise:** Running Sum from scratch on Nov 12.
--------------------------------------------------------------------------------------------------
## Day 4 - Nov 10: Range Sum, LeetCode 303 (OOP), ArrayList and HashSet
**Mistakes / confusion**
- Wrote `Else` instead of `else`.
- Confused about OOP in LeetCode 303: class, constructor, no `main`.
- Answered "use HashSet" without giving the reason.

**Learned**
- Constructor: same name as the class, no return type. It builds `prefix` once.
- In the constructor write `prefix = new int[...]` with no `int[]` in front, or it becomes a local variable.
- HashSet `contains` is O(1). ArrayList `contains` is O(n).
- ArrayList keeps duplicates and order. HashSet removes duplicates.

**Revise:** LeetCode 303 again from scratch.
---------------------------------------------------------------------------------------------------
## Day 5 - Nov 11: Sliding window, LeetCode 643
**Mistakes / confusion**
- Didn't know how to slide the window without re-adding everything.
- Forgot to save the early warm-up programs to GitHub. Fixed with `FrequencyCount`.
- [any other mistake]

**Learned**
- Sliding window: new sum = old sum + entering number - leaving number. Time O(n).
- LeetCode 643: divide with `(double) maxSum / k`. Start `maxSum` from the first window, not 0.
- Array: `arr.length`, `arr[i]`. ArrayList: `list.size()`, `list.get(i)`, `list.add(x)`.

**Revise:** LeetCode 643 on Nov 18.
-----------------------------------------------------------------------------------------------------
## Day 6 - Nov 12: Binary search, LeetCode 704
**Mistakes / confusion**
- Confused about why `left = mid + 1` and `right = mid - 1`.
- Wrote a method name with a capital letter.
- Mixed up `<` and `<=` in the loop condition.

**Learned**
- Binary search needs a sorted array. Time O(log n).
- `mid` is already checked, so the next area leaves it out: bigger target means `left = mid + 1`, smaller means `right = mid - 1`.
- New way to find mid: `left + (right - left) / 2`. It can't overflow.
- The search ends when `left > right`. Return `-1` if not found.

**Revise:** LeetCode 704 again on Nov 19.
----------------------------------------------------------------------------------------------------
## Day 7 - Nov 13: Recursion, factorial
**Mistakes / confusion**
- Read `factorial(n - 1)` as the number `n - 1`. It is a method call that returns a value.

**Learned**
- Recursion: a method calls itself on a smaller problem.
- Every recursive method needs a base case and a recursive case. No base case causes `StackOverflowError`.
- Tracing habit: write each call on its own line first, then work back up from the base case.

**Revise:** factorial from scratch on Nov 20.
---------------------------------------------------------------------------------------------------
## Day 8 - Nov 14: Weekly test (LeetCode 344, 35, 121)
**Mistakes**
- 344: used `s.length()` on a `char[]`, `int temp` instead of `char temp`, and a missing `}`.
- 35: `while (left < right)` instead of `<=`, and `left++` / `right--` instead of `left = mid + 1` / `right = mid - 1`.
- After editing on LeetCode, I must press Run again before reading the result.

**Learned**
- Two pointers that meet: `left < right`. Binary search: `left <= right`.
- Binary search ends with `left` at the insert position.
- Stock problem: keep `minPrice` and `maxProfit`. Start `minPrice` at `prices[0]` or `Integer.MAX_VALUE`, never 0.
- Declare a variable in the smallest place it is needed.
- Before coding, write 4 lines: input, output, the one rule, the first example by hand.

**Result:** 3 of 3 Accepted.

**Revise:** 35 and 344 on Nov 21.
-------------------------------------------------------------------------------------------------
## Day 9 - Nov 15: Valid Palindrome revisit
**Mistakes**
- Wrote "remove all alphanumeric characters". It is non-alphanumeric. I keep letters and digits and skip the rest.
- The rule line was missing the main idea: the string must read the same forwards and backwards.

**Learned**
- My skip loops now come from me without help. Accepted.
- The method doesn't build a new string, so space is O(1).

**Revise:** Valid Palindrome again on Nov 22.
-------------------------------------------------------------------------------------------------
## Day 10 - Nov 16: Reverse String revisit, linked lists, LeetCode 206
**Mistakes / confusion**
- Read the Reverse String output wrongly. It returns nothing (`void`), and `s` is reversed in place.
- syntax were confusing

**Learned**
- Linked list = nodes with a value and a `next` arrow. The last points to `null`. No `arr[i]`, so I walk from `head`.
- Reverse: save `next`, flip `curr.next = prev`, move `prev` and `curr` forward, return `prev`.
- Save `next` first, or the rest of the list is lost. Time O(n), space O(1).

**Revise:** LeetCode 206 on Nov 23.
-----------------------------------------------------------------------------------------------------
## Day 11 - Nov 17: Stacks, LeetCode 20 Valid Parentheses
**Mistakes / confusion**
- Wondered whether I can just `import java.util.Stack` instead of `ArrayDeque`. Both work. `ArrayDeque` is the one Java recommends.
- the last if block condition i write wrong

**Learned**
- Stack = LIFO. `push`, `pop`, `peek`, `isEmpty`.
- `pop()` on an empty stack crashes, so check `isEmpty()` first.
- Valid Parentheses: push opening brackets, pop and match on closing ones, and the stack must be empty at the end.

**Revise:** LeetCode 20 on Nov 24.
-------------------------------------------------------------------------------------------------
## Day 12 - Nov 18: Queues, first medium (LeetCode 11)
**Mistakes / confusion**
- the question was confusing.

**Learned**
- Queue = FIFO. `add`, `poll`, `peek`, `isEmpty`.
- Container With Most Water: two pointers, move the pointer at the shorter line. Area = min height x width. Time O(n).
- area = (right - left) * Math.min(height[left], height[right]);

**First medium:** needed hint.
**Revise:** LeetCode 11 on Nov 25.
----------------------------------------------------------------------------------------------------
## Day 13 - Nov 19: Binary Search revisit, Group Anagrams
**Mistakes / confusion**
- Group Anagrams was confusing.

**Learned**
- Anagrams give the same word when their letters are sorted, so use the sorted word as the key.
- `HashMap<String, List<String>>`: add an empty list for a new key, then add the word.
- `toCharArray()`, `Arrays.sort()`, `new String(chars)`, `map.values()`.

**Revise:** LeetCode 49 on Nov 26.
-----------------------------------------------------------------------------------------------------
## Day 14 - Nov 20: Group Anagrams explained, Valid Parentheses revisit, Min Stack
**Mistakes / confusion**
- the 2 stack concept confused me
- i couldn't do itt myself

**Learned**
- Min Stack: a second stack keeps the minimums, so `getMin` is O(1). Use `<=` when pushing to it.
- Time O(1) per method, space O(n). It trades extra memory for speed.

**Revise:** LeetCode 155 on Nov 27.

--------------------------------------------------------------------------------------------------
## Day 15 - Nov 21: Weekly test (LeetCode 242, 167, 232)

**Mistakes / confusion**
- 242: used a `for` loop over the String when I could sort it directly with `toCharArray()` and `Arrays.sort()`.
- 242: compared Strings with `==`. Use `.equals`, because `==` checks if they are the same object, not the same letters.
- 167: 1- based index was confusing
- 232: the move() i took help.

**Learned**
- 242: two ways. Sort both words and compare (O(n log n)), or count letters in a 26-box array (O(n), O(1) space).
- 167: the array is sorted, so use two pointers. Sum too small: `left++`. Sum too big: `right--`. Return positions + 1.
- 232: use two stacks to get FIFO. `in` takes new items, and `out` hands them out, reversed. Move items only when `out` is empty.

**Revise:** write 242, 167 and 232 again from scratch on Nov 28.

----------------------------------------------------------------------------------------------------
## Day 16 - Nov 22: Linked list, valid palindrome  revisit
**Mistakes / confusion**
- lower case error in valid plaindrome

**Learned**
- Linked list reverse: save `next`, flip `curr.next = prev`, move forward, return `prev`.
- I need to name the pattern before I code. `patterns.md` is my "when to use what" sheet.

**Revise:** LeetCode 206 again on Nov 29.
----------------------------------------------------------------------------------------------------
## Day 17 - Nov 23: Valid Parentheses revisit, trees, LeetCode 104
**Mistakes / confusion**
- 104 -> the depth calculation was little confusing.
- revist -> i wrote the code correctly but it still showed error idk why!

**Learned**
- A tree node has a `left` and a `right` child. A node with no children is a leaf. `null` means no child.
- Walking a tree uses recursion, and the base case is `null`.
- Preorder: root, left, right. Inorder: left, root, right. Postorder: left, right, root.
- Max depth = 1 + the bigger of the two children's depths. Time O(n).
- `maxDepth(root.left)` is a call that returns a number, not arithmetic.
**Revise:** LeetCode 104 on Nov 30.
-----------------------------------------------------------------------------------------------------
## Day 18 - Nov 24: Container With Most Water revisit, LeetCode 226
**Mistakes / confusion**
- revist- i forgot to write the increment part fofr left and right
**Learned**
- Invert a tree: at each node swap `left` and `right` using a `temp`, then recurse on both children.
- Base case: `null` returns `null`. Time O(n), space O(h).
- Container With Most Water: move the pointer at the shorter line.

**Revise:** LeetCode 226 on Dec 1.
-----------------------------------------------------------------------------------------------------
### Day 19 - Nov 25: Group Anagrams revisit, LeetCode 100 Same Tree
**Mistakes / confusion**
- Group Anagrams: confused about `containsKey` and about putting a new `ArrayList` into the map.

**Learned**
- `map.containsKey(key)` asks "is this key already in the map?" It returns true or false.
- A map value can be a list. For a new key, first `put(key, new ArrayList<>())`, then `map.get(key).add(word)`.
- Same Tree: both `null` means true, only one `null` means false, different values means false, otherwise check left and right with '&&'.
- Check for `null` before reading `.val`, or it crashes with a `NullPointerException`.

**Revise:** Group Anagrams on Nov 26 (without looking at the code). Same Tree on Dec 2, from scratch.
-------------------------------------------------------------------------------------------------------
## Day 20 - Nov 26: Min Stack revisit, LeetCode 101 Symmetric Tree
**Mistakes / confusion**
- 101-> little confused aabout the 2 methods, but i could understand the flow of code.

**Learned**
- Symmetric Tree is Same Tree with a twist: compare `a.left` with `b.right` and `a.right` with `b.left`.
- A helper method is needed when the check takes two nodes but the problem gives one root.
- Min Stack: the second stack tracks the minimums, so `getMin` is O(1).

**Revise:** LeetCode 101 and LeetCode 100 from scratch on Dec 2.
-----------------------------------------------------------------------------------------------------
## Day 21 - Nov 27: First mock test (LeetCode 387, 112, 1047)
**Mistakes / confusion**
- 387 and 112: solved, but I needed a little help.
- 1047: no idea at first. I couldn't see that deleting a pair can make a new pair, or that I need the last kept letter.

**Learned**
- 387: count letters first, then find the first one with a count of 1.
- 112: subtract the node value from the target. At a leaf, check what remains. Use `||` between the two sides.
- 1047: stack idea. Same letter as the top means pop, otherwise push. A `StringBuilder` works as the stack.

**Result:** 387: Accepted with help. 112: Accepted with help. 1047: not done, doing it on Nov 28.

**Revise:** 387 and 112 again from scratch on Dec 4. 1047 on Nov 28, then again on Dec 5.
-----------------------------------------------------------------------------------------------------
## Day 22 - Nov 28: LeetCode 1047 revisit, Two Sum II (167)
**Mistakes / confusion**
- 1047: I had no clue at first. I didn't see that deleting a pair can make a new pair, so I need to compare with the **last kept** letter.

**Learned**
- 1047: stack idea. Same letter as the top means pop, otherwise push. A `StringBuilder` works as the stack: `append` is push, `deleteCharAt(last)` is pop, `charAt(last)` is peek.
- Check `sb.length() > 0` before reading the last letter, so it can't crash.
- 167: sorted array, so use two pointers. Sum too small: `left++`. Sum too big: `right--`. Return positions + 1.

**Result:** 1047: accepted with help.

**Revise:** 1047 again from scratch on Dec 5.
-------------------------------------------------------------------------------------------------------------
## Day 23 - Nov 29: LeetCode 206 revisit
206 re-solved from scratch, without clue.

-----------------------------------------------------------------------------------------------------
## Day 24 - Nov 30: LeetCode 104 Maximum Depth revisit
**Mistakes / confusion**
- I forgot the last line `return 1 + Math.max(leftDepth, rightDepth);`. The `1 +` counts the current node, so without it the depth never grows.
- [if I needed a clue, write which step]

**Learned**
- Max depth = 1 + the bigger of the two children's depths. An empty tree (`null`) has depth 0.
- `maxDepth(root.left)` is a **call** that returns a number, not arithmetic.
- A one-node tree must give 1. I use this to check the return line.
- This recursion is DFS (depth-first search): it goes all the way down one side before coming back.
- Time O(n), space O(h).

**Result:** 104: Accepted, [x] min.

**Revise:** 104 again on Dec 19, after exams.
--------------------------------------------------------------------------------------------------
## Day 25 - Dec 1: LeetCode 226 revisit
226 re-solved from scratch. 
--------------------------------------------------------------------------------------------------
## Day 26 - Dec 2: LeetCode 100 and 101 revisit
**Mistakes / confusion**
- 100,101 revisited.

**Learned**
- Same Tree: both `null` means true, only one `null` means false, different values means false, otherwise check left and right with `&&`.
- Symmetric Tree: same idea, but cross over (`a.left` with `b.right`), using a helper method on two nodes.
- Check for `null` before reading `.val`.

**Revise:** 100 and 101 again on Dec 19.
-------------------------------------------------------------------------------------
## Day 27 - Dec 3: LeetCode 704 and 35 revisit
**Mistakes / confusion**
- 704: accepted 
- 35: accepted 

**Learned**
- Binary search: `while (left <= right)`, `mid = left + (right - left) / 2`, jump with `mid + 1` and `mid - 1`.
- Search Insert Position: the same code, but return `left` at the end.
- Binary search is Divide and Conquer: T(n) = T(n/2) + 1 = O(log n).

**Revise:** 704 and 35 again on Dec 19.
--------------------------------------------------------------------------------------------------------
## Day 28 - Dec 4: LeetCode 112 revisit
112 re-solved. [accepted]

-----------------------------------------------------------------------------------------
## Day 29 - Dec 5: LeetCode 1047 redo
1047 re-solved. [needed a clue]

**Revise:** 1047 again on 25 dec.

------------------------------------------------------------------------------------------
## Day 30 - Dec 6: LeetCode 1 Two Sum revisit
**Mistakes / confusion**
- Should still understand hashmap .

**Learned**
- Check the map **first**, then `put`, so a number can't pair with itself.
- The complement is `target - current`.

**Result:** 1: [Accepted]

**Revise:** 1 and 49 again on Dec 19.

----------------------------------------------------------------------------------------------------------
## Day 31 - Dec 7: revist container with most water
**Result** accepted.

-----------------------------------------------------------------------------
## Day 32 - Dec 11: LeetCode 219 Contains Duplicate II
**Mistakes / confusion**
- needed hint 

**Learned**
- Pattern: hashing. Keep a HashMap of each number to the last position I saw it.
- For each number: if it is in the map and `i - last.get(nums[i]) <= k`, return true. Then update the map with the current position.
- Time O(n), space O(n). The brute force with two nested loops is O(n^2).
- New method for new problems: write the five lines (input, output, rule, example, pattern), brute force first, struggle 25 minutes, then ask for hints in levels, never code first.

**Revise:** 219 again on Dec 14, from scratch.
------------------------------------------------------------------------------------------------

## Day 33 - Dec 12: LeetCode 3 Longest Substring Without Repeating Characters
**Mistakes / confusion**
- I knew the approach but couldnt solve it i needed a hint

**Learned**
- Pattern: sliding window with a HashSet. The window runs from `left` to `right`.
- Move `right` forward. If the new letter is already in the set, remove letters from the left with a `while` loop until it is not. Then add it and update the best length.
- Window length is `right - left + 1`, because both ends count.
- Time O(n), space O(k), where k is the number of different letters.
- Test cases: `"abcabcbb"` gives 3, `"bbbbb"` gives 1, `"pwwkew"` gives 3, `""` gives 0.


**Revise:** 3 again on Dec 14, from scratch, with only the idea.
-------------------------------------------------------------------------------------------------
## Day 34 - Dec 13: LeetCode 567 Permutation in String
**Mistakes / confusion**
- I was confused about how the sliding window works here: why the window has a fixed size, and how to update it as it moves.

**Learned**
- This is a **fixed-size** sliding window. The window is always as wide as `s1`. (In LeetCode 3 the window grew and shrank, but here it stays the same width.)
- Keep two 26-box count arrays: `need` for `s1`, and `window` for the current part of `s2`.
- Each slide does three things: add the new letter on the right, remove the old letter on the left, then compare the two arrays with `Arrays.equals`.
- Time O(n), space O(1), because the arrays are always 26 long.

**Revise:** 567 again on Dec 16, from scratch.
---------------------------------------------------------------------------------
## Day 35 - Dec 14: Redo LeetCode 3 and 219 alone
**Mistakes / confusion**
- 219: little hint was needed.
- 3: good, no confusion

**Learned**
- 219: HashMap of each number to its last position. If it is in the map and `i - last <= k`, return true. Update the position every time.
- 3: sliding window with a HashSet. Shrink with `while` (not `if`) until the new letter is not in the set. The length is `right - left + 1`.
- A redo with no code in front of me shows what I really know.


**Revise:** 567, 3 and 219 again on Dec 21.
------------------------------------------------------------------------------------------
## Day 36 - Dec 15: LeetCode 560 Subarray Sum Equals K
**Mistakes / confusion**
- was confused about the count.put(0, 1).
- and also the sum - k calculation was confusing

**Learned**
- Prefix sum plus a HashMap of how often each prefix sum appeared. `sum - k` is the prefix I am looking for.
- Start the map with `{0: 1}`. Negative numbers rule out a sliding window.
- Time O(n), space O(n).

**Revise:** 560 on Dec 22, from scratch.
-----------------------------------------------------------------------------------------

## Day 37 - Dec 16: LeetCode 567 redo and LeetCode 238
**Mistakes / confusion**
- 567: the hint level 1.
- 238: the hint level 2.

**Learned**
- 567: a fixed window with two count arrays. Add the new letter, remove the old, compare.
- 238: answer[i] = left product times right product. Two passes, no division.

**Revise:** 238 and 560 again on Dec 23.
-------------------------------------------------------------------------------------------------------------
# Day 38 - Dec 17: LeetCode 128 Longest Consecutive Sequence
**Mistakes / confusion**
- the loops was confusing 

**Learned**
- Put everything in a HashSet. A number starts a run only if `n - 1` is not in the set. Count upward from there.
- O(n), because each number is counted in only one run.

**Revise:** 128 again on Dec 24.
--------------------------------------------------------------------------------------------------------
## Day 39 - Dec 18: LeetCode 560 redo
**Mistakes / confusion**
- i forgot to put map.put(0, 1) 

**Learned**
- Prefix sum plus a HashMap of counts. Look for `sum - k`. Start the map with `{0: 1}`.
- No sliding window, because the numbers can be negative.

**Revise:** 560, 238 and 128 together on Dec 25.
------------------------------------------------------------------------------------------------------------
## Day 40 - Dec 19: LeetCode 74 Search a 2D Matrix
**Mistakes / confusion**
- hint needed couldnt solve on my own

**Learned**
- The matrix is sorted row by row, so I can treat it as one long sorted list with `rows * cols` items.
- For a position `mid`: row = `mid / cols`, column = `mid % cols`.
- Then it is a normal binary search: `left <= right`, `left = mid + 1`, `right = mid - 1`.
- Time O(log(rows * cols)), space O(1).

**Revise:** 74 on Dec 26, from scratch.

-----------------------------------------------------------------------------------
## Day 41 - LeetCode 153 Find Minimum in Rotated Sorted Array.
**Mistakes / confusion**
- i was confused why we return nums[left]. 

**Learned**
- Binary search with `left < right`. If `nums[mid] > nums[right]`, the minimum is on the right (`left = mid + 1`). Otherwise `right = mid`, because `mid` could be the answer.

**Revise:** 153 on Dec 28.
-----------------------------------------------------------------------------------------------------------
## Day 42 - Dec 22: LeetCode 141 Linked List Cycle
**Mistakes / confusion**
- needed hint 

**Learned**
- A slow pointer moves 1 step and a fast one moves 2. If there is a cycle, the fast one catches the slow one. If the fast one reaches `null`, there is none.
- Check `fast != null && fast.next != null` in that order. O(n) time and O(1) space, against a HashSet's O(n) space.

**Revise:** 141 on Dec 29.
-------------------------------------------------------------------------------------------
## Rules to remember (read before every session)

1. Two Sum: check the map first, then `put`.
2. Check `null` first, then `length`. Test empty input.
3. Folder and file names: no spaces, no typos, same capitals every time. In my own programs the file name matches the class name. LeetCode files are named after the problem, and the class stays `Solution`.
4. Code goes in `.java` files. `mistakes.md` is for lessons only.
5. Skip loops use `while`, not `if`, and keep `left < right`.
6. Class names start with a capital (`Solution`). Method and variable names start with a lowercase letter (`twoSum`).
7. String: `s.length()`. Array: `arr.length` (no parentheses).
8. Java keywords are lowercase: `if`, `else`, `import`, `class`.
9. LeetCode: submit only the solution class. Keep `main` for my own file.
10. Two pointers that meet: `left < right`. Binary search: `left <= right`.
11. In binary search, jump with `left = mid + 1` and `right = mid - 1`.
12. Before coding, write: input, output, the one rule, the first example by hand, and the pattern.
13. After editing on LeetCode, press Run again before reading the result.
14. Check `isEmpty()` before `pop()` or `poll()`.
15. Compare Strings with `.equals`, never `==`.
16. `Arrays.sort` has an s, and needs `import java.util.Arrays;`.
17. Recursion needs a base case, and a return line that builds the answer from the children and counts the current node.
18. For a new problem, write the five lines and the brute force before I code, and ask for hints in levels.
19. Sliding window: shrink the window with `while`, not `if`, and the length is `right - left + 1`.
