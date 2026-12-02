from collections import defaultdict


class Solution:

  def smallestStringWithSwaps(self, s: str, pairs: list[list[int]]) -> str:
    n = len(s)
    parent = list(range(n))

    def find(node):
      if parent[node] != node:
        parent[node] = find(parent[node])
      return parent[node]

    def union(node1, node2):
      root1 = find(node1)
      root2 = find(node2)
      if root1 != root2:
        parent[root2] = root1

    for idx1, idx2 in pairs:
      union(idx1, idx2)

    group_indices = defaultdict(list)
    group_chars = defaultdict(list)

    for i in range(n):
      root = find(i)
      group_indices[root].append(i)
      group_chars[root].append(s[i])

    result = list(s)

    for root in group_indices:
      indices = group_indices[root]
      chars = sorted(group_chars[root])

      for i, char in zip(indices, chars):
        result[i] = char

    return "".join(result)